package org.summer.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.summer.entity.User;
import org.summer.service.Ad.AdService;
import org.summer.utils.CommonResult;

import java.util.List;
import java.util.Map;



import java.util.List;
import java.util.Map;
//管理员对普通用户进行增删改查的功能
@CrossOrigin
@Tag(name="用户管理",description="用户管理相关接口")
@RestController //SpringBoot框架的注解
@RequestMapping("/admin")
public class AdController {
    @Autowired //自动注入
    private AdService adService;
    @Operation(summary="增加普通用户记录")
    @ApiResponses({
            @ApiResponse(responseCode="200",description="增加成功"),
            @ApiResponse(responseCode="500",description="增加失败")
    })

    //增加数据
    @PostMapping("/add")//http://localhost:8089/summer/admin/add
    public CommonResult add(@RequestBody User us){
        CommonResult commonResult = new CommonResult();
        try{
            adService.addUser(us);
            commonResult.setCode(200);
            commonResult.setMsg("success");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return commonResult;

    }
    @Operation(summary="删除普通用户记录")
    @ApiResponses({
            @ApiResponse(responseCode="200",description="删除成功"),
            @ApiResponse(responseCode="500",description="删除失败")
    })
    //删除数据
    @DeleteMapping("/delete")//http://localhost:8089/summer/admin/delete
    public CommonResult delete(@RequestParam(value="id",defaultValue="1") int id){
        CommonResult commonResult = new CommonResult();
        try{
            adService.deleteUser(id);
            commonResult.setCode(200);
            commonResult.setMsg("success");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
        return commonResult;
    }
    @Operation(summary="修改普通用户记录")
    @ApiResponses({
            @ApiResponse(responseCode="200",description="修改成功"),
            @ApiResponse(responseCode="500",description="修改失败")
    })
    //修改数据
    @PutMapping("/update")//http://localhost:8089/summer/admin/update
    public CommonResult update(@RequestBody User us){
        CommonResult commonResult = new CommonResult();
        try{
            adService.updateUser(us);
            commonResult.setCode(200);
            commonResult.setMsg("success");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
        return commonResult;
    }
    @Operation(summary="所有查询普通用户记录")
    @ApiResponses({
            @ApiResponse(responseCode="200",description="所有查询成功"),
            @ApiResponse(responseCode="500",description="所有查询失败")
    })
    //所有查询
    @GetMapping("/list")//检验本地浏览器http://localhost:8089/summer/admin/list
    public CommonResult list() {
        CommonResult commonResult = new CommonResult();
        try{
            List<User> users = adService.getUsers();
            commonResult.setCode(200);
            commonResult.setMsg("success");
            commonResult.setData(users);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return commonResult;
    }
    @Operation(summary="分页查询普通用户记录")
    @ApiResponses({
            @ApiResponse(responseCode="200",description="分页查询成功"),
            @ApiResponse(responseCode="500",description="分页查询失败")
    })
    //分页查询
    @GetMapping("/page")//http://localhost:8089/summer/admin/page
    public CommonResult page(@RequestParam(value = "currentPage", defaultValue = "1") int currentPage, @RequestParam(value = "size", defaultValue = "10") int size){
        CommonResult commonResult = new CommonResult();
        try{
            Map<String,Object> resultMap = adService.getUserPage(currentPage,size);
            commonResult.setCode(200);
            commonResult.setMsg("查询成功");
            commonResult.setData(resultMap);

        }catch(Exception e){
            throw new RuntimeException(e);

        }
        return commonResult;
    }

    // 管理员登录接口
    @PostMapping("/login")
    public CommonResult adminLogin(@RequestBody Map<String, String> loginData) {
        CommonResult commonResult = new CommonResult();
        try {
            String adName = loginData.get("adName");
            String adLoginName = loginData.get("adLoginName");
            String adPassword = loginData.get("adPassword");
            
            if (adName == null || adLoginName == null || adPassword == null) {
                commonResult.setCode(400);
                commonResult.setMsg("请填写完整的管理员信息");
                return commonResult;
            }
            
            boolean loginSuccess = adService.adminLogin(adName, adLoginName, adPassword);
            if (loginSuccess) {
                commonResult.setCode(200);
                commonResult.setMsg("管理员登录成功");
                commonResult.setData(Map.of(
                    "adName", adName,
                    "adLoginName", adLoginName
                ));
            } else {
                commonResult.setCode(401);
                commonResult.setMsg("管理员信息验证失败");
            }
        } catch (Exception e) {
            commonResult.setCode(500);
            commonResult.setMsg("服务器错误");
        }
        return commonResult;
    }

}