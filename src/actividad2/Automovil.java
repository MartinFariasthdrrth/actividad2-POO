package actividad2;

public class Automovil {

	String marca;
	String modelo;
	String nombreDueno;
	
	
	boolean estaEncendido;
	boolean estaAbierto;
	boolean estaVacio = true;
	
	int kilometraje = 0;
	int  nivelCombustible = 0;
	
//	public void ingresarDatos() {
//		marca = "BMW";
//		modelo = "23";
//		nombreDueno = "Agus"; 
//	}
	
	
	public void llenarTanque() {
		estaVacio = false;
		nivelCombustible = 100;
		
	}
	
	public void encender() {
		if(estaVacio || nivelCombustible == 0) {
			
			System.err.println("ERROR: no hay nafta!!!!!!");
			
		} else {
			System.out.println("AUTO encendido.");
			estaEncendido = true;
		}
		
	}
	public void avanzar() {
		if (estaEncendido && !estaVacio) {
			
			kilometraje += 10;
			nivelCombustible -= 20;
			System.out.println("Avanzaste "+ kilometraje+ " km");
			
			
		} else {
			System.err.println("NO puede avanzar. ");
		}
		
	}
	
	public String mostrarDatos() {
		return "Automovil [marca=" + marca + ", modelo=" + modelo + ", nombreDueno=" + nombreDueno + ", estaEncendido="
				+ estaEncendido + ", estaAbierto=" + estaAbierto + ", estaVacio=" + estaVacio + ", kilometraje="
				+ kilometraje + ", nivelCombustible=" + nivelCombustible + "]";
	}

	public void abrirPuerta() {
		if(estaEncendido == false) {
			estaAbierto = true; 
			System.out.println("Abriendo puertas....");
		} else {
			System.err.println("no se puede abrir. El auto tdv esta encendido!!");
			
		}
		
		
	}
	public void mostrarEstadoname() {
		
	System.out.println(mostrarDatos());
	}
}
