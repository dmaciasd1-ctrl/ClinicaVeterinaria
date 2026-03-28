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
public class Consulta
{

    private String fecha;
    private String motivo;
    private String diagnostico;
    private ArrayList<Medicamento> medicamentosRecetados;

    public Consulta() {}

    public Consulta(String fecha, String motivo, String diagnostico) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.medicamentosRecetados = new ArrayList<>();
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public ArrayList<Medicamento> getMedicamentosRecetados() {
        return medicamentosRecetados;
    }

    public void setMedicamentosRecetados(ArrayList<Medicamento> medicamentosRecetados) {
        this.medicamentosRecetados = medicamentosRecetados;
    }

    public void agregarMedicamento(String nombre, String dosis, float precio){
        this.medicamentosRecetados.add(new Medicamento(nombre, dosis, precio));
    }
    
    @Override
    public String toString() {
        return "Consulta{" +
                "fecha='" + fecha + "'" +
                ", motivo='" + motivo + "'" +
                ", diagnostico='" + diagnostico + "'" + "\n" +
                "medicamentosRecetados=" + medicamentosRecetados +
                "}";
    }
}
