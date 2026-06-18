package com.specialcharacterchecker;

public class SpecialCharacterChecker {

    /**
     * Kiểm tra chuỗi có chứa ký tự đặc biệt hay không.
     */
    public static boolean hasSpecialCharacter(String input) {

        if (input == null) {
            return false;
        }

        return !input.matches("[a-zA-Z0-9]*");
    }

    public static void main(String[] args) {

        String text1 = "Hello123";
        String text2 = "Hello@123";

        System.out.println("Text 1: " + hasSpecialCharacter(text1));
        System.out.println("Text 2: " + hasSpecialCharacter(text2));
    }
}