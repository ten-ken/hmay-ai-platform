package com.hmay.business.feign.fallback;

import com.hmay.business.feign.RemoteUserService;
import com.hmay.common.result.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/**
 * Sentinel 熔断降级 — 当 A服务(hmay-auth-service) 不可用或响应超时时触发
 * 返回空 Map，B 服务主流程不中断，用户名显示为"未知用户(ID)"
 */
@Slf4j
@Component
public class RemoteUserFallback implements RemoteUserService {

    @Override
    public R<Map<Long, String>> getNamesByIds(Set<Long> ids) {
        log.warn("[Sentinel降级] auth-service 调用失败，getNamesByIds 返回空Map, ids={}", ids);
        return R.success(Collections.emptyMap());
    }
}
