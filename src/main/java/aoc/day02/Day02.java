package aoc.day02;

import aoc.Day;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

public class Day02 implements Day {

    @Override
    public String part1(String input) {
        return String.valueOf(calculateDistance(input.trim()));
    }

    private int calculateDistance(String program) {
        final var waypoints = "roygbv";
        var distance = 0;

        var cur = 0;
        for (char c : program.toCharArray()) {
            var next = waypoints.indexOf(c);

            if (cur == next) {
                distance += waypoints.length();
            } else if (next > cur) {
                distance += (next - cur);
            } else {
                distance += waypoints.length() - (cur - next);
            }
            cur = next;
        }
        return distance;
    }

    @Override
    public String part2(String input) {
        final var sortingOrder = "rvbgyo";

        var program = new ArrayList<>(input.trim().chars().mapToObj(c -> (char) c).toList());
        program.sort(Comparator.comparingInt(sortingOrder::indexOf));

        var rearrangedProgram = program.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(""));

        return String.valueOf(calculateDistance(rearrangedProgram));
    }
}
