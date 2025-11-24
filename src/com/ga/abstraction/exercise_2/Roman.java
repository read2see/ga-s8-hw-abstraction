package com.ga.abstraction.exercise_2;

import java.util.LinkedHashMap;
import java.util.Map;

public class Roman {
    public static String intToRoman(int value) {

        LinkedHashMap<Integer, String> romanNumerals = new LinkedHashMap<>();

        romanNumerals.put(1000, "M");
        romanNumerals.put(900, "CM");
        romanNumerals.put(500, "D");
        romanNumerals.put(400,"CD");
        romanNumerals.put(100,"C");
        romanNumerals.put(90, "XC");
        romanNumerals.put(50, "L");
        romanNumerals.put(40, "XL");
        romanNumerals.put(10, "X");
        romanNumerals.put(9, "IX");
        romanNumerals.put(4,"IV");
        romanNumerals.put(5, "V");
        romanNumerals.put(1,"I");

        StringBuilder roman = new StringBuilder();

        for (Map.Entry<Integer, String> entry : romanNumerals.entrySet()) {
            while (value >= entry.getKey()) {
                roman.append(entry.getValue());
                value -= entry.getKey();
            }
        }

        return roman.toString();
    }

    public static void main(String[] args) {
        System.out.println(intToRoman(3));
        System.out.println(intToRoman(4));
        System.out.println(intToRoman(9));
        System.out.println(intToRoman(58));
        System.out.println(intToRoman(1994));
    }
}