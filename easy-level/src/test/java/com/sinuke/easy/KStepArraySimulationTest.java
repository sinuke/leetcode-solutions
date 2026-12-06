package com.sinuke.easy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class KStepArraySimulationTest {

    @ParameterizedTest
    @MethodSource("testData")
    void simulateArray(int[] nums, int k, int[] expected) {
        var solution = new KStepArraySimulation();
        assertArrayEquals(expected, solution.simulateArray(nums, k));
    }

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(new int[] {3,1,2,4,2}, 1, new int[] {3,0,2,5,2}),
                Arguments.of(new int[] {1,1,2,2}, 2, new int[] {-1,-1,2,2})
        );
    }

}
