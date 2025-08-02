package string.geeksforgeeks;

import java.util.Arrays;

public class Bai4_JavaStringProgramToCheckAnagram {
    public static void main(String[] args) {
        String str1 = "Listen";
        String str2 = "Silent";

        String s1 = str1.replaceAll("\\s", "").toLowerCase();
        String s2 = str2.replaceAll("\\s", "").toLowerCase();

        if (s1.length() != s2.length()) {
            System.out.println("Không phải Anagram");
        } else {

            char[] arr1 = s1.toCharArray();
            char[] arr2 = s2.toCharArray();

            Arrays.sort(arr1);
            System.out.println(Arrays.toString(arr1));
            Arrays.sort(arr2);
            System.out.println(Arrays.toString(arr2));

            if (Arrays.equals(arr1, arr2)) {
                System.out.println("Là Anagram");
            } else {
                System.out.println("Không là Anagram");
            }
        }

    }
}
