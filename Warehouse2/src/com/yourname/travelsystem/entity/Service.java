package com.yourname.travelsystem.entity;

import com.yourname.travelsystem.entity.WarehouseGoods;
import com.yourname.travelsystem.exception.StockNotEnoughException;
import java.util.List;

public interface WarehouseService {
    void addGoods(WarehouseGoods goods) throws IllegalArgumentException; // 入库（校验参数）
    void outGoods(String productId, int outNum) throws StockNotEnoughException; // 出库（校验库存）
    List<WarehouseGoods> checkStock(); // 盘点
}

// Service实现类
package com.yourname.travelsystem.service.impl;

import com.yourname.travelsystem.dao.WarehouseDao;
import com.yourname.travelsystem.dao.impl.WarehouseDaoImpl;
import com.yourname.travelsystem.entity.WarehouseGoods;
import com.yourname.travelsystem.exception.StockNotEnoughException;
import com.yourname.travelsystem.service.WarehouseService;

import java.util.List;

public class WarehouseServiceImpl implements WarehouseService {
    // 依赖DAO层
    private WarehouseDao warehouseDao = new WarehouseDaoImpl();

    @Override
    public void addGoods(WarehouseGoods goods) {
        // 业务校验：商品编码必须8位数字
        if (!goods.getProductId().matches("\\d{8}")) {
            throw new IllegalArgumentException("商品编码必须是8位数字");
        }
        // 校验商品是否已存在
        if (warehouseDao.getByProductId(goods.getProductId()) != null) {
            throw new IllegalArgumentException("商品编码已存在");
        }
        // 调用DAO入库
        boolean success = warehouseDao.addGoods(goods);
        if (!success) {
            throw new RuntimeException("商品入库失败");
        }
    }

    @Override
    public void outGoods(String productId, int outNum) throws StockNotEnoughException {
        WarehouseGoods goods = warehouseDao.getByProductId(productId);
        if (goods == null) {
            throw new IllegalArgumentException("商品不存在");
        }
        // 校验库存是否充足
        if (goods.getStockQuantity() < outNum) {
            throw new StockNotEnoughException("库存不足，当前库存：" + goods.getStockQuantity());
        }
        // 更新库存
        int newStock = goods.getStockQuantity() - outNum;
        warehouseDao.updateStock(productId, newStock);
    }

    @Override
    public List<WarehouseGoods> checkStock() {
        return List.of();
    }

    // 盘点方法实现（略）
}
