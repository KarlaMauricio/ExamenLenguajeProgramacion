
package dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import model.Pago;


public class PagoDaoImpl implements PagoDao{

	EntityManagerFactory factory;
	EntityManager em;
	
	public PagoDaoImpl() {
		super();
		factory=Persistence.createEntityManagerFactory("semana01-2");
		em=factory.createEntityManager();
	}
	
	@Override
	public void create(Pago pago) {
		
		try {
		
		em.getTransaction().begin();
		em.persist(pago);
		em.getTransaction().commit();
		
		}
		
		catch (Exception e) {
			
		em.getTransaction().rollback();
			
		}
		
		
	}

	@Override
	public void update(Pago pago) {
	
		try {
			
			em.getTransaction().begin();
			em.merge(pago);
			em.getTransaction().commit();
			
			}
			
			catch (Exception e) {
				
			em.getTransaction().rollback();
				
			}
		
		
	}

	@Override
	public void delete(Integer id) {
		
		try {
			
			em.getTransaction().begin();
			em.remove(id);
			em.getTransaction().commit();
			
			}
			
			catch (Exception e) {
				
			em.getTransaction().rollback();
				
			}
		
		
	}

	@Override
	public Pago find(Integer id) {
		
		return em.find(Pago.class,id);
	}

	@Override
	public List<Pago> findAll() {
		
		Query query=em.createNamedQuery("Pago.findAll");
		List<Pago> lista;
		try {
			lista=query.getResultList();
		}
		
		catch (Exception e) {
			lista=null;
		}
		return lista;
	}
	
	
	
}
