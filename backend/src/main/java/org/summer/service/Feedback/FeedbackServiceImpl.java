package org.summer.service.Feedback;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.summer.dao.AdMapper;
import org.summer.dao.FeedbackMapper;
import org.summer.entity.Feedback;
import org.summer.entity.User;
import org.summer.service.Ad.AdService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


@Service //业务层
public class FeedbackServiceImpl implements FeedbackService {
    @Autowired //自动注入
    private FeedbackMapper feedbackMapper; //dao层接口

    @Override
    public boolean addFeedback(Feedback feedback) {
        return feedbackMapper.insert(feedback) > 0;
    }

    @Override
    public boolean deleteFeedback(long goodsid, String userName) {
        return feedbackMapper.deleteByGoodsIdAndUserName(goodsid, userName) > 0;
    }

    @Override
    public boolean updateFeedback(Feedback feedback) {
        return feedbackMapper.update(feedback) >0;
    }

    @Override
    public List<Feedback> getFeedbacks() {
        return feedbackMapper.findAll(); //调用dao层的方法
    }

    @Override
    public List<Feedback> getFeedbacksByGoodsId(long goodsid) {
        return feedbackMapper.findByGoodsId(goodsid);
    }

    @Override
    public boolean hasUserFeedback(long goodsid, String userName) {
        return feedbackMapper.findByGoodsIdAndUserName(goodsid, userName) != null;
    }

    @Override
    public Map<String, Object> getFeedbackPage(int currentPage, int size) {
        //计算分页起始行的索引start
        int start = (currentPage-1)*size;
        //创建Map对象用于存储分页查询的结果
        Map<String,Object> resultMap = new HashMap<>();
        resultMap.put("total",feedbackMapper.findAll().size());
        resultMap.put("rows",feedbackMapper.findByPage(start,size));
        return resultMap;
    }
}