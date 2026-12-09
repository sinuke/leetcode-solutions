package com.sinuke.medium;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class DesignMemoryAllocatorTest {

    @ParameterizedTest
    @MethodSource("testData")
    void memoryAllocatorTest(String[] operations, Object[] values, Object[] expected) {
        DesignMemoryAllocator.Allocator solution = null;
        Object[] actual = new Object[operations.length];

        for (int i = 0; i < operations.length; i++) {
            switch (operations[i]) {
                case "Allocator" -> {
                    solution = new DesignMemoryAllocator.Allocator((Integer) values[i]);
                    actual[i] = null;
                }

                case "allocate" -> {
                    int[] args = (int[]) values[i];
                    actual[i] = solution.allocate(args[0], args[1]);
                }

                case "freeMemory" -> actual[i] = solution.freeMemory((Integer) values[i]);

                default -> throw new IllegalArgumentException("Unknown operation " + operations[i]);
            }
        }

        assertArrayEquals(expected, actual);
    }

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(
                        new String[] {"Allocator", "allocate", "allocate", "allocate", "freeMemory", "allocate", "allocate", "allocate", "freeMemory", "allocate", "freeMemory"},
                        new Object[] {10, new int[] {1, 1}, new int[] {1, 2}, new int[] {1, 3}, 2, new int[] {3, 4}, new int[] {1, 1}, new int[] {1, 1}, 1, new int[] {10, 2}, 7},
                        new Object[] {null, 0, 1, 2, 1, 3, 1, 6, 3, -1, 0}
                ),
                Arguments.of(
                        new String[] {"Allocator","freeMemory","allocate","allocate","allocate","allocate","freeMemory","allocate","freeMemory"},
                        new Object[] {5, 4, new int[] {9,5}, new int[] {5,8}, new int[] {4,8},new int[] {3,2}, 6, new int[] {9,9}, 6},
                        new Object[] {null,0,-1,0,-1,-1,0,-1,0}
                ),
                Arguments.of(
                        new String[] {"Allocator", "allocate", "allocate", "allocate", "freeMemory", "allocate", "freeMemory", "allocate"},
                        new Object[] {3, new int[] {1, 1}, new int[] {1, 2}, new int[] {1, 1}, 1, new int[] {2, 5}, 2, new int[] {3, 5}},
                        new Object[] {null, 0, 1, 2, 2, -1, 1, 0}
                )
        );
    }

}
