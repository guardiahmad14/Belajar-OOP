package org.example;

public class Inheritance extends BaseModel {

    public static void berhenti() {
        System.out.println("Mobil berhenti dari subClass");
    }

    public static void main(String[] args) {
        Inheritance mobil = new Inheritance();
        mobil.berjalan(); // Pemanggilan method dari Parent Class
        mobil.berhenti(); // Pemanggilan Method dari Sub Class
    }
}
