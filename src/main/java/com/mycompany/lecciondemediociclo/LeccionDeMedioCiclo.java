/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lecciondemediociclo;

public class LeccionDeMedioCiclo {
    
    public static void main(String[] args) {
        Driver driver1 = new Driver("Juanito","Mera",153,466789,5);
        Vehicle vehicle1 = new Vehicle( 1,"ANT-345", "Mazda",500);
        Routes ruta1 = new Routes( "2026-04-15","Centro",16.5,16,30,vehicle1, driver1);
        System.out.println(" DATOS DEL CONDUCTOR ");
        driver1.imprimir();

        
        System.out.println(" DATOS DEL VEHICULO ");
        vehicle1.imprimirV();

        
        System.out.println(" DATOS DE LAS RUTAS");
        ruta1.imprimirRutas();

        
        System.out.println(" TOTAL DE ENTREGAS DEL CONDUCTOR: " + driver1.calcularEntregas());
    }

}


