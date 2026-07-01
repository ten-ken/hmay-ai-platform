package com.hmay.auth.service;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hmay.auth.entity.SysDictType;
import com.hmay.auth.mapper.SysDictTypeMapper;
import com.hmay.common.result.PageResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SysDictTypeService extends ServiceImpl<SysDictTypeMapper, SysDictType> {
    public PageResult<SysDictType> pageList(int page, int size, String keyword) {
        Page<SysDictType> p = new Page<>(page, size);
        LambdaQueryWrapper<SysDictType> w = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) w.like(SysDictType::getDictName, keyword);
        w.orderByAsc(SysDictType::getCreateTime);
        Page<SysDictType> r = page(p, w);
        return PageResult.of(r.getRecords(), r.getTotal());
    }
}
