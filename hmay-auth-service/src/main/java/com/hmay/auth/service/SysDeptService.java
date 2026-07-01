package com.hmay.auth.service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hmay.auth.entity.SysDept;
import com.hmay.auth.mapper.SysDeptMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SysDeptService extends ServiceImpl<SysDeptMapper, SysDept> {
    public List<SysDept> tree() {
        List<SysDept> all = list();
        Map<Long, SysDept> map = all.stream().collect(Collectors.toMap(SysDept::getId, d -> d));
        List<SysDept> roots = new ArrayList<>();
        for (SysDept d : all) {
            if (d.getParentId() == null || d.getParentId() == 0) { roots.add(d); }
            else { SysDept p = map.get(d.getParentId()); if (p != null) p.getChildren().add(d); }
        }
        return roots;
    }
}
