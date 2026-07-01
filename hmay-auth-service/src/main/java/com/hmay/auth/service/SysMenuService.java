package com.hmay.auth.service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hmay.auth.entity.SysMenu;
import com.hmay.auth.mapper.SysMenuMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SysMenuService extends ServiceImpl<SysMenuMapper, SysMenu> {
    public List<SysMenu> tree() {
        List<SysMenu> all = list();
        Map<Long, SysMenu> map = all.stream().collect(Collectors.toMap(SysMenu::getId, m -> m));
        List<SysMenu> roots = new ArrayList<>();
        for (SysMenu m : all) {
            if (m.getParentId() == null || m.getParentId() == 0) { roots.add(m); }
            else { SysMenu p = map.get(m.getParentId()); if (p != null) p.getChildren().add(m); }
        }
        return roots;
    }
    public List<SysMenu> getRoutesByRoleIds(List<Long> roleIds) { return baseMapper.selectByRoleIds(roleIds); }
}
