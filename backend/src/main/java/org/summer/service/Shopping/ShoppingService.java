package org.summer.service.Shopping;

import org.summer.entity.Order;
import org.summer.entity.Shopping;

import java.util.List;
import java.util.Map;

public interface ShoppingService {
    public boolean addShopping(Shopping shopping);
    public boolean deleteShopping(int orderid);
    public boolean updateShopping(Shopping shopping);
    public List<Shopping> getShoppings();

    public Map<String,Object> getShoppingPage(int currentPage, int size);

    // 根据用户ID查询购物车
    public List<Shopping> getShoppingByUid(long uid);

    // 添加商品到购物车
    public boolean addToCart(Shopping shopping);

    // 更新购物车商品数量
    public boolean updateCartCount(long shoppingid, int count);

    // 删除购物车商品
    public boolean deleteFromCart(long uid, long goodsid);

    // 清空用户购物车
    public boolean clearUserCart(long uid);
    Shopping getShoppingById(long shoppingid);
}
