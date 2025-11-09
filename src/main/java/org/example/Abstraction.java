package org.example;

public class Abstraction extends BaseModel {

    void draw() {
        System.out.println("Menggambar bentuk dari abstract class");
    }

    void sound() {
        System.out.println("Suara hewan dari interface");
    }

    public static void main(String[] args) {
        Abstraction shape = new Abstraction();
        shape.draw();
        shape.sound();
    }
}
