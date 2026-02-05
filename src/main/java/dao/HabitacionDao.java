package dao;

import java.util.List;

import model.Habitacion;

public interface HabitacionDao {


	public void create(Habitacion habitacion);
	public void update(Habitacion habitacion);
	public void delete(Integer id);
	public Habitacion find(Integer id);
	public List<Habitacion> findAll();
	
	
}
