package com.hmay.auth.controller;
import com.hmay.auth.entity.SysRole;
import com.hmay.auth.service.SysRoleService;
import com.hmay.common.result.PageResult;
import com.hmay.common.result.R;
import com.hmay.common.constant.PermissionConstant;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/role")
@RequiredArgsConstructor
public class SysRoleController {
    private final SysRoleService sysRoleService;

    @PreAuthorize("hasAuthority('" + PermissionConstant.ROLE_LIST + "')")
    @GetMapping("/page")
    public R<PageResult<SysRole>> page(@RequestParam(value="page",defaultValue="1") int page, @RequestParam(value="size",defaultValue="10") int size, @RequestParam(value = "keyword",required=false) String keyword) {
        return R.success(sysRoleService.pageList(page, size, keyword));
    }
    @PreAuthorize("hasAuthority('" + PermissionConstant.ROLE_CREATE + "')")
    @PostMapping
    public R<Void> create(@RequestBody SysRole role) { sysRoleService.save(role); return R.success(); }
    @PreAuthorize("hasAuthority('" + PermissionConstant.ROLE_UPDATE + "')")
    @PutMapping
    public R<Void> update(@RequestBody SysRole role) { sysRoleService.updateById(role); return R.success(); }
    @PreAuthorize("hasAuthority('" + PermissionConstant.ROLE_DELETE + "')")
    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable Long id) { sysRoleService.removeById(id); return R.success(); }
    
    @PreAuthorize("hasAuthority('" + PermissionConstant.ROLE_LIST + "')")
    @GetMapping("/{id}/users")
    public R<List<Long>> getUserIds(@PathVariable("id") Long id) {
        return R.success(sysRoleService.getUserIdsByRoleId(id));
    }
    
    @PreAuthorize("hasAuthority('" + PermissionConstant.ROLE_UPDATE + "')")
    @PutMapping("/{id}/users")
    public R<Void> assignUsers(@PathVariable("id") Long id, @RequestBody List<Long> userIds) {
        sysRoleService.assignUsers(id, userIds);
        return R.success();
    }
}
