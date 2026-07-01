package com.hmay.auth.controller;
import com.hmay.auth.entity.SysMenu;
import com.hmay.auth.service.SysMenuService;
import com.hmay.common.result.R;
import com.hmay.common.constant.PermissionConstant;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
public class SysMenuController {
    private final SysMenuService sysMenuService;

    @PreAuthorize("hasAuthority('" + PermissionConstant.MENU_LIST + "')")
    @GetMapping("/tree")
    public R<List<SysMenu>> tree() { return R.success(sysMenuService.tree()); }
    @PreAuthorize("hasAuthority('" + PermissionConstant.MENU_CREATE + "')")
    @PostMapping
    public R<Void> create(@RequestBody SysMenu menu) { sysMenuService.save(menu); return R.success(); }
    @PreAuthorize("hasAuthority('" + PermissionConstant.MENU_UPDATE + "')")
    @PutMapping
    public R<Void> update(@RequestBody SysMenu menu) { sysMenuService.updateById(menu); return R.success(); }
    @PreAuthorize("hasAuthority('" + PermissionConstant.MENU_DELETE + "')")
    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable Long id) { sysMenuService.removeById(id); return R.success(); }
}
