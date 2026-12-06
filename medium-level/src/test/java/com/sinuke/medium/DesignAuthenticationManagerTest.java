package com.sinuke.medium;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class DesignAuthenticationManagerTest {

    @ParameterizedTest
    @MethodSource("testData")
    void authenticationManagerTest(String[] operations, Object[] values, Object[] expected) {
        DesignAuthenticationManager.AuthenticationManager solution = null;
        Object[] actual = new Object[operations.length];

        for (int i = 0; i < operations.length; i++) {
            switch (operations[i]) {
                case "AuthenticationManager" -> {
                    solution = new DesignAuthenticationManager.AuthenticationManager((Integer) values[i]);
                    actual[i] = null;
                }

                case "generate" -> {
                    Object[] args = (Object[]) values[i];
                    solution.generate((String) args[0], (Integer) args[1]);
                    actual[i] = null;
                }

                case "renew" -> {
                    Object[] args = (Object[]) values[i];
                    solution.renew((String) args[0], (Integer) args[1]);
                    actual[i] = null;
                }

                case "countUnexpiredTokens" -> actual[i] = solution.countUnexpiredTokens((Integer) values[i]);

                default -> throw new IllegalArgumentException("Unknown operation " + operations[i]);
            }
        }

        assertArrayEquals(expected, actual);
    }

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(
                        new String[] {"AuthenticationManager", "renew", "generate", "countUnexpiredTokens", "generate", "renew", "renew", "countUnexpiredTokens"},
                        new Object[] {5, new Object[] {"aaa", 1}, new Object[] {"aaa", 2}, 6, new Object[] {"bbb", 7}, new Object[] {"aaa", 8}, new Object[] {"bbb", 10}, 15},
                        new Object[] {null, null, null, 1, null, null, null, 0}
                ),
                Arguments.of(
                        new String[] {"AuthenticationManager", "generate", "renew", "countUnexpiredTokens"},
                        new Object[] {3, new Object[] {"t1", 5}, new Object[] {"t1", 6}, 7},
                        new Object[] {null, null, null, 1}
                ),
                Arguments.of(
                        new String[] {"AuthenticationManager", "generate", "countUnexpiredTokens"},
                        new Object[] {5, new Object[] {"abc", 2}, 7},
                        new Object[] {null, null, 0}
                )
        );
    }

}
