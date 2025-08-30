package com.example.androidalgebra;

public class Mcd {

	private double num1,num2;
	private double vector[];
	private double residuo,mcd;
	private int cont2,cont;
	
	public Mcd(double num1, double num2) {
		
	 /*@Author
	  * constructor de la clse
	  * */
		super();
		this.num1 = num1;
		this.num2 = num2;
		vector = new double [100];
		this.cont=0;
		cont2=0;
		
	}
	
	public double calcularMcd(){
		                              /**Si el primer número que se entrega es menor que el segundo, se*
		                                *intercambian de tal forma de que el número 1 sea siempre el ma*
		                                *mayor*/
		if (num1<num2 && num1!=0){    
			
		    double saveNumb = this.num1;
			this.num1=this.num2;
			this.num2=saveNumb;
			
		}
		residuo =num1%num2;
		
		while(residuo !=0){                           //*Mientras el residuo sea diferente de cero que es la mismo 
			                                    //*Que el algoritmo matematico va a realizar el ciclo.		                        		              
			residuo =num1%num2;
			                                         //*Calcula el residuo y luego lo asigna a una posición del vector	
			vector[cont]=residuo;                     //*Mi nuevo num1 sera num2 y mi nuevo num2 sera el residuo
			num1 = num2;                              //*De esta manera trabajara de igual manera que si se estuviese haciendo
			num2=residuo;                             //*En la vida real.
			
			cont++;                                   //*El contador que da la posicion al residuo.
			cont2++;                                  //*Contador que me permite saber si la división es exacta.
		}//fin while
	
		if (cont2==0){
			mcd =num2;
		}
		for (int i = 0;i<vector.length;i++){         //*Ciclo for que escoge el residuo que esta antes del cero 
				
			  if (vector[i] != 0){
				mcd = vector[i];
				}
			
		}//fin for
		
		/*if (mcd==1)                                         //*Validación de MCD si es uno son relativos sino
		System.out.println("Primos relativos : " + mcd);    //*Se imprime el MCD
		else 
			System.out.println(mcd);*/
		
		return mcd;
	}//fin metodo calcular mcd
	
}
