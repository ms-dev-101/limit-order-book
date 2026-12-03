package com.portfolio.orderbook;

public record Order(long id, Side side, long price, long quantity) {
}