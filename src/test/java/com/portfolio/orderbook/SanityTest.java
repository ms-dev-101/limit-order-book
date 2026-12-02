package com.portfolio.orderbook;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class SanityTest {

    @Test
    void java25AndJunitWork() {
        record Ping(String message) {}
        var ping = new Ping("ready");

        assertThat(ping.message()).isEqualTo("ready");
    }
}