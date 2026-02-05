package dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import model.Reservas;


public class ReservasDaoImpl implements ReservasDao{

	EntityManagerFactory factory;
	EntityManager em;
	
	public ReservasDaoImpl() {
		super();
		factory=Persistence.createEntityManagerFactory("semana01-2");
		em=factory.createEntityManager();
	}
	
	@Override
	public void create(Reservas reservas) {
		
		try {
		
		em.getTransaction().begin();
		em.persist(reservas);
		em.getTransaction().commit();
		
		}
		
		catch (Exception e) {
			
		em.getTransaction().rollback();
			
		}
		
		
	}

	@Override
	public void update(Reservas reservas) {
	
		try {
			
			em.getTransaction().begin();
			em.merge(reservas);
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
	public Reservas find(Integer id) {
		
		return em.find(Reservas.class,id);
	}

	@Override
	public List<Reservas> findAll() {
		
		Query query=em.createNamedQuery("Reservas.findAll");
		List<Reservas> lista;
		try {
			lista=query.getResultList();
		}
		
		catch (Exception e) {
			lista=null;
		}
		return lista;
	}
	
	
	
}
