package com.portfolio.orderbook;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class OrderBookTest {

    @Test
    void newOrderBookHasNoBestBidOrAsk() {
        var book = new OrderBook();

        assertThat(book.bestBid()).isEmpty();
        assertThat(book.bestAsk()).isEmpty();
    }
}