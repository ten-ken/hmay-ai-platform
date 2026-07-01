package com.hmay.auth.controller;
import com.hmay.auth.entity.SysDept;
import com.hmay.auth.service.SysDeptService;
import com.hmay.common.result.R;
import com.hmay.common.constant.PermissionConstant;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/dept")
@RequiredArgsConstructor
public class SysDeptController {
    private final SysDeptService sysDeptService;

    @PreAuthorize("hasAuthority('" + PermissionConstant.DEPT_LIST + "')")
    @GetMapping("/tree")
    public R<List<SysDept>> tree() { return R.success(sysDeptService.tree()); }
    @PreAuthorize("hasAuthority('" + PermissionConstant.DEPT_CREATE + "')")
    @PostMapping
    public R<Void> create(@RequestBody SysDept dept) { sysDeptService.save(dept); return R.success(); }
    @PreAuthorize("hasAuthority('" + PermissionConstant.DEPT_UPDATE + "')")
    @PutMapping
    public R<Void> update(@RequestBody SysDept dept) { sysDeptService.updateById(dept); return R.success(); }
    @PreAuthorize("hasAuthority('" + PermissionConstant.DEPT_DELETE + "')")
    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable Long id) { sysDeptService.removeById(id); return R.success(); }
}
