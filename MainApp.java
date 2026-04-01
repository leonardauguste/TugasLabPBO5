package edu.university.main;

import edu.university.model.Mahasiswa;
import edu.university.staff.*;
import edu.transport.*;
import edu.smartdevice.*;
import edu.ecommerce.*;

public class MainApp {
    public static void main(String[] args) {

        // SOAL 1
        Mahasiswa[] mhs = {
            new Mahasiswa("241401078", "Leonard Auguste", 3.7),
            new Mahasiswa("241401101", "Adil Busra", 4.0),
            new Mahasiswa("241401133", "Jeconia", 3.0)
        };

        for (Mahasiswa m : mhs) {
            m.tampilkan();
        }

        // SOAL 2
        Pegawai[] pegawai = {
            new Dosen("Pak Vincent", 7000000, 45),
            new StafAdministrasi("Bu Suratmi", 6400000, 30)
        };

        System.out.println("\nPegawai dan Gaji:");
        for (Pegawai p : pegawai) {
            System.out.println(p.getNama() + " - Gaji: " + p.hitungGaji());
        }

        //SOAL 3
        Mobil mobil = new Mobil("CRV", 180);
        Motor motor = new Motor("NMax", 160);

        System.out.println("\nWaktu Tempuh:");
        System.out.println("Mobil: " + mobil.hitungWaktuTempuh(120));
        System.out.println("Motor: " + motor.hitungWaktuTempuh(120));
    
        //SOAL 4
        SmartWatch sw = new SmartWatch();
        sw.chargeBattery(65);
        sw.connectWifi("Satu-USU");

        System.out.println("\nSmartWatch :");
        System.out.println("Battery: " + sw.getBatteryLevel());
        System.out.println("Connected: " + sw.isConnected());
        
        //SOAL 5
        Order order = new Order();

        Order.OrderItem[] items = {
            order.new OrderItem("Laptop", 20000000, 1),
            order.new OrderItem("Mouse", 550000, 2),
            order.new OrderItem("Keyboard", 899000, 1)
        };

        System.out.println("\nOrder :");
        order.tampilkanRincian(items);
    }
}