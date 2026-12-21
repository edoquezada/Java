void main(){

	/*
	 * El tipo String
	 * 
	 * INMUTABLE quiere decir que una vez construido no se puede modificar
	 * 
	 * En la mayoria de las ocadiones utilizar un tipo String, pero si vamos a concatenar
	 * cadenas de caracteres, utilizar un tipo String daria como resultado la generacion 
	 * de gran cantidad de variables temporales que podria cinsumir mucha memoria, en cuyo caso
	 * en lugar de utilizar un String se debe utilizar un StriingBuilder que si es mutable y no genera 
	 * variables temporales que agotarian la memoria del equipo
	 * 
	 */
	
	StringBuffer s = new StringBuffer("Victor");
	
	s.append(" Rafael");
	s.append(" Machado");
	
	IO.println(s.toString());
	
}