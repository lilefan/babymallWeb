package org.summer.entity;


public class Feedback {

  private long goodsid;
  private String userName;
  private String feedback;
  private java.sql.Timestamp feedbackTime;


  public long getGoodsid() {
    return goodsid;
  }

  public void setGoodsid(long goodsid) {
    this.goodsid = goodsid;
  }


  public String getUserName() {
    return userName;
  }

  public void setUserName(String userName) {
    this.userName = userName;
  }


  public String getFeedback() {
    return feedback;
  }

  public void setFeedback(String feedback) {
    this.feedback = feedback;
  }


  public java.sql.Timestamp getFeedbackTime() {
    return feedbackTime;
  }

  public void setFeedbackTime(java.sql.Timestamp feedbackTime) {
    this.feedbackTime = feedbackTime;
  }

}
