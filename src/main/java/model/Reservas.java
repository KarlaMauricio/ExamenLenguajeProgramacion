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
@Table(name="reservas")
@NamedQuery(name="Reservas.findAll", query="SELECT r FROM Reservas r")

public class Reservas {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="idReservas")
	private int idReservas;
	
	@Column(name="fechaReserva")
	private Date fechaReserva;
	
	@Column(name="contactoReserva")
	private String contactoReserva;
	
	@Column(name="numeroMesa")
	private int numeroMesa;
	
	@Column(name="cantidadPersonas")
	private int cantidadPersonas;
	
		
	public Reservas(){
		
	}


	public int getIdReservas() {
		return idReservas;
	}


	public void setIdReservas(int idReservas) {
		this.idReservas = idReservas;
	}


	public Date getFechaReserva() {
		return fechaReserva;
	}


	public void setFechaReserva(Date fechaReserva) {
		this.fechaReserva = fechaReserva;
	}


	public String getContactoReserva() {
		return contactoReserva;
	}


	public void setContactoReserva(String contactoReserva) {
		this.contactoReserva = contactoReserva;
	}


	public int getNumeroMesa() {
		return numeroMesa;
	}


	public void setNumeroMesa(int numeroMesa) {
		this.numeroMesa = numeroMesa;
	}


	public int getCantidadPersonas() {
		return cantidadPersonas;
	}


	public void setCantidadPersonas(int cantidadPersonas) {
		this.cantidadPersonas = cantidadPersonas;
	}

	
	
	
	
}
