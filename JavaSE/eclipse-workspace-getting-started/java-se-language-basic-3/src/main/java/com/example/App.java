void main(){
	/* 
	 * Tipos de datos y operadores
	 * https://docs.oracle.com/javase/tutorial/java/nutsandbolts/index.html
	 */
	
	byte a = 20;
	short b = 20;
	
	// Vamos a castear los valores (Forzar a convertir a un tipo de datos concreto)
	// short resultado = a + b; error Type Mismatch
	
	// Casteo
	short resultado = (short) (a + b);
	
	// Sentencias de asignacion compuesta
	
	int x = 4;
	//x = x + 6;
	IO.println(x);
	
	// Esto esta mal pero no es recomendable por la conversion de tipo implicita que evita el casteo, 
	// mejor usar asigancion compuesta
	
	x += 6;
	
	short xx = 40;
	long yy = 20L;
	
	// xx = xx + yy; Type mismatch, se necesitaria un casteo a short
	// xx = (short) (xx + yy);
	xx += yy;
	
	// Operador Autoincremento
	// Usaremos JSHELL: Permite evaluar expreiones complejas sin tener que crear metodos main ni clases
	
	// cuando el operador de autoincremento (++) o autodecremento (--) esta solo en una expresion da 
	// exactamente igual que vaya delate o detras, no asi cuando esta en una expresion conjunta con otros operadores
	
	int z = 1;
	
	++z;
	z++;
	
}