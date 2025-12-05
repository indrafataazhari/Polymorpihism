package Polimorphism;

class Base {
    void f(Number n) {
        System.out.println("Base.f(Number)");
    }
}

class Sub extends Base {
    // Ini BUKAN overriding, tapi overloading
    void f(Integer i) {
        System.out.println("Sub.f(Integer)");
    }
}

public class Latihan4 {
    public static void main(String[] args) {

        Base b = new Sub();
        b.f(10); // 10 -> Integer, tapi yang dicari method milik Base

    }
}
