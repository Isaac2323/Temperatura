package com.mycompany.temperatura;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class ConversorTemperatura {
    
    public static double realizarConversion(double valor, String tipo) {
        
        double resultado = 0.0;

       
        switch (tipo) {
            case "C_F": 
                resultado = (valor * 9 / 5) + 32;
                break;
            case "F_C": 
                resultado = (valor - 32) * 5 / 9;
                break;
            case "C_K": 
                resultado = valor + 273.15;
                break;
            case "K_C": 
                resultado = valor - 273.15;
                break;
            default:
                resultado = 0.0;
        }
        
        
        return resultado;
    }
}
