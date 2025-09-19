package org.summer.service.Order;

import org.summer.entity.Order;
import java.util.List;
import java.util.Map;
public interface OrderService {
    public boolean addOrder(Order order);
    public boolean deleteOrder(int orderid);
    public boolean updateOrder(Order order);
    public List<Order> getOrders();
    public List<Order> getOrdersByUserName(String userName);

    public Map<String,Object> getOrderPage(int currentPage, int size);
    boolean updateOrderStatus(long orderid, String status);
    Order getOrderById(long orderid);
    List<Order> getOrdersByUid(long uid);
}
