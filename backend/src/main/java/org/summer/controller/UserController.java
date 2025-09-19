package org.summer.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.summer.entity.User;
import org.summer.service.User.UserService;
import org.summer.utils.CommonResult;

import java.util.List;
import java.util.Map;

@CrossOrigin//允许跨域
@Tag(name="用户登录",description="用户登录相关接口")
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Operation(summary = "增加用户记录")
    @ApiResponses({
            @ApiResponse(responseCode = "200",description = "增加成功"),
            @ApiResponse(responseCode = "500",description = "增加失败")
    })

    //增加数据
    @PostMapping("/add")
    public CommonResult add(@RequestBody User user) {
        CommonResult commonResult= new CommonResult();
        try {
            userService.addUser(user);
            commonResult.setCode(200);
            commonResult.setMsg("添加成功");
        }catch (Exception e){
            e.printStackTrace();//展示错误
            commonResult.setCode(500);
            commonResult.setMsg("添加失败");
        }
        return commonResult;
    }

    @Operation(summary = "删除用户记录")
    @ApiResponses({
            @ApiResponse(responseCode = "200",description = "删除成功"),
            @ApiResponse(responseCode = "500",description = "删除失败")
    })
    //删除数据
    @DeleteMapping("/delete")
    public CommonResult delete(@RequestParam("id") int id){
        CommonResult commonResult= new CommonResult();
        try {
            userService.deleteUser(id);
            commonResult.setCode(200);
            commonResult.setMsg("删除成功");
        }catch (Exception e){
            e.printStackTrace();
            commonResult.setCode(500);
            commonResult.setMsg("删除失败");
        }
        return commonResult;
    }

    @Operation(summary = "修改用户记录")
    @ApiResponses({
            @ApiResponse(responseCode = "200",description = "修改成功"),
            @ApiResponse(responseCode = "500",description = "修改失败")
    })
    //修改数据
    @PutMapping("/update")
    public CommonResult update(@RequestBody User user){
        CommonResult commonResult= new CommonResult();
        try {
            userService.updateUser(user);
            commonResult.setCode(200);
            commonResult.setMsg("修改成功");
        }catch (Exception e){
            e.printStackTrace();//输出异常信息
            commonResult.setCode(500);
            commonResult.setMsg("修改失败");
        }
        return commonResult;
    }

    @Operation(summary = "查询所有")
    @ApiResponses({
            @ApiResponse(responseCode = "200",description = "查询成功"),
            @ApiResponse(responseCode = "500",description = "查询失败")
    })
    //查询所有
    @GetMapping("/list")
    public CommonResult list(){
        CommonResult commonResult= new CommonResult();
        try{
            List<User> users=userService.getUsers();
            commonResult.setCode(200);
            commonResult.setMsg("success");
            commonResult.setData(users);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return commonResult;
    }

    @Operation(summary = "分页查询")
    @ApiResponses({
            @ApiResponse(responseCode = "200",description = "查询成功"),
            @ApiResponse(responseCode = "500",description = "查询失败")
    })
    //分页查询
    @GetMapping("/page")
    public CommonResult page(@RequestParam(value = "currentPage",defaultValue = "1") int currentPage, @RequestParam(value = "size",defaultValue = "10") int size) {
        CommonResult commonResult = new CommonResult();
        try{
            //分页
            Map<String,Object> resultMap = userService.getUserPage(currentPage,size);
            commonResult.setCode(200);//状态码是200
            commonResult.setMsg("查询成功");//响应信息
            commonResult.setData(resultMap);//响应数据
        } catch (Exception e) {
            e.printStackTrace();
            commonResult.setCode(500);//状态码是500
            commonResult.setMsg("查询失败");//响应信息
        }
        return commonResult;
    }

    @Operation(summary = "登录")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "修改成功"),
            @ApiResponse(responseCode = "500", description = "修改失败")
    })
    @PostMapping(value ="/login",produces ="application/json;charest=UTF-8")
    public CommonResult login(@RequestParam("loginName") String loginName,@RequestParam("password") String password){
        CommonResult commonResult = new CommonResult();
        try{
            User user=userService.login(loginName,password);
            if(user!=null){
                commonResult.setCode(200);
                commonResult.setMsg("登录成功");
                commonResult.setData(user);
            }
        } catch (Exception e) {
            e.printStackTrace();//输出异常信息
            commonResult.setCode(500);
            commonResult.setMsg("登录失败");
        }
        return commonResult;
    }

    @Operation(summary = "用户注册")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "注册成功"),
            @ApiResponse(responseCode = "500", description = "注册失败")
    })
    @PostMapping("/register")
    public CommonResult register(@RequestBody User user){
        CommonResult commonResult = new CommonResult();
        try{
            boolean success = userService.register(user);
            if(success){
                commonResult.setCode(200);
                commonResult.setMsg("注册成功");
            } else {
                commonResult.setCode(400);
                commonResult.setMsg("用户已存在");
            }
        } catch (Exception e) {
            e.printStackTrace();
            commonResult.setCode(500);
            commonResult.setMsg("注册失败");
        }
        return commonResult;
    }

    @Operation(summary = "更新用户地址")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "更新成功"),
            @ApiResponse(responseCode = "500", description = "更新失败")
    })
    @PutMapping("/updateAddress")
    public CommonResult updateAddress(@RequestParam("uid") int uid, @RequestParam("userAddress") String userAddress){
        CommonResult commonResult = new CommonResult();
        try{
            boolean success = userService.updateUserAddress(uid, userAddress);
            if(success){
                commonResult.setCode(200);
                commonResult.setMsg("地址更新成功");
            } else {
                commonResult.setCode(400);
                commonResult.setMsg("地址更新失败：用户不存在或数据未改变");
            }
        } catch (Exception e) {
            e.printStackTrace();
            commonResult.setCode(500);
            commonResult.setMsg("地址更新失败: " + e.getMessage());
        }
        return commonResult;
    }

}
