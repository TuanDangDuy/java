package oop.encapsulation;

public class Person {
    //Tính đóng gói
//    Định nghĩa: Che giấu dữ liệu và chỉ cho phép truy cập thông qua các phương thức công khai (public methods).
//                Điều này bảo vệ dữ liệu khỏi việc bị thay đổi không mong muốn.

//    Cách thực hiện:
//    Sử dụng các từ khóa truy cập (private, protected, public) để kiểm soát quyền truy cập.
//    Cung cấp các phương thức getter và setter để thao tác với các thuộc tính riêng tư.

    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

}
