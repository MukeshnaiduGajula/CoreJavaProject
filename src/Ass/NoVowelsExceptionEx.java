package Ass;

import java.util.Scanner;

public class NoVowelsExceptionEx {

    // Make this static so it can be used inside static methods
    static class NoVowelsException extends Exception {
        public NoVowelsException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string:");
        String inputString = scanner.nextLine();

        try {
            checkVowels(inputString);
            System.out.println("Input string: " + inputString);
        } catch (NoVowelsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }

    public static void checkVowels(String str) throws NoVowelsException {
        boolean hasVowel = false;
        for (int i = 0; i < str.length(); i++) {
            char ch = Character.toLowerCase(str.charAt(i));
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                hasVowel = true;
                break;
            }
        }
        if (!hasVowel) {
            throw new NoVowelsException("No vowels found in the input string.");
        }
    }
}
