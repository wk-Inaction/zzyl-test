package com.zzyl.controller;

import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.zzyl.base.PageResponse;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.RoleDto;
import com.zzyl.service.RoleService;
import com.zzyl.vo.RoleVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/role")
@Slf4j
@Api(tags = "角色管理")
public class RoleController {

    @Autowired
    private RoleService roleService;


    @PostMapping("/page/{pageNum}/{pageSize}")
    @ApiOperation(value = "角色分页",notes = "角色分页")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roleDto",value = "角色DTO对象",required = true,dataType = "roleDto"),
            @ApiImplicitParam(paramType = "path",name = "pageNum",value = "页码",example = "1",dataType = "Integer"),
            @ApiImplicitParam(paramType = "path",name = "pageSize",value = "每页条数",example = "10",dataType = "Integer")
    })
    @ApiOperationSupport(includeParameters = {"roleDto.roleName"})
    public ResponseResult<PageResponse<RoleVo>> page(
            @PathVariable Integer pageNum,
            @PathVariable Integer pageSize,
            @RequestBody RoleDto dto){
        return roleService.page(pageNum,pageSize,dto);
    }

    @PutMapping
    @ApiOperation(value = "角色添加",notes = "角色添加")
    @ApiImplicitParam(name = "roleDto",value = "角色DTO对象",required = true,dataType = "roleDto")
    @ApiOperationSupport(includeParameters = {"dto.roleName","dto.dataState"})
    public ResponseResult addRole(@RequestBody RoleDto dto){
        return roleService.addRole(dto);
    }

    @GetMapping("/find-checked-resources/{roleId}")
    @ApiOperation(value = "根据角色查询选中的资源数据")
    public ResponseResult<Set<String>> findCheckedResources(@PathVariable Long roleId){
        return roleService.findCheckedResources(roleId);
    }

    @PatchMapping
    @ApiOperation(value = "角色修改",notes = "角色修改")
    @ApiImplicitParam(name = "roleDto",value = "角色DTO对象",required = true,dataType = "roleDto")
    @ApiOperationSupport(includeParameters = {"dto.roleName","dto.dataState","dto.dataScope","dto.checkedResourceNos","dto.checkedDeptNos","dto.id"})
    public ResponseResult<Boolean> updateRole(@RequestBody RoleDto dto){
        Boolean flag = roleService.updateRole(dto);
        return ResponseResult.success(flag);
    }
}
