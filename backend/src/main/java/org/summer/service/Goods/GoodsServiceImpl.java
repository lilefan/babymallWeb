package org.summer.service.Goods;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.summer.dao.GoodsMapper;
import org.summer.entity.Goods;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;



@Service
public class GoodsServiceImpl implements GoodsService {
    @Autowired
    private GoodsMapper goodsMapper;

    @Override
    @Caching(evict = {
            @CacheEvict(value = "goods", allEntries = true),
            @CacheEvict(value = "goodsPages", allEntries = true),
            @CacheEvict(value = "goodsFiltered", allEntries = true),
            @CacheEvict(value = "randomGoods", allEntries = true)
    })
    public boolean addGoods(Goods goods) {
        return goodsMapper.insert(goods) > 0;
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "goods", key = "#goodsid"),
            @CacheEvict(value = {"goodsPages", "goodsFiltered", "randomGoods"}, allEntries = true)
    })
    public boolean deleteGoods(int goodsid) {
        return goodsMapper.delete(goodsid) > 0;
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "goods", key = "#goods.goodsid"),
            @CacheEvict(value = {"goodsPages", "goodsFiltered", "randomGoods"}, allEntries = true)
    })
    public boolean updateGoods(Goods goods) {
        return goodsMapper.update(goods) > 0;
    }

    @Override
    @Cacheable(value = "goods", key = "'all_goods'")
    public List<Goods> getGoods() {
        return goodsMapper.findAll();
    }

    @Override
    @Cacheable(value = "goodsPages", key = "#currentPage + '_' + #size")
    public Map<String, Object> getGoodsPage(int currentPage, int size) {
        int start = (currentPage - 1) * size;
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("total", goodsMapper.findAll().size());
        resultMap.put("rows", goodsMapper.findByPage(start, size));
        return resultMap;
    }

    @Override
    @Cacheable(value = "goods", key = "#goodsid")
    public Goods getGoodsById(long goodsid) {
        return goodsMapper.findById(goodsid);
    }

    @Override
    @Cacheable(value = "goodsFiltered", key = "#currentPage + '_' + #size + '_' + #goodsSort + '_' + #keyword")
    public List<Goods> getGoodsPageWithFilter(int currentPage, int size, String goodsSort, String keyword) {
        int start = (currentPage - 1) * size;
        return goodsMapper.findByPageWithFilter(start, size, goodsSort, keyword);
    }

    @Override
    @Cacheable(value = "goodsCount", key = "#goodsSort + '_' + #keyword")
    public int getGoodsCountWithFilter(String goodsSort, String keyword) {
        return goodsMapper.countWithFilter(goodsSort, keyword);
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "goods", key = "#goodsid"),
            @CacheEvict(value = {"goodsPages", "goodsFiltered", "randomGoods"}, allEntries = true)
    })
    public int incSalesAndDecStock(long goodsid, int count) {
        return goodsMapper.incSalesAndDecStock(goodsid, count);
    }

    @Override
    @Cacheable(value = "randomGoods", key = "#count + '_' + #goodsSort + '_' + #keyword")
    public List<Goods> getRandomGoods(int count, String goodsSort, String keyword) {
        return goodsMapper.findRandomGoods(count, goodsSort, keyword);
    }

    @Override
    @Cacheable(value = "goodsRandomOrder", key = "#currentPage + '_' + #size + '_' + #goodsSort + '_' + #keyword")
    public List<Goods> getGoodsPageWithRandomOrder(int currentPage, int size, String goodsSort, String keyword) {
        int start = (currentPage - 1) * size;
        return goodsMapper.findByPageWithRandomOrder(start, size, goodsSort, keyword);
    }
}