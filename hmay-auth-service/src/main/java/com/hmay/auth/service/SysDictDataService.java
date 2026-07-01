package com.hmay.auth.service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hmay.auth.entity.SysDictData;
import com.hmay.auth.mapper.SysDictDataMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SysDictDataService extends ServiceImpl<SysDictDataMapper, SysDictData> {
    public List<SysDictData> getByType(String dictType) {
        return baseMapper.selectByType(dictType);
    }
}
