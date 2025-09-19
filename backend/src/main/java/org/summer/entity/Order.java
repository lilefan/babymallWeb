package org.summer.entity;

import java.math.BigDecimal;

import java.io.Serializable; // 新增：导入序列化接口
import lombok.Data; // 若你用了Lombok，没有则保留自己的getter/setter

// 新增：implements Serializable
@Data
public class Order implements Serializable {
  // 新增：序列化版本号（固定写法，值可填1L）
  private static final long serialVersionUID = 1L;

  private long orderid;

  private BigDecimal price;

  private java.sql.Timestamp createTime;

  private long goodsid;

  private int count = 1;

  private String userName;

  private String status;


  public long getOrderid() {
    return orderid;
  }

  public void setOrderid(long orderid) {
    this.orderid = orderid;
  }


  public BigDecimal getPrice() {
    return price;
  }

  public void setPrice(BigDecimal price) {
    this.price = price;
  }


  public java.sql.Timestamp getCreateTime() {
    return createTime;
  }

  public void setCreateTime(java.sql.Timestamp createTime) {
    this.createTime = createTime;
  }


  public long getGoodsid() {
    return goodsid;
  }

  public void setGoodsid(long goodsid) {
    this.goodsid = goodsid;
  }

  public int getCount() {
    return count;
  }

  public void setCount(int count) {
    this.count = count;
  }

  public String getUserName() {
    return userName;
  }
  public void setUserName(String userName) {
    this.userName = userName;
  }

  public String getStatus() {
    return status;
  }
  public void setStatus(String status) {
    this.status = status;
  }

}
