# Limit Order Book

An in-memory, database-free limit order book and matching engine written in modern Java 25.

## Features
- Price-time priority matching for `BUY` and `SELL` limit orders
- Immutable domain types using Java `record` and `enum` (`Order`, `Trade`, `Side`)
- Primitive `long` prices and `OptionalLong` for allocation-friendly best bid/ask lookups
- Automated Continuous Integration (CI) with GitHub Actions, Maven, JUnit Jupiter, and AssertJ

## Design Decisions
- **`TreeMap` price levels:** Keeps bids sorted highest-first (`Comparator.reverseOrder()`) and asks sorted lowest-first for fast best-price lookups.
- **Integer (`long`) prices:** Avoids floating-point rounding errors and `BigDecimal` allocation overhead.

## Running Tests
```bash
mvn test
```

## Next Up
- Order cancellation by ID
- Expanded test coverage for partial fills, multi-level sweeps, and input validation