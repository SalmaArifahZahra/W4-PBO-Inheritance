/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.model.main;

import id.ac.polban.model.Departemen;
import id.ac.polban.model.Manager;
import id.ac.polban.model.Pegawai;
import id.ac.polban.model.Staff;


/**
 *
 * @author Dell
 */
public class Perkantoran {
    
    public static void main(String[] args) {

        Departemen[] daftarDepartemen = {
            new Departemen("Departemen Pemasaran"),
            new Departemen("Departemen Penelitian dan Pengembangan"),
            new Departemen("Departemen Produksi"),
            new Departemen("Departemen Penjualan"),
            new Departemen("Departemen Teknologi Informasi")
        };


        Pegawai p1 = new Pegawai();
        System.out.println(p1);

        Pegawai p2 = new Pegawai(101, "Salma Zahra", "Staff Keuangan", 10000000, "Bandung"); 
        System.out.println(p2);

 
        Manager m1 = new Manager(150, "Ridho Sulistyo", "Manager IT", 25000000, "Jakarta", "Senior", daftarDepartemen[4]);
        System.out.println(m1);

        Manager m2 = new Manager(200, "Angga Putra", "Manager Pemasaran", 20000000, "Bandung", "Junior", daftarDepartemen[0]);
        System.out.println(m2);

    
        Staff s1 = new Staff(301, "Tsuraya Andari", "Staff Administrasi", 6000000, "Bandung");
        s1.setDivisi("Administrasi");
        s1.setDepartemen(daftarDepartemen[1]);
        System.out.println(s1);

        Staff s2 = new Staff(302, "Rian Firmansyah", "Staff IT", 8000000, "Bandung");
        s2.setDivisi("Support");
        s2.setDepartemen(daftarDepartemen[4]);
        System.out.println(s2);


        System.out.println("\nJumlah Pegawai    : " + Pegawai.getJumlahPegawai());
        System.out.println("Jumlah Departemen : " + Departemen.getJumlahDepartemen());
    }
}
