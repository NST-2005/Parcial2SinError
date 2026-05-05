package logica;

public class Parcial {
	
	//Cree un método en la clase "Parcial" que reciba dos números enteros b y e por parámetro y retorne un numero entero con el resultado de la potencia, es decir b^e.

	//Incluya todas las excepciones que considere necesarias para que el método nunca produzca un error.

	//Por ejemplo, debido a que el resultado es entero, no es posible que b^e >  2147483647
	private int b;
	private int e;
	private int operacion = b^e;
	
	
	
	public Parcial(int b, int e, int operacion) {
		super();
		this.b = b;
		this.e = e;
		this.operacion = operacion;
	}


	public int getB() {
		return b;
	}


	public void setB(int b) {
		this.b = b;
	}


	public int getE() {
		return e;
	}


	public void setE(int e) {
		this.e = e;
	}


	public int getOperacion() {
		return operacion;
	}


	public void setOperacion(int operacion) {
		this.operacion = operacion;
	}

	
	public int enterosAPotencia(int b, int e) throws Exception 
	
	{
		if (b==0) {
			throw new Exception("El entero b no puede ser 0");
		}
		
		if (b==1 || e==0) {
			operacion=1;
		}
		
		if (e==1) {
			operacion=getB();
		}
		
		if (operacion == 2147483647) {
			throw new Exception("Como el resultado es entero no es posible que 2147483647 sea mayor que la potencia ");
		}
		return enterosAPotencia(b, e);
		
		}
		

		
	}
