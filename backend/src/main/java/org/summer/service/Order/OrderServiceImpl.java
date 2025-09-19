package org.summer.service.Order;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.summer.dao.OrderMapper;
import org.summer.entity.Order;
import org.summer.service.Goods.GoodsService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;



@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private GoodsService goodsService;

    @Override
    @Caching(evict = {
            @CacheEvict(value = "orders", allEntries = true),
            @CacheEvict(value = "orderPages", allEntries = true),
            @CacheEvict(value = "userOrders", allEntries = true)
    })
    public boolean addOrder(Order order) {
        boolean result = orderMapper.insert(order) > 0;
        if (result) {
            goodsService.incSalesAndDecStock(order.getGoodsid(), order.getCount());
        }
        return result;
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "order", key = "#id"),
            @CacheEvict(value = {"orders", "orderPages", "userOrders"}, allEntries = true)
    })
    public boolean deleteOrder(int id) {
        return orderMapper.delete(id) > 0;
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "order", key = "#order.orderid"),
            @CacheEvict(value = {"orders", "orderPages", "userOrders"}, allEntries = true)
    })
    public boolean updateOrder(Order order) {
        return orderMapper.update(order) > 0;
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "order", key = "#orderid"),
            @CacheEvict(value = {"orders", "orderPages", "userOrders"}, allEntries = true)
    })
    public boolean updateOrderStatus(long orderid, String status) {
        Order order = new Order();
        order.setOrderid(orderid);
        order.setStatus(status);
        return orderMapper.updateStatusOnly(order) > 0;
    }

    @Override
    @Cacheable(value = "orders", key = "'all_orders'")
    public List<Order> getOrders() {
        return orderMapper.findAll();
    }

    @Override
    @Cacheable(value = "userOrders", key = "#userName")
    public List<Order> getOrdersByUserName(String userName) {
        return orderMapper.findByUserName(userName);
    }

    @Override
    @Cacheable(value = "orderPages", key = "#currentPage + '_' + #size")
    public Map<String, Object> getOrderPage(int currentPage, int size) {
        int start = (currentPage - 1) * size;

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("total", orderMapper.findAll().size());
        resultMap.put("records", orderMapper.findByPage(start, size));
        return resultMap;
    }

    // 添加一个根据ID查询订单的方法，并添加缓存
    @Cacheable(value = "order", key = "#orderid")
    public Order getOrderById(long orderid) {
        return orderMapper.selectById(orderid); // 假设OrderMapper中有selectById方法
    }

    // 添加一个根据用户ID查询订单的方法，并添加缓存
    @Cacheable(value = "userOrdersById", key = "#uid")
    public List<Order> getOrdersByUid(long uid) {
        return orderMapper.findByUid(uid); // 假设OrderMapper中有findByUid方法
    }
}