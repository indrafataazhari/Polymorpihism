package Polimorphism;

import java.util.*;

class Animal {
    void speak() {
        System.out.println("Hewan berbicara...");
    }
}

class Dog extends Animal {
    @Override
    void speak() {
        System.out.println("Anjing: Guk guk!");
    }

    void fetch() {
        System.out.println("Anjing mengambil tongkat!");
    }
}

class Bird extends Animal {
    @Override
    void speak() {
        System.out.println("Burung: Cuit cuit!");
    }
}

public class Latihan1 {
    public static void main(String[] args) {

        List<Animal> daftarHewan = new ArrayList<>();
        daftarHewan.add(new Dog());
        daftarHewan.add(new Bird());
        daftarHewan.add(new Dog());

        for (Animal hewan : daftarHewan) {
            hewan.speak();  // polimorfisme

            if (hewan instanceof Dog) {
                ((Dog) hewan).fetch(); // khusus untuk Dog
            }
        }
    }
}
