package com.hmay.business.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hmay.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;

/**
 * 订单实体 — B服务(hmay-business-service) 核心业务表
 * 仅存储 user_id，用户名通过 Feign 调用 A服务 跨库回显
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("biz_order")
public class BizOrder extends BaseEntity {
    private String orderNo;          // 订单编号
    private Long userId;             // 下单用户ID (关联 hmay_auth.sys_user)
    private String productName;      // 商品名称
    private Integer quantity;        // 购买数量
    private BigDecimal amount;       // 订单金额
    private Integer status;          // 订单状态: 0-待支付 1-已支付 2-已发货 3-已完成
    private String remark;           // 备注
}
