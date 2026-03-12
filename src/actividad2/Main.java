package actividad2;


public class Main {

	public static void main(String[] args) {
	Automovil auto1 = new Automovil() ;
	
    auto1.marca = "BMW";
    auto1.modelo = "23"; 
    auto1.nombreDueno = "Agus";
    
    auto1.llenarTanque();
    auto1.encender();
    auto1.avanzar();
//    auto1.abrirPuerta();
    auto1.mostrarEstadoname(); 
    
    Automovil auto2 = new Automovil();
    
    auto2.marca = "BMW";
    auto2.modelo = "22"; 
    auto2.nombreDueno = "Rodri";
    
    System.out.println(auto1.marca);
    System.out.println(auto2.marca);
	}

}
