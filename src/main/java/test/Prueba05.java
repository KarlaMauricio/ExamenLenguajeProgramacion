

package test;

import dao.ReservasDao;
import dao.ReservasDaoImpl;

import model.Reservas;


public class Prueba05 {

	public static void main(String[] args) {
		

		
		ReservasDao dao= new ReservasDaoImpl();
		
		for (Reservas r:dao.findAll()) {
			System.out.println(r.getIdReservas());
			System.out.println(r.getFechaReserva());
			System.out.println(r.getContactoReserva());
			System.out.println(r.getNumeroMesa());
			System.out.println(r.getCantidadPersonas());
		
		}
		
	}

}
