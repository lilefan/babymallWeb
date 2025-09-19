package org.summer.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.summer.entity.Feedback;
import org.summer.service.Feedback.FeedbackService;
import org.summer.utils.CommonResult;

import java.util.List;

@CrossOrigin
@Tag(name="用户评价",description="用户评价相关接口")
@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @Operation(summary = "添加评价")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "添加成功"),
            @ApiResponse(responseCode = "500", description = "添加失败")
    })
    @PostMapping("/add")
    public CommonResult add(@RequestBody Feedback feedback) {
        CommonResult commonResult = new CommonResult();
        try {
            // 检查用户是否已经评价过这个商品
            boolean hasFeedback = feedbackService.hasUserFeedback(feedback.getGoodsid(), feedback.getUserName());
            if (hasFeedback) {
                commonResult.setCode(400);
                commonResult.setMsg("您已经评价过这个商品了！");
                return commonResult;
            }
            
            boolean success = feedbackService.addFeedback(feedback);
            if (success) {
                commonResult.setCode(200);
                commonResult.setMsg("评价添加成功");
            } else {
                commonResult.setCode(400);
                commonResult.setMsg("评价添加失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            commonResult.setCode(500);
            commonResult.setMsg("评价添加失败: " + e.getMessage());
        }
        return commonResult;
    }

    @Operation(summary = "根据商品ID获取评价")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "查询成功"),
            @ApiResponse(responseCode = "500", description = "查询失败")
    })
    @GetMapping("/getByGoodsId")
    public CommonResult getByGoodsId(@RequestParam("goodsid") long goodsid) {
        CommonResult commonResult = new CommonResult();
        try {
            List<Feedback> feedbacks = feedbackService.getFeedbacksByGoodsId(goodsid);
            commonResult.setCode(200);
            commonResult.setMsg("查询成功");
            commonResult.setData(feedbacks);
        } catch (Exception e) {
            e.printStackTrace();
            commonResult.setCode(500);
            commonResult.setMsg("查询失败: " + e.getMessage());
        }
        return commonResult;
    }

    @Operation(summary = "检查用户是否已评价")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "查询成功"),
            @ApiResponse(responseCode = "500", description = "查询失败")
    })
    @GetMapping("/checkUserFeedback")
    public CommonResult checkUserFeedback(@RequestParam("goodsid") long goodsid, @RequestParam("userName") String userName) {
        CommonResult commonResult = new CommonResult();
        try {
            boolean hasFeedback = feedbackService.hasUserFeedback(goodsid, userName);
            commonResult.setCode(200);
            commonResult.setMsg("查询成功");
            commonResult.setData(hasFeedback);
        } catch (Exception e) {
            e.printStackTrace();
            commonResult.setCode(500);
            commonResult.setMsg("查询失败: " + e.getMessage());
        }
        return commonResult;
    }

    @Operation(summary = "删除评价")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "删除成功"),
            @ApiResponse(responseCode = "500", description = "删除失败")
    })
    @DeleteMapping("/delete")
    public CommonResult delete(@RequestParam("goodsid") long goodsid, @RequestParam("userName") String userName) {
        CommonResult commonResult = new CommonResult();
        try {
            boolean success = feedbackService.deleteFeedback(goodsid, userName);
            if (success) {
                commonResult.setCode(200);
                commonResult.setMsg("评价删除成功");
            } else {
                commonResult.setCode(400);
                commonResult.setMsg("评价删除失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            commonResult.setCode(500);
            commonResult.setMsg("评价删除失败: " + e.getMessage());
        }
        return commonResult;
    }
}