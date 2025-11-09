/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

/**
 *
 * @author zettopiaa
 */
abstract class ShapeBase {
    abstract double area(); // wajib diimplementasikan oleh subclass

    void printArea() {
        System.out.println("Area = " + area());
    }
}

class Triangle extends ShapeBase {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

class Rectangle extends ShapeBase {
    double width, height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }
}

class Circle extends ShapeBase {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

// Public class sesuai permintaan
public class Shape {
    public static void main(String[] args) {
        // Array dari berbagai bentuk (polymorphism)
        ShapeBase[] shapes = {
            new Triangle(3, 4),
            new Rectangle(5, 2),
            new Circle(2.5)
        };

        double total = 0;

        for (ShapeBase s : shapes) {
            s.printArea(); // panggil method polymorphic
            total += s.area();
        }

        System.out.println("Total area of all shapes = " + total);
    }
}