package org.summer.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.summer.dao.OrderMapper;
import org.summer.entity.Order;

import org.summer.service.Order.OrderService;
import org.summer.utils.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

@CrossOrigin
@Tag(name = "订单管理",description = "订单管理相关接口")
@RestController//SpringBoot框架的注解
@RequestMapping("/order")
public class OrderController {

    @Autowired//自动注入
    private OrderService orderService;

    @Operation(summary = "修改订单记录")//http://localhost:8089/summer/doc.html
    @ApiResponses({
            @ApiResponse(responseCode = "200",description = "修改成功"),
            @ApiResponse(responseCode = "500",description = "修改失败")
    })
    //修改数据
    @PutMapping("/update")//http://localhost:8089/summer/order/update
    public CommonResult update(@RequestBody Order order) {
        CommonResult commonResult = new CommonResult();
        try{
            orderService.updateOrder(order);
            commonResult.setCode(200);
            commonResult.setMsg("修改成功");
        }catch (Exception e){
            commonResult.setCode(500);
            commonResult.setMsg("修改失败");
        }
        return commonResult;
    }

    @Operation(summary = "删除订单记录")//http://localhost:8089/summer/doc.html
    @ApiResponses({
            @ApiResponse(responseCode = "200",description = "删除成功"),
            @ApiResponse(responseCode = "500",description = "删除失败")
    })
    //删除数据
    @DeleteMapping("/delete")//http://localhost:8089/summer/order/delete
    public CommonResult delete(@RequestParam("orderid") int orderid) {
        CommonResult commonResult = new CommonResult();
        try{
            orderService.deleteOrder(orderid);
            commonResult.setCode(200);
            commonResult.setMsg("删除成功");
        }catch (Exception e){
            commonResult.setCode(500);
            commonResult.setMsg("删除失败");
        }
        return commonResult;
    }

    @Operation(summary = "添加订单记录")//http://localhost:8089/demo08/doc.html
    @ApiResponses({
            @ApiResponse(responseCode = "200",description = "添加成功"),
            @ApiResponse(responseCode = "500",description = "添加失败")
    })
    //增加数据
    @PostMapping("/add")//http://localhost:8089/summer/order/add
    public CommonResult add(@RequestBody Order order) {
        CommonResult commonResult = new CommonResult();
        try{
            if (order.getCreateTime() == null) {
                order.setCreateTime(new Timestamp(System.currentTimeMillis()));
            }
            orderService.addOrder(order);
            commonResult.setCode(200);
            commonResult.setMsg("添加成功");
        }catch (Exception e){
            e.printStackTrace();
            commonResult.setCode(500);
            commonResult.setMsg("添加失败: " + e.getMessage());
        }
        return commonResult;
    }

    @Operation(summary = "查询所有")//http://localhost:8089/summer/doc.html
    @ApiResponses({
            @ApiResponse(responseCode = "200",description = "查询成功"),
            @ApiResponse(responseCode = "500",description = "查询失败")
    })
    //查询所有
    @GetMapping("/list")//http://localhost:8089/summer/order/list
    public CommonResult list() {
        CommonResult commonResult = new CommonResult();
        try{
            List<Order> orders =orderService.getOrders();
            commonResult.setData(orders);
            commonResult.setCode(200);
            commonResult.setMsg("查询成功");
        }catch (Exception e){
            commonResult.setCode(500);
            commonResult.setMsg("查询失败");
        }
        return commonResult;
    }

    @Operation(summary = "分页查询")//http://localhost:8089/summer/doc.html
    @ApiResponses({
            @ApiResponse(responseCode = "200",description = "查询成功"),
            @ApiResponse(responseCode = "500",description = "查询失败")
    })
    //分页查询
    @GetMapping("/page")//http://localhost:8089/summer/order/page?currentPage=1&size=9
    public CommonResult page(@RequestParam("currentPage") int currentPage, @RequestParam("size") int size) {
        CommonResult commonResult=new CommonResult();
        try{
            Map<String,Object> resultMap =orderService.getOrderPage(currentPage,size);
            commonResult.setData(resultMap);
            commonResult.setCode(200);
            commonResult.setMsg("查询成功");
        }catch (Exception e){
            commonResult.setCode(500);
            commonResult.setMsg("查询失败");
        }
        return commonResult;
    }

    @GetMapping("/listByUser")
    public CommonResult listByUser(@RequestParam String userName) {
        CommonResult commonResult = new CommonResult();
        try{
            List<Order> orders = orderService.getOrdersByUserName(userName);
            commonResult.setData(orders);
            commonResult.setCode(200);
            commonResult.setMsg("查询成功");
        }catch (Exception e){
            commonResult.setCode(500);
            commonResult.setMsg("查询失败");
        }
        return commonResult;
    }

    @PutMapping("/updateStatus")
    public CommonResult updateStatus(@RequestBody Map<String, Object> map) {
        CommonResult commonResult = new CommonResult();
        try {
            long orderid = Long.parseLong(map.get("orderid").toString());
            String status = map.get("status").toString();
            orderService.updateOrderStatus(orderid, status);
            commonResult.setCode(200);
            commonResult.setMsg("修改成功");
        } catch (Exception e) {
            commonResult.setCode(500);
            commonResult.setMsg("修改失败");
        }
        return commonResult;
    }
}

