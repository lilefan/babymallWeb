package org.summer.entity;

import java.io.Serializable; // 新增：导入序列化接口
import lombok.Data; // 若你用了Lombok，没有则保留自己的getter/setter

// 新增：implements Serializable
@Data
public class Shopping implements Serializable{
  // 新增：序列化版本号（固定写法，值可填1L）
  private static final long serialVersionUID = 1L;

  private long shoppingid;
  private long goodsid;
  private long uid;
  private String goodsName;
  private double goodsPrice;
  private int count;
  private String cover;


  public long getShoppingid() {
    return shoppingid;
  }

  public void setShoppingid(long shoppingid) {
    this.shoppingid = shoppingid;
  }


  public long getGoodsid() {
    return goodsid;
  }

  public void setGoodsid(long goodsid) {
    this.goodsid = goodsid;
  }


  public long getUid() {
    return uid;
  }

  public void setUid(long uid) {
    this.uid = uid;
  }

  public String getGoodsName() {
    return goodsName;
  }

  public void setGoodsName(String goodsName) {
    this.goodsName = goodsName;
  }

  public double getGoodsPrice() {
    return goodsPrice;
  }

  public void setGoodsPrice(double goodsPrice) {
    this.goodsPrice = goodsPrice;
  }

  public int getCount() {
    return count;
  }

  public void setCount(int count) {
    this.count = count;
  }

  public String getCover() {
    return cover;
  }

  public void setCover(String cover) {
    this.cover = cover;
  }

}
