package servicio;

import modelo.Salario;
import java.util.List;

public class AguinaldoServicio {

    public double calcularAguinaldo(List<Salario> salarios) {
        if (salarios == null || salarios.isEmpty()) return -1; 

        double suma = 0;
        for (Salario s : salarios) {
            suma += s.getSalarioBruto();
        }
        return suma /12 ; 
    }
}
