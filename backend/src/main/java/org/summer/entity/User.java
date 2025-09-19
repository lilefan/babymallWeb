package org.summer.entity;

public class User {

  private int uid;
  private String userName;
  private String password;
  private String loginName;
  private String babyAge;
  private String userAddress;

  public int getUid() {
    return uid;
  }

  public void setUid(int uid) {
    this.uid = uid;
  }

  public String getUserName() {
    return userName;
  }

  public void setUserName(String userName) {
    this.userName = userName;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public String getLoginName() {
    return loginName;
  }

  public void setLoginName(String loginName) {
    this.loginName = loginName;
  }

  public String getBabyAge() {
    return babyAge;
  }

  public void setBabyAge(String babyAge) {
    this.babyAge = babyAge;
  }

  public String getUserAddress() {
    return userAddress;
  }

  public void setUserAddress(String userAddress) {
    this.userAddress = userAddress;
  }

}
