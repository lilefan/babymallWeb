package org.summer.entity;


public class Ad {

  private long aid;
  private String adName;
  private String adPassword;
  private String adLoginName;


  public long getAid() {
    return aid;
  }

  public void setAid(long aid) {
    this.aid = aid;
  }


  public String getAdName() {
    return adName;
  }

  public void setAdName(String adName) {
    this.adName = adName;
  }


  public String getAdPassword() {
    return adPassword;
  }

  public void setAdPassword(String adPassword) {
    this.adPassword = adPassword;
  }


  public String getAdLoginName() {
    return adLoginName;
  }

  public void setAdLoginName(String adLoginName) {
    this.adLoginName = adLoginName;
  }

}
