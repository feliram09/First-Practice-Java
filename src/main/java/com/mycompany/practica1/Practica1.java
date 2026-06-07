/**
 * Practica #1
 * Felipe Ramírez
 */


package com.mycompany.practica1;
import javax.swing.JOptionPane;

public class Practica1 {

    public static void main(String[] args) {
        
        String nombreEmpleado = JOptionPane.showInputDialog("Ingrese su nombre:");
        
        int salarioEmpleado = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su salario:\n"
                + "Sin puntos/comas\n"
                + "Ni signos"));
        
        int tipoEmpleado = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero dependiendo si es: \n"
        + "1- Junior\n"
        + "2- Semi-senior\n"
        + "3- Senior"));
        
        
 //-----------------------------------------------------------------------------------------------------------
 
 
        String categoriaSalarial = "";
        if (salarioEmpleado < 1000) {
            categoriaSalarial = "Salario Bajo";
            JOptionPane.showMessageDialog(null, categoriaSalarial);
        } 
        else if(salarioEmpleado >= 1000 && salarioEmpleado < 3000){
            categoriaSalarial = "Salario Medio";
            JOptionPane.showMessageDialog(null, categoriaSalarial);
        }
        else if(salarioEmpleado >= 3000 && salarioEmpleado < 8000){
            categoriaSalarial = "Salario Alto";
            JOptionPane.showMessageDialog(null, categoriaSalarial);
        }
        else{
            categoriaSalarial = "Salario Muy Alto";
            JOptionPane.showMessageDialog(null, categoriaSalarial);
        }
        
        
//-----------------------------------------------------------------------------------------------------------


        double salarioEmpleadoFinal = 0;
        double porcentajeAumento = 0;
        double montoAumentado = 0;
        String nombreTipoEmpleado = "";
        
        switch (tipoEmpleado){
            case 1:
                nombreTipoEmpleado = "Junior";
                porcentajeAumento = 5;
                montoAumentado = salarioEmpleado * 0.05;
                salarioEmpleadoFinal = salarioEmpleado + montoAumentado;
                break;
                
            case 2:
                nombreTipoEmpleado = "Semi-Senior";
                porcentajeAumento = 10;
                montoAumentado = salarioEmpleado * 0.10;
                salarioEmpleadoFinal = salarioEmpleado + montoAumentado;
                break; 
                
            case 3:
                nombreTipoEmpleado = "Senior";
                porcentajeAumento = 15;
                montoAumentado = salarioEmpleado * 0.15;
                salarioEmpleadoFinal = salarioEmpleado + montoAumentado;
                break; 
        }
        
        
//-----------------------------------------------------------------------------------------------------------


        JOptionPane.showMessageDialog(null, 
                "Empleado: " + nombreEmpleado + "\n"
                + "Tipo de Empleado: " + nombreTipoEmpleado + "\n"
                + "Categoria Salarial: " + categoriaSalarial + "\n"
                + "Salario Origial: " + salarioEmpleado + "\n"
                + "porcentaje de aumento: " + porcentajeAumento + "%" + "\n"
                + "Monto aumentado: " + "$" + montoAumentado + "\n"
                + "Salario Final: " + salarioEmpleadoFinal);
       
        
    }
}
