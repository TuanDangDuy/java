package string.geeksforgeeks;

public class Bai1_JavaStringProgramToPrintEvenLengthWords {
    public static void main(String[] args) {
        String s = "This is a java language";
        String[] words = s.split(" ");

        for (String word : words) {
            if (word.length() %2 == 0) {
                System.out.println(word);
            }
        }
    }
}
