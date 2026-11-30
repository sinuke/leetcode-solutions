package com.sinuke.medium;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class DesignApplyDiscountEveryNOrdersTest {

    @ParameterizedTest
    @MethodSource("testData")
    void applyDiscountEveryNOrdersTest(String[] operations, Object[] values, Object[] expected) {
        DesignApplyDiscountEveryNOrders.Cashier solution = null;
        Object[] actual = new Object[operations.length];

        for (int i = 0; i < operations.length; i++) {
            switch (operations[i]) {
                case "Cashier" -> {
                    Object[] args = (Object[]) values[i];
                    solution = new DesignApplyDiscountEveryNOrders.Cashier((Integer) args[0], (Integer) args[1], (int[]) args[2], (int[]) args[3]);
                    actual[i] = null;
                }
                case "getBill" -> {
                    int[][] args = (int[][]) values[i];
                    actual[i] = solution.getBill(args[0], args[1]);
                }

                default -> throw new IllegalArgumentException("Unknown operation " + operations[i]);
            }
        }

        assertArrayEquals(expected, actual);
    }

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(
                        new String[] {"Cashier", "getBill", "getBill", "getBill", "getBill", "getBill", "getBill", "getBill"},
                        new Object[] {
                                new Object[] {3, 50, new int[] {1, 2, 3, 4, 5, 6, 7}, new int[] {100, 200, 300, 400, 300, 200, 100}},
                                new int[][] {{1, 2}, {1, 2}},
                                new int[][] {{3, 7}, {10, 10}},
                                new int[][] {{1, 2, 3, 4, 5, 6, 7}, {1, 1, 1, 1, 1, 1, 1}},
                                new int[][] {{4}, {10}},
                                new int[][] {{7, 3}, {10, 10}},
                                new int[][] {{7, 5, 3, 1, 6, 4, 2}, {10, 10, 10, 9, 9, 9, 7}},
                                new int[][] {{2, 3, 5}, {5, 3, 2}}
                        },
                        new Object[] {null, 500.0, 4000.0, 800.0, 4000.0, 4000.0, 7350.0, 2500.0}
                ),
                Arguments.of(
                        new String[] {"Cashier", "getBill", "getBill", "getBill"},
                        new Object[] {
                                new Object[] {1, 100, new int[] {1, 2}, new int[] {10, 20}},
                                new int[][] {{1}, {5}},
                                new int[][] {{1, 2}, {1, 1}},
                                new int[][] {{2}, {3}}
                        },
                        new Object[] {null, 0.0, 0.0, 0.0}
                ),
                Arguments.of(
                        new String[] {"Cashier", "getBill", "getBill", "getBill", "getBill"},
                        new Object[] {
                                new Object[] {2, 0, new int[] {5}, new int[] {7}},
                                new int[][] {{5}, {3}},
                                new int[][] {{5}, {3}},
                                new int[][] {{5}, {1}},
                                new int[][] {{5}, {1}}
                        },
                        new Object[] {null, 21.0, 21.0, 7.0, 7.0}
                ),
                Arguments.of(
                        new String[] {"Cashier", "getBill", "getBill"},
                        new Object[] {
                                new Object[] {2, 25, new int[] {3}, new int[] {33}},
                                new int[][] {{3}, {1}},
                                new int[][] {{3}, {1}}
                        },
                        new Object[] {null, 33.0, 24.75}
                )
        );
    }

}
