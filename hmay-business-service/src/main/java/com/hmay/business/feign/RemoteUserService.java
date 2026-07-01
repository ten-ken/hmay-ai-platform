package com.hmay.business.feign;

import com.hmay.business.feign.fallback.RemoteUserFallback;
import com.hmay.common.result.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Map;
import java.util.Set;

/**
 * Feign 客户端 — 调用 A服务(hmay-auth-service) 的内部接口
 * 通过 LoadBalancer 从 Nacos 获取 auth-service 实例列表，自动负载均衡
 * 通过 Sentinel 配置 fallback，当 A 服务不可用时自动降级
 */
@FeignClient(name = "hmay-auth-service", fallback = RemoteUserFallback.class)
public interface RemoteUserService {

    /**
     * 批量获取用户ID→昵称映射 (跨库数据回显)
     * B 服务的订单数据只有 user_id，通过此接口获取用户名
     */
    @PostMapping("/inner/user/getNamesByIds")
    R<Map<Long, String>> getNamesByIds(@RequestBody Set<Long> ids);
}
