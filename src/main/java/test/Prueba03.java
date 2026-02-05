

package test;

import dao.ClienteDao;
import dao.ClienteDaoImpl;

import model.Cliente;


public class Prueba03 {

	public static void main(String[] args) {
		

		
ClienteDao dao= new ClienteDaoImpl();
		
		for (Cliente r:dao.findAll()) {
			System.out.println(r.getIdCliente());
			System.out.println(r.getNombres());
			System.out.println(r.getApellidos());
			System.out.println(r.getDni());
			System.out.println(r.getTelefono());
			System.out.println(r.getCorreo());
		}
		
	}

}
