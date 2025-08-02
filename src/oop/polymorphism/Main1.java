package oop.polymorphism;

public class Main1 {
    public static void main(String[] args) {
        Animal1 cat1 = new Cat1();
        cat1.sound();
        ((Cat1) cat1).sound("happily");

    }
}
