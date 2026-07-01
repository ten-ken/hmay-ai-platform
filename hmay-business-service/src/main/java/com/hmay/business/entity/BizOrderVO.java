package com.hmay.business.entity;

import lombok.Data;
import java.math.BigDecimal;

/**
 * 订单VO — 返回前端时附带用户名 (跨库回显)
 */
@Data
public class BizOrderVO {
    private Long id;
    private String orderNo;
    private Long userId;
    private String userName;         // 从 A服务 回显的用户名
    private String productName;
    private Integer quantity;
    private BigDecimal amount;
    private Integer status;
    private String remark;
    private String createTime;
    private String updateTime;
}
