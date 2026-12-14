package com.sinuke.easy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LongestSubsequenceWithPrimeDifferencesITest {

    @ParameterizedTest
    @MethodSource("testData")
    void longestGoodSubsequence(int[] nums, int expected) {
        var solution = new LongestSubsequenceWithPrimeDifferencesI();
        assertEquals(expected, solution.longestGoodSubsequence(nums));
    }

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(new int[] {5,20,11}, 2),
                Arguments.of(new int[] {12,5,10,13,15,6}, 3)
        );
    }

}
