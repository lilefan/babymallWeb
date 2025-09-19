package org.summer.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.summer.entity.Goods;

import java.util.List;
@Mapper
public interface GoodsMapper {
    int insert(Goods goods);
    int delete(int goodsid);
    int update(Goods goods);
    List<Goods> findAll();
    List<Goods> findByPage(@Param("start") int start, @Param("size") int size);

    // 新增
    Goods findById(@Param("goodsid") long goodsid);
    List<Goods> findByPageWithFilter(@Param("start") int start, @Param("size") int size, @Param("goodsSort") String goodsSort, @Param("keyword") String keyword);
    int countWithFilter(@Param("goodsSort") String goodsSort, @Param("keyword") String keyword);
    int incSalesAndDecStock(@Param("goodsid") long goodsid, @Param("count") int count);
    List<Goods> findRandomGoods(@Param("count") int count, @Param("goodsSort") String goodsSort, @Param("keyword") String keyword);
    List<Goods> findByPageWithRandomOrder(@Param("start") int start, @Param("size") int size, @Param("goodsSort") String goodsSort, @Param("keyword") String keyword);
}
