package com.yourname.travelsystem.entity;

import com.yourname.travelsystem.entity.WarehouseGoods;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

public interface WarehouseDao {
    // 商品入库
    boolean addGoods(WarehouseGoods goods);

    // 根据商品ID查询
    WarehouseGoods getByProductId(String productId);

    // 库存更新
    boolean updateStock(String productId, int newStock);

    // 仓库盘点（查询所有商品）
    List<WarehouseGoods> listAllGoods();
}

// DAO实现类
package com.yourname.travelsystem.dao.impl;

import com.yourname.travelsystem.dao.WarehouseDao;
import com.yourname.travelsystem.entity.WarehouseGoods;
import com.yourname.travelsystem.util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class WarehouseDaoImpl implements WarehouseDao {
    @Override
    public boolean addGoods(WarehouseGoods goods) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "INSERT INTO warehouse_goods (product_id, product_name, category, supplier_id, stock_quantity, unit_price, storage_date, location, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            // 设置参数（避免SQL注入）
            pstmt.setString(1, goods.getProductId());
            pstmt.setString(2, goods.getProductName());
            pstmt.setString(3, goods.getCategory());
            pstmt.setInt(4, goods.getSupplierId());
            pstmt.setInt(5, goods.getStockQuantity());
            pstmt.setBigDecimal(6, goods.getUnitPrice());
            pstmt.setDate(7, java.sql.Date.valueOf(goods.getStorageDate())); // LocalDate转SQL Date
            pstmt.setString(8, goods.getLocation());
            pstmt.setInt(9, goods.getStatus());

            return pstmt.executeUpdate() > 0; // 影响行数>0则成功
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(pstmt, conn);
        }
    }

    @Override
    public WarehouseGoods getByProductId(String productId) {
        return null;
    }

    @Override
    public boolean updateStock(String productId, int newStock) {
        return false;
    }

    @Override
    public List<WarehouseGoods> listAllGoods() {
        return List.of();
    }

    // 其他方法（getByProductId、updateStock等）实现类似，此处略
}
