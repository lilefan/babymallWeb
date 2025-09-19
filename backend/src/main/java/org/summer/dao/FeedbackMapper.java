package org.summer.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.summer.entity.Feedback;

import java.util.List;
@Mapper
public interface FeedbackMapper {
    public int insert(Feedback feedb);

    public int delete(int goodsid);

    public int deleteByGoodsIdAndUserName(@Param("goodsid") long goodsid, @Param("userName") String userName);

    public int update(Feedback feedb);

    public List<Feedback> findAll();

    public List<Feedback> findByGoodsId(@Param("goodsid") long goodsid);

    public Feedback findByGoodsIdAndUserName(@Param("goodsid") long goodsid, @Param("userName") String userName);

    public List<Feedback> findByPage(int start,int size);//分页查询


}
