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

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder

public class Persona {
	private String nombre;
	private String primerApellido;
	private String segundoApellido;
	private Genero genero;
	private LocalDate fechaNacimiento;
	private double estatura;

}
