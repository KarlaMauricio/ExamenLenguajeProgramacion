

package dao;

import java.util.List;

import model.Cliente;

public interface ClienteDao {
	
	public void create(Cliente cliente);
	public void update(Cliente cliente);
	public void delete(Integer id);
	public Cliente find(Integer id);
	public List<Cliente> findAll();
	
	
}
