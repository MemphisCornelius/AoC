package aoc.day01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

public class Day01Test {
    static String input = """
                57
                55
                57
                76
                78
                57
                45
                43
                78
                43
                76
                43
                78
                57
                45
                57
                76
                43
                43
                76""";

    @Test
    public void testPart1() {
        // When
        String result = new Day01().part1(input);

        // Then
        assertEquals("186276", result);
    }

    @Test
    public void testPart2() {
        // When
        String result = new Day01().part2(input);

        // Then
        assertEquals("193050", result);
    }
}
