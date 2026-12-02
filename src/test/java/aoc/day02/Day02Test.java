package aoc.day02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class Day02Test {

    @Test
    public void testPart1_1() {
        // Given
        String input = "obbvb";

        // When
        String result = new Day02().part1(input);

        // Then
        assertEquals("16", result);
    }

    @Test
    public void testPart1_2() {
        assertEquals("11", new Day02().part1("roygbv"));
    }

    @Test
    public void testPart1_3() {
        assertEquals("30", new Day02().part1("vbgyor"));
    }

    @Test
    public void testPart1_4() {
        assertEquals("35", new Day02().part1("vvvvvv"));
    }

    @Test
    public void testPart2_1() {
        // Given
        String input = "rybryb";

        // When
        String result = new Day02().part2(input);

        // Then
        assertEquals("32", result);
    }

    @Test
    public void testPart2_2() {
        assertEquals("33", new Day02().part2("vrvbvg"));
    }

    @Test
    public void testPart2_3() {
        assertEquals("55", new Day02().part2("groovyyoyo"));
    }

    @Test
    public void testPart2_4() {
        assertEquals("103", new Day02().part2("roygbvroygbvroygbv"));
    }
}
