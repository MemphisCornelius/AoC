package aoc.day03;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

public class Day03Test {

    @Test
    public void testPart1_1() {
        var input = """
                #...#
                .....
                .....
                .....
                #...#
                """;
        assertEquals("1", new Day03().part1(input));
    }

    @Test
    public void testPart1_2() {
        var input = """
                .#..#
                .....
                .....
                .#..#
                .....
                """;
        assertEquals("1", new Day03().part1(input));
    }

    @Test
    public void testPart1_3() {
        var input = """
                .....
                .....
                .##..
                .##..
                .....
                """;
        assertEquals("1", new Day03().part1(input));
    }

    @Test
    public void testPart1_4() {
        var input = """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
                """;
        assertEquals("1", new Day03().part1(input));
    }

    @Test
    public void testPart1_5() {
        var input = """
                #..#
                .##.
                .##.
                #..#
                """;
        assertEquals("2", new Day03().part1(input));
    }

    @Test
    public void testPart1_6() {
        var input = """
                #...#
                .....
                ..#.#
                .....
                #.#.#
                """;
        assertEquals("2", new Day03().part1(input));
    }

    @Test
    public void testPart1_7() {
        var input = """
                #...#..
                .......
                ..#...#
                .......
                #...#..
                .......
                ..#...#
                """;
        assertEquals("2", new Day03().part1(input));
    }

    @Test
    public void testPart1_8() {
        var input = """
                .##..
                .##.#
                .....
                #.##.
                ..##.
                """;
        assertEquals("2", new Day03().part1(input));
    }

    @Test
    public void testPart1_9() {
        var input = """
                #.#.#
                .....
                #.#.#
                .....
                #.#.#
                """;
        assertEquals("5", new Day03().part1(input));
    }

    @Test
    public void testPart1_10() {
        var input = """
                #####
                #####
                #####
                #####
                #####
                """;
        assertEquals("30", new Day03().part1(input));
    }

    @Test
    public void testPart2_1() {
        var input = """
                #...#
                .....
                .....
                .....
                #...#
                """;
        assertEquals("1", new Day03().part1(input));
    }

    @Test
    public void testPart2_2() {
        var input = """
                .#...
                ....#
                .....
                #....
                ...#.
                """;
        assertEquals("1", new Day03().part1(input));
    }

    @Test
    public void testPart2_3() {
        var input = """
                ..#..
                .....
                #...#
                .....
                ..#..
                """;
        assertEquals("1", new Day03().part1(input));
    }

    @Test
    public void testPart2_4() {
        var input = """
                ....#..
                .......
                #......
                .......
                ......#
                .......
                ..#....
                """;
        assertEquals("1", new Day03().part1(input));
    }

    @Test
    public void testPart2_5() {
        var input = """
                #..#..#
                .......
                .......
                #..#..#
                .......
                .......
                #..#..#
                """;
        assertEquals("6", new Day03().part1(input));
    }

    @Test
    public void testPart2_6() {
        var input = """
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
                """;
        assertEquals("6", new Day03().part1(input));
    }

    @Test
    public void testPart2_7() {
        var input = """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
                """;
        assertEquals("5", new Day03().part1(input));
    }

    @Test
    public void testPart2_8() {
        var input = """
                #######
                #######
                #######
                #######
                #######
                #######
                #######
                """;
        assertEquals("196", new Day03().part1(input));
    }
}
