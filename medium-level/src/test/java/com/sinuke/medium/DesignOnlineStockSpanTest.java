package com.sinuke.medium;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class DesignOnlineStockSpanTest {

    @ParameterizedTest
    @MethodSource("testData")
    void onlineStockSpanTest(String[] operations, Integer[] values, Object[] expected) {
        DesignOnlineStockSpan.StockSpanner solution = null;
        Object[] actual = new Object[operations.length];

        for (int i = 0; i < operations.length; i++) {
            switch (operations[i]) {
                case "StockSpanner" -> {
                    solution = new DesignOnlineStockSpan.StockSpanner();
                    actual[i] = null;
                }
                case "next" -> actual[i] = solution.next(values[i]);

                default -> throw new IllegalArgumentException("Unknown operation " + operations[i]);
            }
        }

        assertArrayEquals(expected, actual);
    }

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(
                        new String[] {"StockSpanner", "next", "next", "next", "next", "next", "next", "next"},
                        new Integer[] {null, 100, 80, 60, 70, 60, 75, 85},
                        new Object[] {null, 1, 1, 1, 2, 1, 4, 6}
                ),
                Arguments.of(
                        new String[] {"StockSpanner", "next", "next", "next", "next", "next"},
                        new Integer[] {null, 7, 34, 1, 2, 8},
                        new Object[] {null, 1, 2, 1, 2, 3}
                ),
                Arguments.of(
                        new String[] {"StockSpanner", "next", "next", "next", "next"},
                        new Integer[] {null, 5, 5, 5, 5},
                        new Object[] {null, 1, 2, 3, 4}
                )
        );
    }

}
