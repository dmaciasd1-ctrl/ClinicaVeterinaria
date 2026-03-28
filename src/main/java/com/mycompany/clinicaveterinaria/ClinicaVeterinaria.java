/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.clinicaveterinaria;

import modelos.Consulta;
import modelos.Mascota;
import modelos.Medicamento;
import modelos.Propietario;
import modelos.Veterinario;

/**
 *
 * @author User
 */
public class ClinicaVeterinaria {

    public static void main(String[] args) {
        Propietario p1 = new Propietario("Carlos Perez","3004528190","1045283910");
        Propietario p2 = new Propietario("Ana Maria Restrepo","3159876543","1129583111");
        
        Mascota m1 = new Mascota("Toby","Perro","Golden",3, (float) 25.5);
        Mascota m2 = new Mascota("Luna","Gato","Siames",2, (float) 4.2);
        Mascota m3 = new Mascota("Coco", "Loro", "Amazonas" ,5, (float) 0.5);
        
        p1.agregarMascotas(m1);
        p1.agregarMascotas(m2);
        p2.agregarMascotas(m3);
        
        Veterinario v1 = new Veterinario("Dr. Ricardo Sierra", "Cirujano Veterinario");
        Veterinario v2 = new Veterinario("Dra. Elena Gomez", "Medicina General");
        
        Consulta c1 = new Consulta("2026-03-27", "Chequeo General", "Sano, requiere vitaminas");
        Consulta c2 = new Consulta("2026-03-28", "Dolor de estomago", "Infeccion leve");
        
        c1.agregarMedicamento("Multivitaminico Pet", "1 ml diario", 12000);
        c2.agregarMedicamento("Antibiotico Gotas", "5 gotas c/12h", 25000);
        c2.agregarMedicamento("Protector Gastrico", "1/2 pastilla", 8000);
        
        System.out.println("       SISTEMA DE GESTION CLINICA VETERINARIA       \n");
        System.out.println(">>> LISTADO DE CLIENTES Y PACIENTES:");
        System.out.println(p1);
        System.out.println(p2);
        
        System.out.println(">>> REGISTRO DE ATENCIONES MEDICAS:");
        v1.hacerConsulta(c1);
        System.out.println(c1);
        System.out.println("Medicamentos recetados: ");
        for(Medicamento m : c1.getMedicamentosRecetados()){
            System.out.println(" *"+m);
            v1.recetar(m);
        }
        
        System.out.println("----------------------------------------------------");
        v2.hacerConsulta(c2);
        System.out.println(c2);
        System.out.println("Medicamentos recetados:");
        for (Medicamento m : c2.getMedicamentosRecetados()) {
            System.out.println("   * " + m);
            v2.recetar(m);
        }
    }
}
