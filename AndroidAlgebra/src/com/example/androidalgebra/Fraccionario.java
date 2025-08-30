package com.example.androidalgebra;


public class Fraccionario {

	private double numerador;
	private  double denominador;
	
	
	public Fraccionario(double numerador, double denominador) {
		super();
		this.numerador = numerador;
		
		if (denominador !=0){
		this.denominador = denominador;
		}else{			
			setDenominador(1);
		}
	}
	
	public static Fraccionario dividirFraccionarios(Fraccionario frac1,Fraccionario frac2){
		Mcd mcd;
		double newNum2,newDen2;
		double newNum = frac1.getNumerador()*frac2.getDenominador();
		
		double newDen = frac1.getDenominador()*frac2.getNumerador();
		
		Fraccionario fracDividido = new Fraccionario(newNum,newDen);
		mcd = new Mcd (fracDividido.getNumerador(),fracDividido.getDenominador());
		double numMcd = mcd.calcularMcd();
		newNum2 = fracDividido.getNumerador()/numMcd;
		newDen2 = fracDividido.getDenominador()/numMcd;
		fracDividido = new Fraccionario (newNum2,newDen2);
			return fracDividido;
	}
	
	
	public static Fraccionario mulFraccionario (Fraccionario frac1,Fraccionario frac2){
		Mcd mcd; 
		double newNum = frac1.getNumerador()*frac2.getNumerador();
		
		double newDen = frac1.getDenominador()*frac2.getDenominador();
		
		Fraccionario fracMul = new Fraccionario (newNum,newDen);
	    mcd = new Mcd(fracMul.getNumerador(),fracMul.getDenominador());
		double numMcd = mcd.calcularMcd();
	    double newNum2 = fracMul.getNumerador()/numMcd;
	    double newDen2 = fracMul.getDenominador()/numMcd;
			
        fracMul = new Fraccionario(newNum2,newDen2);
		 
		return fracMul;
		
	}
	
	
	public static Fraccionario sumaFraccionario (Fraccionario frac1,Fraccionario frac2){
		Mcd mcd;
        double newNum = (frac1.getNumerador()*frac2.getDenominador()) + (frac2.getNumerador()*frac1.getDenominador());
		
		double newDen = frac1.getDenominador()*frac2.getDenominador();
		
		Fraccionario fracSumado = new Fraccionario (newNum,newDen);
		mcd = new Mcd(fracSumado.getNumerador(),fracSumado.getDenominador());
		double numMcd = mcd.calcularMcd();
	    double newNum2 = fracSumado.getNumerador()/numMcd;
	    double newDen2 = fracSumado.getDenominador()/numMcd;
			
        fracSumado = new Fraccionario(newNum2,newDen2);
		
		return fracSumado; 
	}
	
public static Fraccionario resFraccionario (Fraccionario frac1,Fraccionario frac2){
		
        double newNum = (frac1.getNumerador()*frac2.getDenominador()) - (frac2.getNumerador()*frac1.getDenominador());
		
		double newDen = frac1.getDenominador()*frac2.getDenominador();
		
		Fraccionario fracRes = new Fraccionario (newNum,newDen);
		
		return fracRes; 
	}
	
	
	
	
	
	
	
	
	public double getNumerador() {
		return numerador;
	}
	public void setNumerador(double numerador) {
		this.numerador = numerador;
	}
	public double getDenominador() {
		return denominador;
	}
	public void setDenominador(double denominador) {
		this.denominador = denominador;
	}
	
	
}
