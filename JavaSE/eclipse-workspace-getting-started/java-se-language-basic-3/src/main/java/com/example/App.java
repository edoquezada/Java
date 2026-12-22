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
	
	/*
	 * StringBuffer s = new StringBuffer("Victor");
	 * 
	 * s.append(" Rafael"); s.append(" Machado");
	 * 
	 * IO.println(s.toString());
	 */
	
	/*
	 * Para entender el ejemplo del uso de StringBuilder para concatenar vamos
	 * a utilizar una sentencia que explicaremos en profundidad en breve, que es la
	 * sentencia de control de flujo, for, que se utiliza para ejecutar un conjunto de
	 * sentencias que se conoce, a priori, la cantidad de veces que se va a ejecutar
	 * el grupo de sentencias
	 * /
	 * 
	 */
	
	/*
	 *  A modo de ejemplo, para entender la sentencia for, vamos a pedir por consola
	 *  que se suministre una palabra y dicha palabra la vamos a ir concatenando
	 *  en una variable de tipo String hasta que se llegue al valor de 5| o la palabra
	 *  recibida sea EKIT
	*/
	
	//String palabra = IO.readln("Suministre una palabra: ");
	
	//IO.println("La palabra suministrada es: " + palabra); 
	
	String palabra = "";
	String s = "";
	
	for (int i = 0; i < 5; i++) {
		if (palabra.equals("EXIT"))
			break;			
		s += palabra + " ";	
		palabra = IO.readln("Suministre una palabra: ");
	}
	
	IO.println(s);
	
}