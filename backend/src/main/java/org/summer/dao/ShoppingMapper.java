package org.summer.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.summer.entity.Order;
import org.summer.entity.Shopping;

import java.util.List;

@Mapper
public interface ShoppingMapper {
    public int insert(Shopping shopping);

    public int delete(int shoppingid);

    public int update(Shopping shopping);

    public List<Shopping> findAll();

    public List<Shopping> findByPage(int start,int size);//分页查询

    // 根据用户ID查询购物车
    public List<Shopping> findByUid(@Param("uid") long uid);

    // 根据用户ID和商品ID查询购物车项
    public Shopping findByUidAndGoodsid(@Param("uid") long uid, @Param("goodsid") long goodsid);

    // 更新购物车商品数量
    public int updateCount(@Param("shoppingid") long shoppingid, @Param("count") int count);

    // 删除用户购物车中的商品
    public int deleteByUidAndGoodsid(@Param("uid") long uid, @Param("goodsid") long goodsid);

    // 清空用户购物车
    public int deleteByUid(@Param("uid") long uid);

    Shopping selectById(long shoppingid);
}