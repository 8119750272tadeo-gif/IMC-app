
/**
 *
 * @author 81197
 */

package com.imc.service;

public class IMCService {

    public double calcularIMC(double peso, double estatura) {
        return peso / (estatura * estatura);
    }

    public String clasificarIMC(double imc) {
        if (imc < 18.5) {
            return "Bajo peso";
        } else if (imc < 25) {
            return "Normal";
        } else if (imc < 30) {
            return "Sobrepeso";
        } else {
            return "Obesidad";
        }
    }

    public boolean validarPeso(double peso) {
        return peso > 0;
    }
}
