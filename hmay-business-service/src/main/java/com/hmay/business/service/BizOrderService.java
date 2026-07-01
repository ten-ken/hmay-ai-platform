package com.hmay.business.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hmay.business.entity.BizOrder;
import com.hmay.business.entity.BizOrderVO;
import com.hmay.business.feign.RemoteUserService;
import com.hmay.business.mapper.BizOrderMapper;
import com.hmay.common.result.PageResult;
import com.hmay.common.result.R;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class BizOrderService extends ServiceImpl<BizOrderMapper, BizOrder> {

    private final RemoteUserService remoteUserService;

    /**
     * 分页查询订单列表 — 跨库回显用户名
     * 1. 从 hmay_business 库查出订单列表 (只有 user_id)
     * 2. 收集所有 user_id，通过 Feign 调用 A服务 批量获取用户名
     * 3. 如果 A服务 不可用 (Sentinel降级)，用户名显示为 "未知用户(ID)"
     */
    public PageResult<BizOrderVO> pageList(int page, int size, String keyword, Integer status) {
        Page<BizOrder> p = new Page<>(page, size);
        LambdaQueryWrapper<BizOrder> w = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            w.like(BizOrder::getOrderNo, keyword).or().like(BizOrder::getProductName, keyword);
        }
        if (status != null) w.eq(BizOrder::getStatus, status);
        w.orderByDesc(BizOrder::getCreateTime);
        Page<BizOrder> r = page(p, w);

        List<BizOrder> orders = r.getRecords();
        if (orders == null || orders.isEmpty()) {
            return PageResult.of(Collections.emptyList(), r.getTotal());
        }

        // ── 跨库回显: 收集 user_id，Feign 调用 A服务 获取用户名 ──
        Set<Long> userIds = orders.stream()
            .map(BizOrder::getUserId)
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());

        Map<Long, String> userNameMap = Collections.emptyMap();
        if (!userIds.isEmpty()) {
            try {
                R<Map<Long, String>> resp = remoteUserService.getNamesByIds(userIds);
                if (resp != null && resp.getCode() == 200 && resp.getData() != null) {
                    userNameMap = resp.getData();
                }
            } catch (Exception e) {
                log.warn("[跨库回显] Feign调用auth-service失败，用户名将显示为未知: {}", e.getMessage());
            }
        }

        // ── 组装 VO ──
        final Map<Long, String> finalMap = userNameMap;
        List<BizOrderVO> voList = orders.stream().map(o -> {
            BizOrderVO vo = new BizOrderVO();
            BeanUtils.copyProperties(o, vo);
            vo.setUserName(finalMap.getOrDefault(o.getUserId(), "未知用户(" + o.getUserId() + ")"));
            if (o.getCreateTime() != null) vo.setCreateTime(o.getCreateTime().toString());
            if (o.getUpdateTime() != null) vo.setUpdateTime(o.getUpdateTime().toString());
            return vo;
        }).collect(Collectors.toList());

        return PageResult.of(voList, r.getTotal());
    }

    /**
     * 生成订单编号: ORD + yyyyMMddHHmmss + 3位随机数
     */
    private String generateOrderNo() {
        return "ORD" + new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new Date())
            + String.format("%03d", new Random().nextInt(1000));
    }

    @Override
    public boolean save(BizOrder order) {
        if (order.getOrderNo() == null || order.getOrderNo().isEmpty()) {
            order.setOrderNo(generateOrderNo());
        }
        return super.save(order);
    }
}
