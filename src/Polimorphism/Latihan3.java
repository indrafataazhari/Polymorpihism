package Polimorphism;

import java.util.*;

interface Payable {
    double pay(); // method untuk melakukan pembayaran
}

class Employee implements Payable {
    double gajiTetap;

    Employee(double gajiTetap) {
        this.gajiTetap = gajiTetap;
    }

    public double pay() {
        return gajiTetap; // gaji langsung dibayar
    }
}

class Contractor implements Payable {
    double tarifPerJam;
    int jumlahJam;

    Contractor(double tarifPerJam, int jumlahJam) {
        this.tarifPerJam = tarifPerJam;
        this.jumlahJam = jumlahJam;
    }

    public double pay() {
        return tarifPerJam * jumlahJam; // perhitungan bayar kontraktor
    }
}

public class Latihan3 {
    public static void main(String[] args) {

        List<Payable> daftarPembayaran = new ArrayList<>();
        daftarPembayaran.add(new Employee(5000000));
        daftarPembayaran.add(new Contractor(100000, 40));
        daftarPembayaran.add(new Employee(4500000));

        double total = 0;
        for (Payable p : daftarPembayaran) {
            total += p.pay();
        }

        System.out.println("Total pembayaran = " + total);
    }
}
