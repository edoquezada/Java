import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.Estudiante;
import com.example.Facultad;
import com.example.Genero;

void main() {

	/* Ejemplo del tipo Big Decimal, especialemnete creado para almacenar currency(Dinero)*/
	BigDecimal salario;
	salario = new BigDecimal("3500.45");

	// Imprime el salario como en java 25
	IO.println("Salario: " + salario);
	

	// 3 estudiantes: 2 hombres y 1 mujer
	Estudiante estudiante1 = new Estudiante(
			"Carlos",
			"Ruiz",
			"Diaz",
			Genero.HOMBRE,
			5,
			LocalDate.of(2023, 9, 1),
			LocalDate.of(2000, 2, 14),
			Facultad.INGENIERIA,
			new BigDecimal("1300.00")
	);

	Estudiante estudiante2 = new Estudiante(
			"Luis",
			"Torres",
			"Vega",
			Genero.HOMBRE,
			6,
			LocalDate.of(2023, 9, 1),
			LocalDate.of(1999, 8, 22),
			Facultad.INFORMATICA,
			new BigDecimal("900.00")
	);

	Estudiante estudiante3 = new Estudiante(
			"Sofia",
			"Ramirez",
			"Leon",
			Genero.MUJER,
			8,
			LocalDate.of(2023, 9, 1),
			LocalDate.of(2001, 12, 3),
			Facultad.CIENCIAS,
			new BigDecimal("1700.00")
	);

	IO.println(estudiante1);
	IO.println(estudiante2);
	IO.println(estudiante3);
}
