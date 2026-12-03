package com.sinuke.medium;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class DesignSnapshotArrayTest {

    @ParameterizedTest
    @MethodSource("testData")
    void snapshotArrayTest(String[] operations, Object[] values, Object[] expected) {
        DesignSnapshotArray.SnapshotArray solution = null;
        Object[] actual = new Object[operations.length];

        for (int i = 0; i < operations.length; i++) {
            switch (operations[i]) {
                case "SnapshotArray" -> {
                    solution = new DesignSnapshotArray.SnapshotArray((Integer) values[i]);
                    actual[i] = null;
                }

                case "set" -> {
                    int[] vals = (int[]) values[i];
                    solution.set(vals[0], vals[1]);
                    actual[i] = null;
                }

                case "snap" -> actual[i] = solution.snap();

                case "get" -> {
                    int[] vals = (int[]) values[i];
                    actual[i] = solution.get(vals[0], vals[1]);
                }

                default -> throw new IllegalArgumentException("Unknown operation " + operations[i]);
            }
        }

        assertArrayEquals(expected, actual);
    }

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(
                        new String[] {"SnapshotArray", "set", "snap", "set", "get"},
                        new Object[] {3, new int[] {0, 5}, null, new int[] {0, 6}, new int[] {0, 0}},
                        new Object[] {null, null, 0, null, 5}
                ),
                Arguments.of(
                        new String[] {"SnapshotArray", "set", "snap", "set", "snap", "get", "get"},
                        new Object[] {2, new int[] {0, 1}, null, new int[] {0, 5}, null, new int[] {0, 0}, new int[] {0, 1}},
                        new Object[] {null, null, 0, null, 1, 1, 5}
                ),
                Arguments.of(
                        new String[] {"SnapshotArray", "snap", "get", "set", "snap", "get"},
                        new Object[] {1, null, new int[] {0, 0}, new int[] {0, 7}, null, new int[] {0, 1}},
                        new Object[] {null, 0, 0, null, 1, 7}
                ),
                Arguments.of(
                        new String[] {"SnapshotArray","set","snap","snap","snap","get","snap","snap","get"},
                        new Object[] {1, new int[] {0, 15}, null, null, null, new int[] {0, 2}, null, null, new int[] {0, 0}},
                        new Object[] {null,null,0,1,2,15,3,4,15}
                )
        );
    }

}
