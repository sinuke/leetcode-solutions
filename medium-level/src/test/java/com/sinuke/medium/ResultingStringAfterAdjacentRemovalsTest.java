package com.sinuke.medium;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ResultingStringAfterAdjacentRemovalsTest {

    @ParameterizedTest
    @MethodSource("testData")
    void resultingString(String s, String expected) {
        var solution = new ResultingStringAfterAdjacentRemovals();
        assertEquals(expected, solution.resultingString(s));
    }

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of("abc", "c"),
                Arguments.of("adcb", ""),
                Arguments.of("zadb", "db")
        );
    }

}
