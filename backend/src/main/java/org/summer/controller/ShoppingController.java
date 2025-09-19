package org.summer.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.summer.entity.Shopping;
import org.summer.entity.User;
import org.summer.service.Ad.AdService;
import org.summer.service.Shopping.ShoppingService;
import org.summer.utils.CommonResult;

import java.util.List;
import java.util.Map;




//管理员对普通用户进行增删改查的功能
@CrossOrigin
@Tag(name="购物车管理",description="购物车管理相关接口")
@RestController //SpringBoot框架的注解
@RequestMapping("/user/shopping")
public class ShoppingController {
    @Autowired //自动注入
    private ShoppingService shoppingService;
    @Operation(summary="增加购物车记录")
    @ApiResponses({
            @ApiResponse(responseCode="200",description="增加成功"),
            @ApiResponse(responseCode="500",description="增加失败")
    })

    //增加数据
    @PostMapping("/add")//http://localhost:8089/summer/user/shopping/add
    public CommonResult add(@RequestBody Shopping shopping){
        CommonResult commonResult = new CommonResult();
        try{
            shoppingService.addShopping(shopping);
            commonResult.setCode(200);
            commonResult.setMsg("success");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return commonResult;

    }
    @Operation(summary="删除购物车记录")
    @ApiResponses({
            @ApiResponse(responseCode="200",description="删除成功"),
            @ApiResponse(responseCode="500",description="删除失败")
    })
    //删除数据
    @DeleteMapping("/delete")//http://localhost:8089/summer/user/shopping/delete
    public CommonResult delete(@RequestParam(value="id",defaultValue="1") int shoppingid){
        CommonResult commonResult = new CommonResult();
        try{
            shoppingService.deleteShopping(shoppingid);
            commonResult.setCode(200);
            commonResult.setMsg("success");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
        return commonResult;
    }
    @Operation(summary="修改购物车记录")
    @ApiResponses({
            @ApiResponse(responseCode="200",description="修改成功"),
            @ApiResponse(responseCode="500",description="修改失败")
    })
    //修改数据
    @PutMapping("/update")//http://localhost:8089/summer/user/shopping/update
    public CommonResult update(@RequestBody Shopping shopping){
        CommonResult commonResult = new CommonResult();
        try{
            shoppingService.updateShopping(shopping);
            commonResult.setCode(200);
            commonResult.setMsg("success");
        }catch (Exception e){
            throw new RuntimeException(e);
        }
        return commonResult;
    }
    @Operation(summary="所有查询购物车记录")
    @ApiResponses({
            @ApiResponse(responseCode="200",description="所有查询成功"),
            @ApiResponse(responseCode="500",description="所有查询失败")
    })
    //所有查询
    @GetMapping("/list")//检验本地浏览器http://localhost:8089/summer/user/shopping/list
    public CommonResult list() {
        CommonResult commonResult = new CommonResult();
        try{
            List<Shopping> shoppings = shoppingService.getShoppings();
            commonResult.setCode(200);
            commonResult.setMsg("success");
            commonResult.setData(shoppings);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return commonResult;
    }
    @Operation(summary="分页查询购物车记录")
    @ApiResponses({
            @ApiResponse(responseCode="200",description="分页查询成功"),
            @ApiResponse(responseCode="500",description="分页查询失败")
    })
    //分页查询
    @GetMapping("/page")//http://localhost:8089/summer/user/shopping/page
    public CommonResult page(@RequestParam(value = "currentPage", defaultValue = "1") int currentPage, @RequestParam(value = "size", defaultValue = "10") int size){
        CommonResult commonResult = new CommonResult();
        try{
            Map<String,Object> resultMap = shoppingService.getShoppingPage(currentPage,size);
            commonResult.setCode(200);
            commonResult.setMsg("查询成功");
            commonResult.setData(resultMap);

        }catch(Exception e){
            throw new RuntimeException(e);

        }
        return commonResult;
    }

    // 根据用户ID查询购物车
    @GetMapping("/user/{uid}")
    public CommonResult getUserCart(@PathVariable long uid) {
        CommonResult commonResult = new CommonResult();
        try {
            List<Shopping> cartItems = shoppingService.getShoppingByUid(uid);
            commonResult.setCode(200);
            commonResult.setMsg("success");
            commonResult.setData(cartItems);
        } catch (Exception e) {
            commonResult.setCode(500);
            commonResult.setMsg("查询失败：" + e.getMessage());
        }
        return commonResult;
    }

    // 添加商品到购物车
    @PostMapping("/addToCart")
    public CommonResult addToCart(@RequestBody Shopping shopping) {
        CommonResult commonResult = new CommonResult();
        try {
            boolean success = shoppingService.addToCart(shopping);
            if (success) {
                commonResult.setCode(200);
                commonResult.setMsg("添加成功");
            } else {
                commonResult.setCode(500);
                commonResult.setMsg("添加失败");
            }
        } catch (Exception e) {
            commonResult.setCode(500);
            commonResult.setMsg("添加失败：" + e.getMessage());
        }
        return commonResult;
    }

    // 更新购物车商品数量
    @PutMapping("/updateCount")
    public CommonResult updateCount(@RequestParam long shoppingid, @RequestParam int count) {
        CommonResult commonResult = new CommonResult();
        try {
            boolean success = shoppingService.updateCartCount(shoppingid, count);
            if (success) {
                commonResult.setCode(200);
                commonResult.setMsg("更新成功");
            } else {
                commonResult.setCode(500);
                commonResult.setMsg("更新失败");
            }
        } catch (Exception e) {
            commonResult.setCode(500);
            commonResult.setMsg("更新失败：" + e.getMessage());
        }
        return commonResult;
    }

    // 删除购物车商品
    @DeleteMapping("/deleteFromCart")
    public CommonResult deleteFromCart(@RequestParam long uid, @RequestParam long goodsid) {
        CommonResult commonResult = new CommonResult();
        try {
            boolean success = shoppingService.deleteFromCart(uid, goodsid);
            if (success) {
                commonResult.setCode(200);
                commonResult.setMsg("删除成功");
            } else {
                commonResult.setCode(500);
                commonResult.setMsg("删除失败");
            }
        } catch (Exception e) {
            commonResult.setCode(500);
            commonResult.setMsg("删除失败：" + e.getMessage());
        }
        return commonResult;
    }

    // 清空用户购物车
    @DeleteMapping("/clearUserCart/{uid}")
    public CommonResult clearUserCart(@PathVariable long uid) {
        CommonResult commonResult = new CommonResult();
        try {
            boolean success = shoppingService.clearUserCart(uid);
            if (success) {
                commonResult.setCode(200);
                commonResult.setMsg("清空成功");
            } else {
                commonResult.setCode(500);
                commonResult.setMsg("清空失败");
            }
        } catch (Exception e) {
            commonResult.setCode(500);
            commonResult.setMsg("清空失败：" + e.getMessage());
        }
        return commonResult;
    }

}