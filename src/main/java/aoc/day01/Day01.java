package aoc.day01;

import aoc.Day;
import aoc.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day01 implements Day {

    @Override
    public String part1(String input) {
        List<String> lines = Utils.splitLines(input);

        var sorted = getSortedIdFrequencies(lines);
        Collections.reverse(sorted);
        return String.valueOf(multiplyTopThree(sorted));
    }

    @Override
    public String part2(String input) {
        List<String> lines = Utils.splitLines(input);

        var sorted = getSortedIdFrequencies(lines);
        return String.valueOf(multiplyTopThree(sorted));
    }

    private List<Map.Entry<String, Long>> getSortedIdFrequencies(List<String> ids) {
        var map = ids.stream()
                .collect(Collectors.groupingBy(id -> id, Collectors.counting()));
        var sorted = new ArrayList<>(map.entrySet().stream().toList());
        sorted.sort(Map.Entry.comparingByValue());
        return sorted;
    }

    private long multiplyTopThree(List<Map.Entry<String, Long>> idFrequencies) {
        return idFrequencies.stream().limit(3)
                .map(Map.Entry::getKey)
                .mapToLong(Long::parseLong)
                .reduce(1L, (left, right) -> left * right);
    }
}
