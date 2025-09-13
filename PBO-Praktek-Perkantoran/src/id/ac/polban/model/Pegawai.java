/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.model;

/**
 *
 * @author Dell
 */
public class Pegawai {
    private int idPegawai;
    private String namaPegawai;
    private String jabatan;
    private int gaji;
    private String alamat;
    private static int jumlahPegawai = 0;
    
    
    public Pegawai() {
        this.idPegawai = 0;
        this.namaPegawai = "Araxoo";
        this.jabatan = "Pegawai";
        this.gaji = 0;
        this.alamat = "Belum Ada Alamat";
        jumlahPegawai++;
        
    }
    
     // constructor
    public Pegawai(int idPegawai, String namaPegawai, String jabatan, int gaji, String alamat) {
        this.idPegawai = idPegawai;
        this.namaPegawai = namaPegawai;
        this.jabatan = jabatan;
        this.gaji = gaji;
        this.alamat = alamat;
        
        jumlahPegawai++;
    }
    
    
    //getter
    public static int getJumlahPegawai() {
        return jumlahPegawai;
    }
       
    public int getIdPegawai() {
        return idPegawai;
    }

    public String getNamaPegawai() {
        return namaPegawai;
    }

    public String getJabatan() {
        return jabatan;
    }

    public int getGaji() {
        return gaji;
    }
    
    public String getAlamat() {
        return alamat;
    }
    

    // Setter
    public void setIdPegawai(int idPegawai) {
        this.idPegawai = idPegawai;
    }

    public void setNamaPegawai(String namaPegawai) {
        this.namaPegawai = namaPegawai;
    }

    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }

    public void setGaji(int gaji) {
        this.gaji = gaji;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
    
    @Override
    public String toString() {
        return "Pegawai[ID=" + idPegawai + ", Nama=" + namaPegawai + ", Jabatan=" + jabatan + ", Gaji=Rp" + gaji + ", Alamat=" + alamat + "]";
    }
    
}
