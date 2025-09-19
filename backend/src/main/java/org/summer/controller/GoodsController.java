package org.summer.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.summer.entity.Goods;
import org.summer.entity.User;
import org.summer.service.Ad.AdService;
import org.summer.service.Goods.GoodsService;
import org.summer.utils.CommonResult;

import java.util.HashMap;
import java.util.List;
import java.util.Map;



//管理员对商品进行增删改查的功能
@CrossOrigin
@Tag(name="商品管理",description="商品管理相关接口")
@RestController //SpringBoot框架的注解
@RequestMapping("/admin/goods")
public class GoodsController {
    @Autowired //自动注入
    private GoodsService goodsService;
    @Operation(summary="增加普通用户记录")
    @ApiResponses({
            @ApiResponse(responseCode="200",description="增加成功"),
            @ApiResponse(responseCode="500",description="增加失败")
    })

    //增加数据
    @PostMapping("/add")//http://localhost:8089/summer/admin/goods/add
    public CommonResult add(@RequestBody Goods goods){
        CommonResult commonResult = new CommonResult();
        try{
            goodsService.addGoods(goods);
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
    @DeleteMapping("/delete")//http://localhost:8089/summer/admin/goods/delete
    public CommonResult delete(@RequestParam(value="id",defaultValue="1") int goodsid){
        CommonResult commonResult = new CommonResult();
        try{
            goodsService.deleteGoods(goodsid);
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
    @PutMapping("/update")//http://localhost:8089/summer/admin/goods/update
    public CommonResult update(@RequestBody Goods goods){
        CommonResult commonResult = new CommonResult();
        try{
            goodsService.updateGoods(goods);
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
    @GetMapping("/list")//检验本地浏览器http://localhost:8089/summer/admin/goods/list
    public CommonResult list() {
        CommonResult commonResult = new CommonResult();
        try{
            List<Goods> gds = goodsService.getGoods();
            commonResult.setCode(200);
            commonResult.setMsg("success");
            commonResult.setData(gds);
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
    @GetMapping("/page")//http://localhost:8089/summer/admin/goods/page
    public CommonResult page(@RequestParam(value = "currentPage", defaultValue = "1") int currentPage, @RequestParam(value = "size", defaultValue = "10") int size){
        CommonResult commonResult = new CommonResult();
        try{
            Map<String,Object> resultMap = goodsService.getGoodsPage(currentPage,size);
            commonResult.setCode(200);
            commonResult.setMsg("查询成功");
            commonResult.setData(resultMap);

        }catch(Exception e){
            throw new RuntimeException(e);

        }
        return commonResult;
    }

    // 商品详情接口
    @GetMapping("/detail")
    public CommonResult detail(@RequestParam long goodsid) {
        Goods goods = goodsService.getGoodsById(goodsid);
        CommonResult result = new CommonResult();
        if (goods != null) {
            result.setCode(200);
            result.setMsg("success");
            result.setData(goods);
        } else {
            result.setCode(404);
            result.setMsg("商品不存在");
        }
        return result;
    }

    // 支持分类/搜索的分页接口
    @GetMapping("/page/filter")
    public CommonResult pageWithFilter(
            @RequestParam(value = "currentPage", defaultValue = "1") int currentPage,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "goodsSort", required = false) String goodsSort,
            @RequestParam(value = "keyword", required = false) String keyword
    ) {
        List<Goods> records = goodsService.getGoodsPageWithFilter(currentPage, size, goodsSort, keyword);
        int total = goodsService.getGoodsCountWithFilter(goodsSort, keyword);
        Map<String, Object> data = new HashMap<>();
        data.put("records", records);
        data.put("total", total);
        CommonResult result = new CommonResult();
        result.setCode(200);
        result.setMsg("success");
        result.setData(data);
        return result;
    }

    // 随机获取商品接口
    @GetMapping("/random")
    public CommonResult getRandomGoods(
            @RequestParam(value = "count", defaultValue = "8") int count,
            @RequestParam(value = "goodsSort", required = false) String goodsSort,
            @RequestParam(value = "keyword", required = false) String keyword
    ) {
        CommonResult commonResult = new CommonResult();
        try {
            List<Goods> randomGoods = goodsService.getRandomGoods(count, goodsSort, keyword);
            commonResult.setCode(200);
            commonResult.setMsg("success");
            commonResult.setData(randomGoods);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return commonResult;
    }

    // 随机排序的分页查询接口
    @GetMapping("/page/random")
    public CommonResult pageWithRandomOrder(
            @RequestParam(value = "currentPage", defaultValue = "1") int currentPage,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "goodsSort", required = false) String goodsSort,
            @RequestParam(value = "keyword", required = false) String keyword
    ) {
        List<Goods> records = goodsService.getGoodsPageWithRandomOrder(currentPage, size, goodsSort, keyword);
        int total = goodsService.getGoodsCountWithFilter(goodsSort, keyword);
        Map<String, Object> data = new HashMap<>();
        data.put("records", records);
        data.put("total", total);
        CommonResult result = new CommonResult();
        result.setCode(200);
        result.setMsg("success");
        result.setData(data);
        return result;
    }
}