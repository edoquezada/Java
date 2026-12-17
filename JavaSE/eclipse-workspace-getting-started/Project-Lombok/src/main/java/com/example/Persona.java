	/* 
	 * Los tipos de datos pueden ser primitivos u objetos
	 * ¿Qué diferencia hay?
	 * Priimitivos se escriben en minuculas y los objetos con la primera letra en mayusculas.
	 * los primitivos no tienen propiedades ni métodos, los objetos si.
	 * los objetos no existen, son un envoltorio de los primitivos por lo cual, siempre que sea posible
	 * debe de usarse datos primitivos.
	 * Excepto el tipo String, todos los primitivos tienen su contraparte objeto. 
	 * 
	 */
package com.example;

import java.time.LocalDate;
import java.util.Objects;

public class Persona {
	private String nombre;
	private String primerApellido;
	private String segundoApellido;
	private Genero genero;
	private LocalDate fechaNacimiento;
	private double estatura;
	
	public Persona() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	//Constructor
	public Persona(
			String nombre, 
			String primerApellido, 
			String segundoApellido, 
			Genero genero,
			LocalDate fechaNacimiento, 
			double estatura
			) 
	{
		super();
		this.nombre = nombre;
		this.primerApellido = primerApellido;
		this.segundoApellido = segundoApellido;
		this.genero = genero;
		this.fechaNacimiento = fechaNacimiento;
		this.estatura = estatura;
	}
	
	
	//GETTER SETTER
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPrimerApellido() {
		return primerApellido;
	}

	public void setPrimerApellido(String primerApellido) {
		this.primerApellido = primerApellido;
	}

	public String getSegundoApellido() {
		return segundoApellido;
	}

	public void setSegundoApellido(String segundoApellido) {
		this.segundoApellido = segundoApellido;
	}

	public Genero getGenero() {
		return genero;
	}

	public void setGenero(Genero genero) {
		this.genero = genero;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public double getEstatura() {
		return estatura;
	}

	public void setEstatura(double estatura) {
		this.estatura = estatura;
	}
	
	//toString
	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", primerApellido=" + primerApellido + ", segundoApellido="
				+ segundoApellido + ", genero=" + genero + ", fechaNacimiento=" + fechaNacimiento + ", estatura="
				+ estatura + "]";
	}
	
	
	//hashCode & equals
	@Override
	public int hashCode() {
		return Objects.hash(Double.valueOf(estatura), fechaNacimiento, genero, nombre, primerApellido, segundoApellido);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return Double.doubleToLongBits(estatura) == Double.doubleToLongBits(other.estatura)
				&& Objects.equals(fechaNacimiento, other.fechaNacimiento) && genero == other.genero
				&& Objects.equals(nombre, other.nombre) && Objects.equals(primerApellido, other.primerApellido)
				&& Objects.equals(segundoApellido, other.segundoApellido);
	}
	
	
	
	

}
