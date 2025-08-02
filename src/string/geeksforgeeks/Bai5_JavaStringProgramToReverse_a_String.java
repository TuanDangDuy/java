package string.geeksforgeeks;

public class Bai5_JavaStringProgramToReverse_a_String {
    public static void main(String[] args) {

        String str = "Hello World";

        StringBuilder sb = new StringBuilder(str);
        sb.reverse();
        String reversed = sb.toString();

        System.out.println(reversed);
    }
}