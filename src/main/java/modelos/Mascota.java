/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author User
 */
public class Mascota extends Animal
{

    private String codigo;
    private float peso;
    private String fechaNacimiento;

    public Mascota() {}

    public Mascota(String nombre, String especie, String raza, int edad, float peso) {
        super(nombre, especie, raza, edad);
        this.peso = peso;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

   

    @Override
    public String toString() {
        return "Mascota: " + super.getNombre() + 
           " | Especie: " + super.getEspecie() + 
           " | Raza: " + super.getRaza() + 
           " | Edad: " + super.getEdad() + " años" +
           " | Peso: " + peso + "kg";
    }
}
