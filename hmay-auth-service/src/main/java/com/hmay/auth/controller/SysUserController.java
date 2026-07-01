package com.hmay.auth.controller;
import com.hmay.auth.entity.SysUser;
import com.hmay.auth.service.SysUserService;
import com.hmay.common.result.PageResult;
import com.hmay.common.result.R;
import com.hmay.common.constant.PermissionConstant;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class SysUserController {
    private final SysUserService sysUserService;

    @PreAuthorize("hasAuthority('" + PermissionConstant.USER_LIST + "')")
    @GetMapping("/page")
    public R<PageResult<SysUser>> page(@RequestParam(value="page",defaultValue="1") int page, @RequestParam(value="size",defaultValue="10") int size, @RequestParam(value="keyword",required=false) String keyword, @RequestParam(value="deptId",required=false) Long deptId) {
        return R.success(sysUserService.pageList(page, size, keyword, deptId));
    }
    @PreAuthorize("hasAuthority('" + PermissionConstant.USER_CREATE + "')")
    @PostMapping
    public R<Void> create(@RequestBody SysUser user) { sysUserService.save(user); return R.success(); }
    @PreAuthorize("hasAuthority('" + PermissionConstant.USER_UPDATE + "')")
    @PutMapping
    public R<Void> update(@RequestBody SysUser user) { sysUserService.updateById(user); return R.success(); }
    @PreAuthorize("hasAuthority('" + PermissionConstant.USER_DELETE + "')")
    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable("id") Long id) { sysUserService.removeById(id); return R.success(); }
    @PreAuthorize("hasAuthority('" + PermissionConstant.USER_UPDATE + "')")
    @PutMapping("/status/{id}")
    public R<Void> toggleStatus(@PathVariable("id") Long id) {
        sysUserService.toggleStatus(id); return R.success();
    }
}
