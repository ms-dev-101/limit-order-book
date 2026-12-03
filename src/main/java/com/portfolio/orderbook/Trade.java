package com.portfolio.orderbook;

public record Trade(long buyOrderId, long sellOrderId, long price, long quantity) {
}