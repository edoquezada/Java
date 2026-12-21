import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.Estudiante;
import com.example.Facultad;
import com.example.Genero;

void main() {

	//Utilizando el PAtron Creacional (Factoria) Builder
	
	Estudiante estudiante1 = Estudiante.builder()
			.nombre("Mario")
			.beca(new BigDecimal("3500.45"))
			.build();
	
	IO.println(estudiante1);
}
