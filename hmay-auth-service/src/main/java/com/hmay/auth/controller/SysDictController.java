package com.hmay.auth.controller;
import com.hmay.auth.entity.SysDictType;
import com.hmay.auth.entity.SysDictData;
import com.hmay.auth.service.SysDictTypeService;
import com.hmay.auth.service.SysDictDataService;
import com.hmay.common.result.PageResult;
import com.hmay.common.result.R;
import com.hmay.common.constant.PermissionConstant;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/dict")
@RequiredArgsConstructor
public class SysDictController {
    private final SysDictTypeService dictTypeService;
    private final SysDictDataService dictDataService;

    @PreAuthorize("hasAuthority('" + PermissionConstant.DICT_LIST + "')")
    @GetMapping("/type/page")
    public R<PageResult<SysDictType>> typePage(@RequestParam(value="page",defaultValue="1") int page, @RequestParam(value = "size",defaultValue="10") int size, @RequestParam(value = "keyword",required=false) String keyword) {
        return R.success(dictTypeService.pageList(page, size, keyword));
    }
    @PreAuthorize("hasAuthority('" + PermissionConstant.DICT_LIST + "')")
    @GetMapping("/data/{dictType}")
    public R<List<SysDictData>> dataByType(@PathVariable String dictType) { return R.success(dictDataService.getByType(dictType)); }
    @PreAuthorize("hasAuthority('" + PermissionConstant.DICT_CREATE + "')")
    @PostMapping("/type")
    public R<Void> createType(@RequestBody SysDictType type) { dictTypeService.save(type); return R.success(); }
    @PreAuthorize("hasAuthority('" + PermissionConstant.DICT_CREATE + "')")
    @PostMapping("/data")
    public R<Void> createData(@RequestBody SysDictData data) { dictDataService.save(data); return R.success(); }
}
