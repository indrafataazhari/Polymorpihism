package Polimorphism;

import java.util.*;

abstract class Shape {
    abstract double area(); // method abstrak
}

class Circle extends Shape {
    double r;

    Circle(double r) {
        this.r = r;
    }

    @Override
    double area() {
        return Math.PI * r * r; // luas lingkaran
    }
}

class Rectangle extends Shape {
    double w, h;

    Rectangle(double w, double h) {
        this.w = w;
        this.h = h;
    }

    @Override
    double area() {
        return w * h; // luas persegi panjang
    }
}

public class Latihan2 {
    public static void main(String[] args) {

        List<Shape> bentuk = new ArrayList<>();
        bentuk.add(new Circle(3));
        bentuk.add(new Rectangle(4, 5));
        bentuk.add(new Circle(2));

        double totalLuas = 0;
        for (Shape s : bentuk) {
            totalLuas += s.area();
        }

        System.out.println("Total luas = " + totalLuas);
    }
}
