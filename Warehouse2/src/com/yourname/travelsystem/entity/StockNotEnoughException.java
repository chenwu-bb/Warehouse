package com.yourname.travelsystem.entity;

// 库存不足异常
public class StockNotEnoughException extends Exception {
    public StockNotEnoughException(String message) {
        super(message);
    }
}
