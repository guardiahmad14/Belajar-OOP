package org.example;

public class Polymorphism extends BaseModel {

    @Override // untuk override/nimpa method dari parent class
    public void berjalan() {
        System.out.println("Mobil ini diambil dari Sub Class");
    }

    //contoh method overloading dengan tipe data berbeda
    public static int pertambahan(int a, int b) {
        return a + b;
    }

    public static double pertambahan(double a, double b) {
        return a + b;
    }

    public static float pertambahan(float a, float b){
        return a+b;
    }

    public static void main(String[] args) {
        Polymorphism mobil = new Polymorphism();
        mobil.berjalan(); // pemanggilan method dari parent class
        //method overloading
        System.out.println(pertambahan(10, 6)); // memanggil method pertambahan dengan param int
        System.out.println(pertambahan(10.5, 4.7)); // memanggil method pertambahan dengan param double
        System.out.println(pertambahan(3, 7)); //memanggil method pengurangan dengan param int
        System.out.println(pertambahan(88f, 12.5f)); //memanggil method pengurangan dengan param float
    }
}
