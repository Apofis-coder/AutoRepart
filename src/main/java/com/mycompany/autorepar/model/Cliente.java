package com.mycompany.autorepar.model;

public class Cliente {
	private int idcliente;
	private String nombre;
	private String apellido;
	private String telefono;
	private String correo;
	private String direccion;
	
	public Cliente() {}
	public Cliente(int idcliente, String nombre, String apellido, String telefono,
			String correo, String direccion) {
		this.idcliente = idcliente;
		this.nombre = nombre;
		this.apellido = apellido;
		this.telefono = telefono;
		this.correo = correo;
		this.direccion = direccion;
	}
	
}
