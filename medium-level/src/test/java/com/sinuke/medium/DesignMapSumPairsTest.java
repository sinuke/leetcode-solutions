package com.sinuke.medium;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class DesignMapSumPairsTest {

    @ParameterizedTest
    @MethodSource("testData")
    void mapSumPairsTest(String[] operations, Object[] values, Object[] expected) {
        DesignMapSumPairs.MapSum solution = null;
        Object[] actual = new Object[operations.length];

        for (int i = 0; i < operations.length; i++) {
            switch (operations[i]) {
                case "MapSum" -> {
                    solution = new DesignMapSumPairs.MapSum();
                    actual[i] = null;
                }
                case "insert" -> {
                    Object[] args = (Object[]) values[i];
                    solution.insert((String) args[0], (Integer) args[1]);
                    actual[i] = null;
                }
                case "sum" -> actual[i] = solution.sum((String) values[i]);

                default -> throw new IllegalArgumentException("Unknown operation " + operations[i]);
            }
        }

        assertArrayEquals(expected, actual);
    }

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(
                        new String[] {"MapSum", "insert", "sum", "insert", "sum"},
                        new Object[] {null, new Object[] {"apple", 3}, "ap", new Object[] {"app", 2}, "ap"},
                        new Object[] {null, null, 3, null, 5}
                ),
                Arguments.of(
                        new String[] {"MapSum", "insert", "sum", "insert", "sum", "sum"},
                        new Object[] {null, new Object[] {"apple", 3}, "apple", new Object[] {"apple", 2}, "ap", "a"},
                        new Object[] {null, null, 3, null, 2, 2}
                ),
                Arguments.of(
                        new String[] {"MapSum", "sum", "insert", "insert", "sum", "sum", "sum"},
                        new Object[] {null, "a", new Object[] {"a", 1}, new Object[] {"b", 2}, "a", "b", "abc"},
                        new Object[] {null, 0, null, null, 1, 2, 0}
                )
        );
    }

}
