package org.summer.entity;

import java.io.Serializable; // 新增：导入序列化接口
import lombok.Data; // 若你用了Lombok，没有则保留自己的getter/setter

// 新增：implements Serializable
@Data
public class Goods implements Serializable {
  // 新增：序列化版本号（固定写法，值可填1L）
  private static final long serialVersionUID = 1L;

  private long goodsid;
  private String goodsName;
  private double goodsPrice;
  private long goodsNum;
  private String goodsSales;
  private String goodsSort;
  private String cover;
  private String description;
  private String goodsDetail;
  private String goodsLabel;


  public long getGoodsid() {
    return goodsid;
  }

  public void setGoodsid(long goodsid) {
    this.goodsid = goodsid;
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


  public long getGoodsNum() {
    return goodsNum;
  }

  public void setGoodsNum(long goodsNum) {
    this.goodsNum = goodsNum;
  }


  public String getGoodsSales() {
    return goodsSales;
  }

  public void setGoodsSales(String goodsSales) {
    this.goodsSales = goodsSales;
  }


  public String getGoodsSort() {
    return goodsSort;
  }

  public void setGoodsSort(String goodsSort) {
    this.goodsSort = goodsSort;
  }

  public String getCover() { return cover; }
  public void setCover(String cover) { this.cover = cover; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
  public String getGoodsDetail() { return goodsDetail; }
  public void setGoodsDetail(String goodsDetail) { this.goodsDetail = goodsDetail; }
  public String getGoodsLabel() { return goodsLabel; }
  public void setGoodsLabel(String goodsLabel) { this.goodsLabel = goodsLabel; }

}
