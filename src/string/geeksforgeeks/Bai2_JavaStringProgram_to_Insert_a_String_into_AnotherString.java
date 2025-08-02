package string.geeksforgeeks;

public class Bai2_JavaStringProgram_to_Insert_a_String_into_AnotherString {
    public static void main(String[] args) {

        //Cach 1:
        String original = "I love programming";
        String toInsert = "Java ";

        String chuoiConCuaOriginal = original.substring(0, 7);
        String chuoiCon_Programming = original.substring(7);

        String result = chuoiConCuaOriginal + toInsert + chuoiCon_Programming;
        System.out.println(result);




        String result2 = insertAt("I love ", "you", 7);
        System.out.println(result2);
    }

    //Cach 2:
    public static String insertAt(String original, String toInsert, int position) {
        if (position < 0 || position > original.length()) {
            return original;
        }
        return original.substring(0, position) + toInsert + original.substring(position);
    }
}
