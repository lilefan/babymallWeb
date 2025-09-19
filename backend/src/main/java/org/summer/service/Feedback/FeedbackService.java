package org.summer.service.Feedback;

import org.summer.entity.Feedback;
import org.summer.entity.User;

import java.util.List;
import java.util.Map;

public interface FeedbackService {
    public boolean addFeedback(Feedback feedback);

    public boolean deleteFeedback(long goodsid, String userName);

    public boolean updateFeedback(Feedback feedback);

    public List<Feedback> getFeedbacks();

    public List<Feedback> getFeedbacksByGoodsId(long goodsid);

    public boolean hasUserFeedback(long goodsid, String userName);

    public Map<String,Object> getFeedbackPage(int currentPage, int size);

}
