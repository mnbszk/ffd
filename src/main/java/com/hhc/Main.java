package com.hhc;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class Main {
    static void main() {
        var numbers = new ArrayList<Integer>();
        var rand =  new Random();
        for (int i = 0; i < 100; i++) {
            numbers.add(rand.nextInt(99) + 1);
        }
        var max = numbers.stream().max(Comparator.naturalOrder()).orElse(0);
        var capacity = max * 3;

        System.out.println(numbers);
        System.out.println("Num of numbers: " + numbers.size());
        System.out.println("Max number: " + max);
        System.out.println("Avg number: " + numbers.stream().mapToInt(Integer::intValue).average().orElse(0));

        System.out.println("\n[binPacking]");
        var result = Main.binPacking(numbers, capacity);
        System.out.println("num of groups: " + result.size());
        for (var group : result) {
            System.out.println(group);
        }

        System.out.println("\n[grouping]");
        var result2 = Main.grouping(numbers, capacity);
        System.out.println("num of groups: " + result2.size());
        for (var group : result2) {
            System.out.println(group);
        }
    }

    static List<List<Integer>> binPacking(List<Integer> numbers, int max) {
        List<List<Integer>> groups = new ArrayList<>();

        var sorted = numbers.stream().sorted(Comparator.reverseOrder()).toList();

        for (int num : sorted) {
            boolean placed = false;

            for (var group : groups) {
                var sum = group.stream().mapToInt(Integer::intValue).sum();
                if (sum + num <= max) {
                    group.add(num);
                    placed = true;
                    break;
                }
            }

            if (!placed) {
                List<Integer> group = new ArrayList<>();
                group.add(num);
                groups.add(group);
            }
        }

        return groups;
    }

    static List<List<Integer>> grouping(List<Integer> numbers, int max) {
        List<List<Integer>> groups = new ArrayList<>();

        int sum = 0;
        List<Integer> group = new ArrayList<>();
        for (int num : numbers) {
            if (sum + num <= max) {
                sum += num;
            } else {
                groups.add(group);

                group = new ArrayList<>();
                sum = num;
            }

            group.add(num);
        }
        groups.add(group);

        return groups;
    }
}
