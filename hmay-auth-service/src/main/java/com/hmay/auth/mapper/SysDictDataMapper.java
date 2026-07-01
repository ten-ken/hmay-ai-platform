package com.hmay.auth.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hmay.auth.entity.SysDictData;
import java.util.List;
public interface SysDictDataMapper extends BaseMapper<SysDictData> {
    default List<SysDictData> selectByType(String dictType) {
        return this.selectList(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<SysDictData>()
            .eq(SysDictData::getDictType, dictType).orderByAsc(SysDictData::getDictSort));
    }
}
