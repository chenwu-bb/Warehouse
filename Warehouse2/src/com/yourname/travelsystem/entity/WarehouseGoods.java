package com.yourname.travelsystem.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class WarehouseGoods {
    private String productId;
    private String productName;
    private String category;
    private Integer supplierId; // 关联供应商ID
    private Integer stockQuantity;
    private BigDecimal unitPrice; // 用BigDecimal避免浮点数精度问题
    private LocalDate storageDate; // 日期类型
    private String location;
    private Integer status; // 1-正常，2-下架，3-缺货

    // 无参/有参构造、getter/setter（略）
}
