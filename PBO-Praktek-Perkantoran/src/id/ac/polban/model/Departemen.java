/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.model;

/**
 *
 * @author Dell
 */
public class Departemen {
    private String nama;
    private static int jmlDepartemen = 0;
    
    
    // Constructor
    public Departemen(String nama) {
        this.nama = nama;
        jmlDepartemen++; 
    }

    // Getter
    public String getNama() {
        return nama;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    
    public static int getJumlahDepartemen() {
        return jmlDepartemen;
    }
}
