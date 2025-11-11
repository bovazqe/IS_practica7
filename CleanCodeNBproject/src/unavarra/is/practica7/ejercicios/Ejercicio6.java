package unavarra.is.practica7.ejercicios;


public class Dni {
	private static final String LETRAS_DNI = "TRWAGMYFPDXBNJZSQVHLCKE";
			
	public static char calcularLetraDNI(int dni){
		int resto = dni % 23;
		return LETRAS_DNI.charAt(resto);
	}
}


public class Ejercicio6 {
    
	public static char calcularLetraDNI(int dni) {
        return Dni.calcularLetraDNI(dni);
    }

    public static void main(String[] args) {
        System.out.println(calcularLetraDNI(72700123)); 
    }
    
}
