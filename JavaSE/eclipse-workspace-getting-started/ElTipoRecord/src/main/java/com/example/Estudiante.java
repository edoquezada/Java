/*
 * El tipo record no lo busques en la documentacion de java 8 porque es posterior.
 * 
 * Automatizza todo lo que normalemnete hacemos con una clase bien diseñada,
 * que 
 * 1. Automaticamente las propiedades le sponen modificador de  acceso privado,
 * 2. genera los metodos de acceso con el mismo nombreque las propiedades del Record
 * solo los equivalentes a los getter
 * 3. gfenera constructores sin parametro yel que incluyemtodos los campos del record
 * 4. genera todos los metodos toString(), equals() and hashCode()
 * 
 * Entonces ¿Ya no se necesitan las clases?
 * Si, se siguen necesitando e aquellas situaciones donde sea necesario 
 * modificar el objeto creado, porque el Record es INMUTABLE (Una vez creado no se puede inmutar)
 * 
 * El Record tampoco se piede heredar ni el hereda de nadie.
 * 
 * El Recors si puede implementar interfaces (Aun no estudiado)
 * 
 * El record es especeiamemte util para los DTO (data transfer objects)
 * aun no estudiado
 * 
 * ¿Para qué el Record neceita de Lombok?
 * 
 * En principio para nada pero si utilizas el Patron Builder del lombok 
 * te facilita la creación o instaciacion
 * 
 */
package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Builder;

@Builder
public record Estudiante(
		String nombre, 
		String apellido1, 
		String apellido2,
		Genero genero,
		int totalAsignaturas,
		LocalDate fechaAlta,
		LocalDate fechaNacimiento,
		Facultad facultad,
		BigDecimal beca
		) 
{


}








