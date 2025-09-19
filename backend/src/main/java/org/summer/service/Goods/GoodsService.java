package org.summer.service.Goods;

import org.summer.entity.Goods;
import java.util.List;
import java.util.Map;

public interface GoodsService {
    boolean addGoods(Goods goods);
    boolean deleteGoods(int goodsid);
    boolean updateGoods(Goods goods);
    List<Goods> getGoods();
    Map<String,Object> getGoodsPage(int currentPage, int size);

    // 新增
    Goods getGoodsById(long goodsid);
    List<Goods> getGoodsPageWithFilter(int currentPage, int size, String goodsSort, String keyword);
    int getGoodsCountWithFilter(String goodsSort, String keyword);
    int incSalesAndDecStock(long goodsid, int count);
    List<Goods> getRandomGoods(int count, String goodsSort, String keyword);
    List<Goods> getGoodsPageWithRandomOrder(int currentPage, int size, String goodsSort, String keyword);
}
