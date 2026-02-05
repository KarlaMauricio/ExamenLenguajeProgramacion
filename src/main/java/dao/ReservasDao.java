package dao;

import java.util.List;

import model.Reservas;

public interface ReservasDao {

	public void create(Reservas reservas);
	public void update(Reservas reservas);
	public void delete(Integer id);
	public Reservas find(Integer id);
	public List<Reservas> findAll();
	
	
	
}
