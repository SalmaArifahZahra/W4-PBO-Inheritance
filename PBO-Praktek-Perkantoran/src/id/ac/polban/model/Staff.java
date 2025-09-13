/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.model;

/**
 *
 * @author Dell
 */
public class Staff extends Pegawai{
    private String divisi;
    private Departemen departemen;

    public Staff(int idPegawai, String namaPegawai, String jabatan, int gaji, String alamat) {
        super(idPegawai, namaPegawai, jabatan, gaji, alamat);
        this.divisi = divisi;
        this.departemen = departemen; 
    }
    
    public String getDivisi(){
        return divisi;
    }
    
    public void setDivisi(String divisi){
        this.divisi = divisi;
    }
    
    public Departemen getDepartemen(){
        return departemen;
    }
    
    public void setDepartemen(Departemen departemen){
        this.departemen = departemen;
    }
    
    @Override
    public String toString() {
        return "Staff: [" + super.toString() + ", Divisi=" + divisi + ", Departemen=" + departemen.getNama() + "]";
    }
    
    
    
}
