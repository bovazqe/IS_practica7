package unavarra.is.practica7.ejercicios;

public class Ejercicio3 {
	
	public enum ResultadoValidacion {

		CORRECTO("correcto"),
        HORA_INCORRECTA("hora incorrecta"),
        MINUTOS_INCORRECTOS("minutos incorrectos"),
        SEGUNDOS_INCORRECTOS("segundos incorrectos");
        
        private final String mensaje;
        
        ResultadoValidacion(String mensaje) {
            this.mensaje = mensaje;
        }
        
        public String getMensaje() {
            return mensaje;
        }
	
	}

    public static ResultadoValidacion validarHora(int h, int m, int s){
        if (hora <= 0 || hora >= 24) {
            return ResultadoValidacion.HORA_INCORRECTA;
        }
        
        if (minutos <= 0 || minutos >= 60) {
            return ResultadoValidacion.MINUTOS_INCORRECTOS;
        }
        
        if (segundos <= 0 || segundos >= 60) {
            return ResultadoValidacion.SEGUNDOS_INCORRECTOS;
        }
        
        return ResultadoValidacion.CORRECTO;
        
    }

    public static void main(String[] args) {
        System.out.println(validarHora(9,34,23));
        System.out.println(validarHora(25,34,23));
    }
    
}
