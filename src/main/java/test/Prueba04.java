
package test;

import dao.HabitacionDao;
import dao.HabitacionDaoImpl;

import model.Habitacion;


public class Prueba04 {

	public static void main(String[] args) {
		

		
		HabitacionDao dao= new HabitacionDaoImpl();
		
		for (Habitacion r:dao.findAll()) {
			System.out.println(r.getIdHabitacion());
			System.out.println(r.getFecha_inicio());
			System.out.println(r.getFecha_fin());
			System.out.println(r.getTipo());
		
		}
		
	}

}
