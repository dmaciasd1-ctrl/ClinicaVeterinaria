/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author User
 */
public class Medicamento
{

    private String nombre;
    private String dosis;
    private float precio;

    public Medicamento() {}

    public Medicamento(String nombre, String dosis, float precio) {
        this.nombre = nombre;
        this.dosis = dosis;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDosis() {
        return dosis;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    

    @Override
    public String toString() {
        return "Medicamento{" +
                "nombre='" + nombre + "'" +
                ", dosis='" + dosis + "'" +
                ", precio=" + precio +
                "}";
    }
}
