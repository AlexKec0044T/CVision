package com.pushker.cvision.input;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputResume {

    public static List<String> parseSkills(String input) {
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
    }
}