
package dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import model.Habitacion;


public class HabitacionDaoImpl implements HabitacionDao{

	EntityManagerFactory factory;
	EntityManager em;
	
	public HabitacionDaoImpl() {
		super();
		factory=Persistence.createEntityManagerFactory("semana01-2");
		em=factory.createEntityManager();
	}
	
	@Override
	public void create(Habitacion habitacion) {
		
		try {
		
		em.getTransaction().begin();
		em.persist(habitacion);
		em.getTransaction().commit();
		
		}
		
		catch (Exception e) {
			
		em.getTransaction().rollback();
			
		}
		
		
	}

	@Override
	public void update(Habitacion habitacion) {
	
		try {
			
			em.getTransaction().begin();
			em.merge(habitacion);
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
	public Habitacion find(Integer id) {
		
		return em.find(Habitacion.class,id);
	}

	@Override
	public List<Habitacion> findAll() {
		
		Query query=em.createNamedQuery("Habitacion.findAll");
		List<Habitacion> lista;
		try {
			lista=query.getResultList();
		}
		
		catch (Exception e) {
			lista=null;
		}
		return lista;
	}
	
	
	
}
