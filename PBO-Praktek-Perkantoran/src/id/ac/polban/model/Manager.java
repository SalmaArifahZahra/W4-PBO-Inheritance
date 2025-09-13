/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.model;

/**
 *
 * @author Dell
 */
public class Manager extends Pegawai {
    private String level;
    private Departemen departemen;

    public Manager(int idPegawai, String namaPegawai, String jabatan, int gaji, String alamat, String level, Departemen departemen) {
        super(idPegawai, namaPegawai, jabatan, gaji, alamat);
        this.departemen = departemen;
        this.level = level;
    }

    public String getLevel(){
        return level;
    }
    
    public void setLevel(){
        this.level = level;
    }
    
    public Departemen getDepartemen() {
        return departemen;
    }

    public void setDepartemen(Departemen departemen) {
        this.departemen = departemen;
    }
    
    @Override
    public String toString() {
        return "Manager: [" + super.toString() + ", Level=" + level + ", Departemen=" + departemen.getNama() + "]";
    }

    
    
    
}
