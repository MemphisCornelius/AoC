package aoc.day03;

import aoc.Day;
import aoc.Utils;

import java.util.List;

public class Day03 implements Day {

    private static char[][] parseInput(String input) {
        List<String> lines = Utils.splitLines(input);

        var forrest = new char[lines.size()][];
        for (int i = 0; i < lines.size(); i++) {
            forrest[i] = lines.get(i).toCharArray();
        }

        return forrest;
    }

    @Override
    public String part1(String input) {
        var forrest = parseInput(input.trim());
        var counter = 0;

        for (int i = 0; i < forrest.length; i++) {
            for (int j = 0; j < forrest[i].length; j++) {
                for (int k = 1; k < Math.min(forrest.length - i, forrest[i].length - j); k++) {
                    if (forrest[i][j] == '#'
                            && forrest[i][j + k] == '#'
                            && forrest[i + k][j] == '#'
                            && forrest[i + k][j + k] == '#') {
                        counter++;
                    }
                }
            }
        }
        return String.valueOf(counter);
    }

    @Override
    public String part2(String input) {
        return input;
    }
}
