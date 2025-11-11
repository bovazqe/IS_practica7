package unavarra.is.practica7.ejercicios;

public class Ejercicio4 {
	
	private static final String[] DIAS_SEMANA = {"dia incorrecto","lunes","martes", "miercoles","jueves","viernes","sabado","domingo"};
    
    public static String mostrarDiaSemana(int numeroDia){
		if (numeroDia >= 1 && numeroDia <= 7) {
            return DIAS_SEMANA[numeroDia];
        } else {
            return DIAS_SEMANA[0]; // "dia incorrecto"
        }
    }

    public static void main(String[] args) {
        System.out.println(mostrarDiaSemana(3));
    }
    
}
