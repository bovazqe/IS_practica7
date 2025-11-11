package unavarra.is.practica7.ejercicios;

public class Ejercicio5 {
    
    public static String obtenerNumeroDiasMes(int mes){
        if (mes < 1 || mes > 12){
            return "es un mes incorrecto";
        }
        
        if (mes == 1 || mes == 3 || mes == 5 || mes == 7 || mes == 8 || mes == 10 || mes == 12){
            return "es un mes de 31 días";
        }
        
        if (mes == 4 || mes == 6 || mes == 9 || mes == 11){
            return "es un mes de 30 días";
        }
        
        return "es un mes de 29 o 30 días";
    }

    public static void main(String[] args) {
        System.out.println(obtenerNumeroDiasMes(11));
    }
    
}
