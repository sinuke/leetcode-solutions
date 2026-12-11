package com.sinuke.medium;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class DesignWalkingRobotSimulationIITest {

    @ParameterizedTest
    @MethodSource("testData")
    void walkingRobotSimulationIITest(String[] operations, Object[] values, Object[] expected) {
        DesignWalkingRobotSimulationII.Robot solution = null;
        Object[] actual = new Object[operations.length];

        for (int i = 0; i < operations.length; i++) {
            switch (operations[i]) {
                case "Robot" -> {
                    int[] args = (int[]) values[i];
                    solution = new DesignWalkingRobotSimulationII.Robot(args[0], args[1]);
                    actual[i] = null;
                }

                case "step" -> {
                    solution.step((Integer) values[i]);
                    actual[i] = null;
                }

                case "getPos" -> actual[i] = solution.getPos();

                case "getDir" -> actual[i] = solution.getDir();

                default -> throw new IllegalArgumentException("Unknown operation " + operations[i]);
            }
        }

        assertArrayEquals(expected, actual);
    }

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(
                        new String[] {"Robot", "step", "step", "getPos", "getDir", "step", "step", "step", "getPos", "getDir"},
                        new Object[] {new int[] {6, 3}, 2, 2, null, null, 2, 1, 4, null, null},
                        new Object[] {null, null, null, new int[] {4, 0}, "East", null, null, null, new int[] {1, 2}, "West"}
                ),
                Arguments.of(
                        new String[] {"Robot", "getPos", "getDir", "step", "getPos", "getDir", "step", "getPos", "getDir"},
                        new Object[] {new int[] {2, 2}, null, null, 4, null, null, 1, null, null},
                        new Object[] {null, new int[] {0, 0}, "East", null, new int[] {0, 0}, "South", null, new int[] {1, 0}, "East"}
                ),
                Arguments.of(
                        new String[] {"Robot", "step", "getPos", "getDir", "step", "getPos", "getDir", "step", "getPos", "getDir"},
                        new Object[] {new int[] {3, 2}, 13, null, null, 3, null, null, 2, null, null},
                        new Object[] {null, null, new int[] {1, 0}, "East", null, new int[] {1, 1}, "West", null, new int[] {0, 0}, "South"}
                )
        );
    }

}
