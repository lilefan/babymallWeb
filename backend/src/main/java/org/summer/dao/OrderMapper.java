package org.summer.dao;

import org.apache.ibatis.annotations.Mapper;
import org.summer.entity.Order;

import java.util.List;

@Mapper
public interface OrderMapper {
    public int insert(Order od);

    public int delete(int goodsid);

    public int update(Order od);

    public List<Order> findAll();

    public List<Order> findByPage(int start,int size);//分页查询

    public List<Order> findByUserName(String userName);

    int updateStatusOnly(Order order);

    Order selectById(long orderid);

    List<Order> findByUid(long uid);
}
