package org.example;

public class Encapsulation {
    // Private attribute (hanya bisa diakses lewat getter and setter)
    private String name;

    //Setter >> untuk mengisi nilai ke variabel private
    public void setName(String name) {
        this.name = name;
    }

    //Getter >> untuk mengambil nilai variabel private
    public String getName() {
        return name;
    }

    public static void main(String[] args) {
        // membuat object dari class Encapsulation
        Encapsulation mobil = new Encapsulation(); //object
        mobil.setName("Hyundai"); //memanggil setter
        System.out.println("Nama mobil: " + mobil.getName()); //memanggil getter
    }
}
