/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author User
 */
public class Veterinario
{

    private String nombre;
    private String especialidad;
    private String tarjetaProfesional;

    public Veterinario() {}

    public Veterinario(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getTarjetaProfesional() {
        return tarjetaProfesional;
    }

    public void setTarjetaProfesional(String tarjetaProfesional) {
        this.tarjetaProfesional = tarjetaProfesional;
    }

    public void hacerConsulta (Consulta c){
        System.out.println("El Veterinario " + nombre + " esta atendiendo: " + c.getMotivo());
    }
    
    public void recetar(Medicamento m) {
        System.out.println("Recetando: " + m.getNombre());
    }

    @Override
    public String toString() {
        return "Veterinario: " + nombre + " (" + especialidad + ")";
    }
} 
