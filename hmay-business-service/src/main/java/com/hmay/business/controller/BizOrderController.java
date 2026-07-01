package com.hmay.business.controller;

import com.hmay.business.entity.BizOrder;
import com.hmay.business.entity.BizOrderVO;
import com.hmay.business.service.BizOrderService;
import com.hmay.common.constant.PermissionConstant;
import com.hmay.common.result.PageResult;
import com.hmay.common.result.R;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * 订单管理 Controller — B服务核心业务接口
 * 所有接口通过网关访问，路径前缀 /biz/order
 * 权限由 B服务的 Spring Security + @PreAuthorize 细粒度鉴权
 */
@RestController
@RequestMapping("/biz/order")
@RequiredArgsConstructor
public class BizOrderController {

    private final BizOrderService bizOrderService;

    /**
     * 分页查询订单列表
     * 跨库回显用户名: 通过 Feign 调用 A服务(auth-service) 获取
     */
    @PreAuthorize("hasAuthority('" + PermissionConstant.ORDER_LIST + "')")
    @GetMapping("/page")
    public R<PageResult<BizOrderVO>> page(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "status", required = false) Integer status) {
        return R.success(bizOrderService.pageList(page, size, keyword, status));
    }

    @PreAuthorize("hasAuthority('" + PermissionConstant.ORDER_CREATE + "')")
    @PostMapping
    public R<Void> create(@RequestBody BizOrder order) {
        bizOrderService.save(order);
        return R.success();
    }

    @PreAuthorize("hasAuthority('" + PermissionConstant.ORDER_UPDATE + "')")
    @PutMapping
    public R<Void> update(@RequestBody BizOrder order) {
        bizOrderService.updateById(order);
        return R.success();
    }

    @PreAuthorize("hasAuthority('" + PermissionConstant.ORDER_DELETE + "')")
    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable("id") Long id) {
        bizOrderService.removeById(id);
        return R.success();
    }
}
