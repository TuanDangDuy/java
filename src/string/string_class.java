package string;

import java.util.Arrays;

public class string_class {
    public static void main(String[] args) {

        String str1 = "Hello World";
        String str2 = new String("Dang Duy Tuan Duy");


        System.out.println("=== length()"); //Trả về độ dài chuỗi
        int doDaiChuoi = "Hello World".length();
        System.out.println(doDaiChuoi);

        System.out.println("=== concat(String str)"); //Nối chuỗi
        String noiChuoi = "Hello ".concat("World");
        System.out.println(noiChuoi);

        System.out.println("=== charAt()"); //Lấy ký tự tại vị trí index
        char kiTu = "Programming".charAt(3);
        System.out.println(kiTu);

        System.out.println("=== substring(int begin)");	//Lấy chuỗi con từ vị trí begin đến hết
        String chuoiCon = "Java Code".substring(5);
        System.out.println(chuoiCon);

        System.out.println("=== substring(int begin, int end)"); //Lấy chuỗi con từ begin đến end-1
        String chuoiCon2 = "Công nghệ".substring(1, 4);
        System.out.println(chuoiCon2);

        System.out.println("=== toLowerCase()"); //Chuyển thành chữ thường
        String chuThuong = "VIỆT NAM".toLowerCase();
        System.out.println(chuThuong);

        System.out.println("=== toUpperCase()"); //Chuyển thành chữ hoa
        String chuHoa = "học java".toUpperCase();
        System.out.println(chuHoa);

        System.out.println("=== trim()"); //Xóa khoảng trắng đầu và cuối
        String xoaKhoangTrang = "  Xin chào  ".trim();
        System.out.println(xoaKhoangTrang);

        System.out.println("=== replace(char old, char new)"); //Thay thế ký tự
        String replaceKiTu = "Mèo con".replace('o', 'i');
        System.out.println(replaceKiTu);

        System.out.println("=== replaceAll(String regex, String new)"); //Thay thế chuỗi theo regex
        String replaceChuoi = "Tôi 20 tuổi".replaceAll("\\d+", "18");
        System.out.println(replaceChuoi);

        System.out.println("=== contains(CharSequence s)"); //Kiểm tra chuỗi có chứa chuỗi con
        boolean kiemTraChuoiCon = "Hello World".contains("World");
        System.out.println(kiemTraChuoiCon);

        System.out.println("=== startsWith(String prefix)");	//Kiểm tra chuỗi bắt đầu bằng prefix
        boolean kiemTraChuoi_prefix = "Xin chào".startsWith("xin"); //Java phân biệt chữ hoa & thường
        System.out.println(kiemTraChuoi_prefix);

        System.out.println("=== endsWith(String suffix)"); //Kiểm tra chuỗi kết thúc bằng suffix
        boolean kiemTraChuoi_suffix = "Xin chào".endsWith("chào");
        System.out.println(kiemTraChuoi_suffix);

        System.out.println("=== indexOf(String str)"); //Trả về vị trí đầu tiên của chuỗi con
        int viTriDauTienCuaChuoiCon = "Xin chào Việt Nam".indexOf("Việt");
        System.out.println(viTriDauTienCuaChuoiCon);

        System.out.println("=== lastIndexOf(String str)"); //Trả về vị trí cuối cùng của chuỗi con
        int viTriCuoiCungCuaChuoiCon = "Hello".lastIndexOf("l");
        System.out.println(viTriCuoiCungCuaChuoiCon);

        System.out.println("=== isEmpty()"); //Kiểm tra chuỗi rỗng
        boolean kiemtraChuoiRong = "".isEmpty();
        System.out.println(kiemtraChuoiRong);

        System.out.println("=== split(String regex)"); //Chia chuỗi thành mảng theo regex
        String[] tachChuoiThanhMang = "a,b,c".split(",");
        System.out.println(Arrays.toString(tachChuoiThanhMang));

        System.out.println("=== equals(Object obj)"); //So sánh chuỗi
        boolean soSanhChuoi = "Xin chào".equals("xin chào");
        System.out.println(soSanhChuoi);

        System.out.println("=== equalsIgnoreCase(String str)"); //So sánh không phân biệt hoa thường
        boolean soSanhChuoiIgnoreCase = "Xin chào".equals("xin chào");
        System.out.println(soSanhChuoiIgnoreCase);

        System.out.println("=== compareTo(String str)"); //So sánh thứ tự từ điển
        System.out.println("a".compareTo("b")); //a đứng trước b -> số âm
        System.out.println("b".compareTo("a")); //b đứng sau a -> số dương

        System.out.println("=== matches(String regex)"); //Kiểm tra chuỗi khớp regex
        boolean matches = "abc".matches("[a-z]+");
        System.out.println(matches);

        System.out.println("=== valueOf(type val)"); //Chuyển đổi giá trị thành chuỗi
        String valueOf = String.valueOf(123);
        System.out.println(valueOf);

        System.out.println("=== toCharArray()"); //Chuyển chuỗi thành 1 mảng các kí
        char[] ch = "hello".toCharArray();
        for (char c : ch) {
            System.out.println(c);
        }











//        // Trả về ký tự tại vị trí chỉ định
//        System.out.println("===charAt");
//        System.out.println(str1.charAt(0));
//        System.out.println(str2.charAt(1));
//
//        // Kiểm tra chuỗi con
//        System.out.println("===contains");
//        System.out.println(str1.contains("Hello"));
//        System.out.println(str2.contains("tuan"));
//
//        // Bắt đầu bằng...
//        System.out.println("===startsWith");
//        System.out.println(str1.startsWith("Hello"));
//        System.out.println(str2.startsWith("Duy"));
//
//        // Kết thúc bằng...
//        System.out.println("===endsWith");
//        System.out.println(str1.endsWith("World"));
//        System.out.println(str2.endsWith("Duy"));
//
//        // Tìm Vị trí đầu tiên của một ký tự or một chuỗi
//        System.out.println("===indexOf");
//        System.out.println(str1.indexOf("o"));
//        System.out.println(str2.indexOf("n", 3));
//
//        System.out.println(str2.indexOf("Duy", 6));
//
//        // Tìm Vị trí cuối cùng của ký tự
//        System.out.println(str1.lastIndexOf(""));

    }
}
