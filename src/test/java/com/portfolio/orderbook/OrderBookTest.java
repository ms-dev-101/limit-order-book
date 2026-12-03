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

        @Test
    void tracksHighestBidAndLowestAsk() {
        var book = new OrderBook();

        book.add(new Order(1L, Side.BUY, 100L, 10L));
        book.add(new Order(2L, Side.BUY, 105L, 5L));
        book.add(new Order(3L, Side.SELL, 110L, 8L));
        book.add(new Order(4L, Side.SELL, 108L, 4L));

        assertThat(book.bestBid()).hasValue(105L);
        assertThat(book.bestAsk()).hasValue(108L);
    }

        @Test
    void matchesBuyOrderAgainstRestingSellOrder() {
        var book = new OrderBook();

        var initialTrades = book.add(new Order(1L, Side.SELL, 100L, 10L));
        var matchTrades = book.add(new Order(2L, Side.BUY, 100L, 10L));

        assertThat(initialTrades).isEmpty();
        assertThat(matchTrades).containsExactly(new Trade(2L, 1L, 100L, 10L));
        assertThat(book.bestBid()).isEmpty();
        assertThat(book.bestAsk()).isEmpty();
    }

}