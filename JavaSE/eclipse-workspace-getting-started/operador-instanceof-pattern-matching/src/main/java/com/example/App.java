static void imprimeInfo(Object obj) {
	if (obj instanceof Empleado) {
		Empleado emp = (Empleado) obj;	
		IO.println(emp);
	}
	else if (obj instanceof Estudiante) {
		Estudiante est = (Estudiante) obj;	
		IO.println(est);
	}
	else {
		IO.println("El objeto recibido es invalido");
	}
}

void main() {
    Empleado empleado1 = new Empleado("Ana", "Garcia", "Lopez", Genero.MUJER, Dpto.RRHH);
    Empleado empleado2 = new Empleado("Luis", "Martinez", "Perez", Genero.HOMBRE, Dpto.INFORMATICA);
    Empleado empleado3 = new Empleado("Dani", "Sanchez", "Ruiz", Genero.OTRO, Dpto.CONTABILIDAD);

    Estudiante estudiante1 = new Estudiante("Carlos", "Gomez", "Diaz", Genero.HOMBRE, Facultad.INGENIERIA);
    Estudiante estudiante2 = new Estudiante("Lucia", "Fernandez", "Moreno", Genero.MUJER, Facultad.MEDICINA);
    Estudiante estudiante3 = new Estudiante("Alex", "Torres", "Vega", Genero.OTRO, Facultad.FILOSOFIA);
    
    imprimeInfo(estudiante1);
    imprimeInfo(empleado1);

}
