package oop.polymorphism;

public class Animal1 {
    //Tính đa hình

//    Định nghĩa: Cho phép một hành động được thực hiện theo nhiều cách khác nhau, thông qua nạp chồng phương thức (method overloading) hoặc ghi đè phương thức (method overriding).

    //    Cách thực hiện:
//    Nạp chồng: Nhiều phương thức cùng tên nhưng khác tham số trong cùng một lớp.
//    Ghi đè: Lớp con định nghĩa lại phương thức của lớp cha (sử dụng @Override).

    public void sound() {
        System.out.println("Animal makes a sound.");
    }
}
