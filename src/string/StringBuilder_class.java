package string;

import java.lang.StringBuilder;

public class StringBuilder_class {

    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder(); // Empty, capacity default is: 16
        StringBuilder sb1 = new StringBuilder("Hello"); // Initialized with "Hello"
        StringBuilder sb11 = new StringBuilder("Hello World Java");
        StringBuilder sb2 = new StringBuilder(50); // Empty, capacity 50

        System.out.println("=== append(data)"); //Adds data (string, char, int, etc.) to the end.
        sb.append("Name: ").append("Nguyen Van A").append(", ").append("Age: ").append(25);
        System.out.println(sb);

        System.out.println("=== insert(int index, data"); //Chèn data vào vị trí chỉ định
        sb1.insert(5, " World");
        System.out.println(sb1);

        System.out.println("=== delete(start, end)"); //Xoá các kí tự từ start đến end-1.
        sb11.delete(5, 11);
        System.out.println(sb11);

        System.out.println("=== deleteCharAt(index)"); //Xoá 1 kí tự tại vị trí index
        sb11.deleteCharAt(0);
        System.out.println(sb11);

        System.out.println("=== replace(int start, int end, String str)"); //Replace chuỗi con từ vị trí start -> end-1 bằng chuỗi mới str
        StringBuilder sb3 = new StringBuilder("I love C++");
        sb3.replace(7, 10, "Java");
        System.out.println(sb3);

        System.out.println("=== substring(int start, [int end])"); //Cắt để lấy chuỗi con từ vị trí start -> [end-1] (nếu có)
        StringBuilder sb4 = new StringBuilder("Hello World");
        String sb44 = sb4.substring(6);
        System.out.println(sb44);

        System.out.println("=== setCharAt(int index, char ch)"); //Thay thế ký tự tại vị trí index trong chuỗi bằng ký tự mới ch
        StringBuilder sb5 = new StringBuilder("hello");
        sb5.setCharAt(0, 'H');
        System.out.println(sb5);

        System.out.println("=== reverse()"); //Đảo ngược toàn bộ chuỗi
        StringBuilder sb6 = new StringBuilder("hello");
        sb6.reverse();
        System.out.println(sb6);

        System.out.println("=== toString()"); //Chuyển đổi nội dung của StringBuilder thành chuỗi String
        StringBuilder sb7 = new StringBuilder("hello123");
        sb7.toString();
        System.out.println(sb7);

        System.out.println("=== length()"); //Trả về số lượng ký tự hiện có. Đây không phải là dung lượng bộ nhớ, mà là chiều dài thực sự của chuỗi.
        StringBuilder sb8 = new StringBuilder("hello123");
        System.out.println(sb8.length());

        System.out.println("=== capacity()"); //capacity() trả về dung lượng bộ nhớ nội bộ hiện có (16 + length())
        StringBuilder sb9 = new StringBuilder("Hi");
        System.out.println(sb9.capacity());

        System.out.println("=== ensureCapacity(minCapacity)");

        System.out.println("=== trimToSize()");

        System.out.println("=== setLength(newLength)");

    }
}
