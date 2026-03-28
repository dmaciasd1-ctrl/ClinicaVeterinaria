/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.util.ArrayList;

/**
 *
 * @author User
 */
public class Propietario
{

    private String nombre;
    private String telefono;
    private String cedula;
    private String direccion;
    private ArrayList<Mascota> mascotas;

    public Propietario() {
    }

    public Propietario(String nombre, String telefono, String cedula) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.cedula = cedula;
        this.mascotas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public ArrayList<Mascota> getMascotas() {
        return mascotas;
    }

    public void setMascotas(ArrayList<Mascota> mascotas) {
        this.mascotas = mascotas;
    }

    public void agregarMascotas(Mascota m){
        this.mascotas.add(m);
    }
    
    @Override
    public String toString() {
        String info = "PROPIETARIO: " + nombre + " (Cedula: " + cedula + ")\n";
        info += "Telefono: " + telefono + "\n";
        info += "Mascotas registradas:\n";
        
        if(mascotas.isEmpty()){
            info += "No hay mascotas registradas";
        }else{
            for(Mascota m : mascotas){
                info += " -"+ m.getNombre()+ " (" + m.getEspecie() + ")\n";
            }
        }
        
        return info;
    }
}