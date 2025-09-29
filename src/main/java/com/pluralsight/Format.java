package com.pluralsight;

public class Format {
    public static void main(String[] args) {
        formatName("Bob", "Smith");
    }

    private static void formatName(String firstname, String lastname) {
        System.out.printf("%s, %s", lastname, firstname);
    }
}
