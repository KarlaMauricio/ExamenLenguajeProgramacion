package model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name="pago")
@NamedQuery(name="Pago.findAll", query="SELECT r FROM Pago r")

public class Pago {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="idPago")
	private int idPago;
	
	@Column(name="monto")
	private int monto;
	
	@Column(name="metodo")
	private String metodo;
	

	@Column(name="fecha_pago")
	private Date fecha_pago;
	
		
	public Pago(){
		
	}


	public int getIdPago() {
		return idPago;
	}


	public void setIdPago(int idPago) {
		this.idPago = idPago;
	}


	public int getMonto() {
		return monto;
	}


	public void setMonto(int monto) {
		this.monto = monto;
	}


	public String getMetodo() {
		return metodo;
	}


	public void setMetodo(String metodo) {
		this.metodo = metodo;
	}


	
	public Date getFecha_pago() {
		return fecha_pago;
	}


	public void setFecha_pago(Date fecha_pago) {
		this.fecha_pago = fecha_pago;
	}


	
	
	
	
}
