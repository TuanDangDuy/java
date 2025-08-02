package oop.polymorphism;

public class Cat1 extends Animal1{

    // Ghi đè
    @Override
    public void sound() {
        System.out.println("Cat meows.");
    }

    // Khác tham số -> nạp chồng
    public void sound(String mood) {
        System.out.println("Cat meows " + mood);
    }
}