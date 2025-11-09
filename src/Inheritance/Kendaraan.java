/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

/**
 *
 * @author zettopiaa
 */
class Vehicle {
    String brand;

    // Method untuk menampilkan perilaku umum kendaraan
    void start() {
        System.out.println("Vehicle starts");
    }
}

class Car extends Vehicle {
    // Override method start() milik Vehicle
    @Override
    void start() {
        System.out.println("Car starts with a key");
    }
}

class Motorcycle extends Vehicle {
    // Override method start() milik Vehicle
    @Override
    void start() {
        System.out.println("Motorcycle starts with a button");
    }
}

public class Kendaraan {
    public static void main(String[] args) {
        // Membuat array berisi beberapa objek Vehicle (polymorphism)
        Vehicle[] vehicles = {
            new Car(),
            new Motorcycle(),
            new Car()
        };

        // Memanggil method start() milik masing-masing objek
        for (Vehicle v : vehicles) {
            v.start(); // runtime akan memanggil versi subclass
        }
    }
}
