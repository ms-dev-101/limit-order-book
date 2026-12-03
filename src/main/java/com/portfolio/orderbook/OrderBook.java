package com.portfolio.orderbook;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NavigableMap;
import java.util.OptionalLong;
import java.util.TreeMap;

public class OrderBook {

    private final NavigableMap<Long, List<Order>> bids = new TreeMap<>(Comparator.reverseOrder());
    private final NavigableMap<Long, List<Order>> asks = new TreeMap<>();

    public List<Trade> add(Order incoming) {
        var trades = new ArrayList<Trade>();
        var oppositeBook = incoming.side() == Side.BUY ? asks : bids;
        long remaining = incoming.quantity();

        while (remaining > 0 && !oppositeBook.isEmpty()) {
            long bestOppositePrice = oppositeBook.firstKey();
            boolean priceMatches = incoming.side() == Side.BUY
                    ? bestOppositePrice <= incoming.price()
                    : bestOppositePrice >= incoming.price();

            if (!priceMatches) {
                break;
            }

            List<Order> level = oppositeBook.get(bestOppositePrice);
            Order resting = level.getFirst();
            long tradedQty = Math.min(remaining, resting.quantity());

            long buyId = incoming.side() == Side.BUY ? incoming.id() : resting.id();
            long sellId = incoming.side() == Side.SELL ? incoming.id() : resting.id();
            trades.add(new Trade(buyId, sellId, bestOppositePrice, tradedQty));

            remaining -= tradedQty;
            long restingLeft = resting.quantity() - tradedQty;

            if (restingLeft == 0) {
                level.removeFirst();
                if (level.isEmpty()) {
                    oppositeBook.remove(bestOppositePrice);
                }
            } else {
                level.set(0, new Order(resting.id(), resting.side(), resting.price(), restingLeft));
            }
        }

        if (remaining > 0) {
            var ownBook = incoming.side() == Side.BUY ? bids : asks;
            Order leftover = new Order(incoming.id(), incoming.side(), incoming.price(), remaining);
            ownBook.computeIfAbsent(leftover.price(), ignored -> new ArrayList<>()).add(leftover);
        }

        return trades;
    }

    public OptionalLong bestBid() {
        return bids.isEmpty() ? OptionalLong.empty() : OptionalLong.of(bids.firstKey());
    }

    public OptionalLong bestAsk() {
        return asks.isEmpty() ? OptionalLong.empty() : OptionalLong.of(asks.firstKey());
    }
}