package org.summer.service.Shopping;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.summer.dao.OrderMapper;
import org.summer.dao.ShoppingMapper;
import org.summer.entity.Order;
import org.summer.entity.Shopping;
import org.summer.service.Order.OrderService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;




@Service
public class ShoppingServiceImpl implements ShoppingService {
    @Autowired
    private ShoppingMapper shoppingMapper;

    @Override
    @CacheEvict(value = {"shoppings", "shoppingPages", "userShoppings"}, allEntries = true)
    public boolean addShopping(Shopping shopping) {
        return shoppingMapper.insert(shopping) > 0;
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "shopping", key = "#shoppingid"),
            @CacheEvict(value = {"shoppings", "shoppingPages", "userShoppings"}, allEntries = true)
    })
    public boolean deleteShopping(int shoppingid) {
        return shoppingMapper.delete(shoppingid) > 0;
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "shopping", key = "#shopping.shoppingid"),
            @CacheEvict(value = {"shoppings", "shoppingPages", "userShoppings"}, allEntries = true)
    })
    public boolean updateShopping(Shopping shopping) {
        return shoppingMapper.update(shopping) > 0;
    }

    @Override
    @Cacheable(value = "shoppings", key = "'all_shoppings'")
    public List<Shopping> getShoppings() {
        return shoppingMapper.findAll();
    }

    @Override
    @Cacheable(value = "shoppingPages", key = "#currentPage + '_' + #size")
    public Map<String, Object> getShoppingPage(int currentPage, int size) {
        int start = (currentPage - 1) * size;

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("total", shoppingMapper.findAll().size());
        resultMap.put("records", shoppingMapper.findByPage(start, size));
        return resultMap;
    }

    @Override
    @Cacheable(value = "userShoppings", key = "#uid")
    public List<Shopping> getShoppingByUid(long uid) {
        return shoppingMapper.findByUid(uid);
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "userShoppings", key = "#shopping.uid"),
            @CacheEvict(value = {"shoppings", "shoppingPages"}, allEntries = true)
    })
    public boolean addToCart(Shopping shopping) {
        // 检查是否已存在该商品在购物车中
        Shopping existingItem = shoppingMapper.findByUidAndGoodsid(shopping.getUid(), shopping.getGoodsid());
        if (existingItem != null) {
            // 如果已存在，更新数量
            int newCount = existingItem.getCount() + shopping.getCount();
            return shoppingMapper.updateCount(existingItem.getShoppingid(), newCount) > 0;
        } else {
            // 如果不存在，新增
            return shoppingMapper.insert(shopping) > 0;
        }
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "shopping", key = "#shoppingid"),
            @CacheEvict(value = "userShoppings", allEntries = true),
            @CacheEvict(value = {"shoppings", "shoppingPages"}, allEntries = true)
    })
    public boolean updateCartCount(long shoppingid, int count) {
        return shoppingMapper.updateCount(shoppingid, count) > 0;
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "userShoppings", key = "#uid"),
            @CacheEvict(value = {"shoppings", "shoppingPages"}, allEntries = true)
    })
    public boolean deleteFromCart(long uid, long goodsid) {
        return shoppingMapper.deleteByUidAndGoodsid(uid, goodsid) > 0;
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "userShoppings", key = "#uid"),
            @CacheEvict(value = {"shoppings", "shoppingPages"}, allEntries = true)
    })
    public boolean clearUserCart(long uid) {
        return shoppingMapper.deleteByUid(uid) > 0;
    }

    // 添加一个根据ID查询购物车项的方法，并添加缓存
    @Cacheable(value = "shopping", key = "#shoppingid")
    public Shopping getShoppingById(long shoppingid) {
        return shoppingMapper.selectById(shoppingid); // 假设ShoppingMapper中有selectById方法
    }
}