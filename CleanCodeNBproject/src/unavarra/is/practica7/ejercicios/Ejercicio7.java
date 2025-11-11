package unavarra.is.practica7.ejercicios;

import java.time.LocalDate;


public class Paciente {
    private String nombre;
    private int añoNacimiento;
    private float peso;
    private float altura;

    
    public Paciente(String nombre, int añoNacimiento, float peso, float altura) {
        this.nombre = nombre;
        this.añoNacimiento = añoNacimiento;
        this.peso = peso;
        this.altura = altura;
    }
    
    private int calcularEdad() {
        return LocalDate.now().getYear() - añoNacimiento;
    }
    
    private float calcularIMC() {
        return (float) (peso / Math.pow(altura, 2));
    }
    
    public boolean tieneRiesgoCardiovascular() {
        float imc = calcularIMC();
        int edad = calcularEdad();
        return imc >= 25.00f && edad > 65;
    }
    
    public String getNombre() {
        return nombre;
    }
    
}

public class Ejercicio7 {
    
    public static void evaluarRiesgoCardiovascular(Paciente[] pacientes){
        for (Paciente paciente : pacientes) {
            if (paciente.tieneRiesgoCardiovascular()) {
                System.out.println(paciente.getNombre() + " tiene riesgo cardiovascular");
            }
        }
    }

    public static void main(String[] args) {  
        Paciente[] pacientes = {
            new Paciente("paciente1", 80.2f, 1.84f, 2001),
            new Paciente("paciente2", 90.2f, 1.75f, 1940),
            new Paciente("paciente3", 89.2f, 1.75f, 2001)
        };
        
        evaluarRiesgoCardiovascular(pacientes);
    }
    
}
