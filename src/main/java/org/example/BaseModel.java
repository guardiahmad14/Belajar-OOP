package org.example;

public class BaseModel {

    //untuk inheritance
    public void berjalan() {
        System.out.println("Mobil ini berjalan dari Parent Class");
    }

    abstract class Shape { // class abstract
        abstract void draw();
    }

    interface Animal { //interface
        void sound();
    }
}
