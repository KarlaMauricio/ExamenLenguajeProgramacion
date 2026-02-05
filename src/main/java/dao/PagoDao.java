package dao;

import java.util.List;

import model.Pago;

public interface PagoDao {

	public void create(Pago pago);
	public void update(Pago pago);
	public void delete(Integer id);
	public Pago find(Integer id);
	public List<Pago> findAll();
	
	
}
