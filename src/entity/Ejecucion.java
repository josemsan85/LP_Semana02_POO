package entity;

public class Ejecucion {

	//Metodo donde inicia la ejecucion
	public static void main(String[] args) {
		
		//vamos a crear 1 objeto Cliente
		Cliente objCliente1 = new Cliente ("1", "Jose Sanchez", "71279180");
		
		Cliente objCliente2 = new Cliente ("2", "Luis Quispe", "12345678");
		
		Cliente objCliente3 = new Cliente ("3", "Elver Flores", "12345679");
		
		Cliente objCliente4 = new Cliente ();
		objCliente4.setId("4");
		objCliente4.setNombre("Elba Flores");
		objCliente4.setDni("98756412");
		
		
		System.out.println("Cliente 1");
		System.out.println("ID " + objCliente1.getId());
		System.out.println("Nombre " + objCliente1.getNombre());
		System.out.println("DNI " + objCliente1.getDni());
		
	}
}
