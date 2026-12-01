package com.sinuke.easy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FindMirrorExceptionTest {

    @ParameterizedTest
    @MethodSource("testData")
    void findMirrorException(int[] nums, int expected) {
        var solution = new FindMirrorException();
        assertEquals(expected, solution.findMirrorException(nums));
    }

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(new int[] {19, 18, 18, 18, 91}, 18),
                Arguments.of(new int[] {7}, -1)
        );
    }

}
