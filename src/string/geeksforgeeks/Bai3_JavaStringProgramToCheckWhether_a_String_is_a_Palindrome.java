package string.geeksforgeeks;

import java.lang.StringBuilder;

public class Bai3_JavaStringProgramToCheckWhether_a_String_is_a_Palindrome {
    public static void main(String[] args) {

        String input = "madam";

        String reversed = new StringBuilder(input).reverse().toString();
        if (input.equals(reversed)) {
            System.out.println("Chuỗi là Palindrome");
            System.out.println(reversed);
        } else {
            System.out.println("Không là chuỗi Palindrome");
        }
    }


}
