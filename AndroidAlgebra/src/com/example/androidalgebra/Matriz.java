package com.example.androidalgebra;
import java.util.ArrayList;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.TableRow.LayoutParams;
                               /********************************************/
           //!"!"·!"·$·"$$·"!·$$·"$""$·%$&%/&(/)()==)=?¿¿//
public class Matriz extends Activity {

	private int filas;
	private int columnas;
	private ArrayList <Fraccionario> array;
	private int numCasillas;
	private Fraccionario frac;
	private Fraccionario frac2 = new Fraccionario(0,1);
	private ArrayList <Fraccionario> valoresPorFila;
	private ArrayList <ArrayList> arrayFilas = new ArrayList<ArrayList>();
	private ArrayList <ArrayList> arrayFilasMod = new ArrayList<ArrayList>();
	private ArrayList <Fraccionario> arrayDevolverValoresFila;
	private ArrayList <Fraccionario> arrayOperacion = new ArrayList<Fraccionario>();
	char vector[] = new char[1000];
	char vectorNume[] = new char[1000];
	char vectorDeno[] = new char[1000];
	int indexDen,contGen ;
	TextView t;
	Fraccionario elemento;
	Button bLim;
	boolean valorGeneral;
	LinearLayout l;
	LayoutParams params,params2;

	
	public void onCreate (Bundle savedInstanceState){
		super.onCreate(savedInstanceState);
		setContentView(R.layout.vista_matriz);
		params = new TableRow.LayoutParams(
				LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT);
        params2 = new TableRow.LayoutParams(
                LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
		l = (LinearLayout) findViewById(R.id.layout_vista);
		

		inicializarMatriz();
		llenarMatriz();
		if(valorGeneral==true){
            crearMatriz();
		calcularSolucion();
		String s = "\n" + "La matriz escalonada es:";
		impresionString(s);
		crearMatriz();
		calcularSolucion2();
		String s2 = "\n" + "La matriz Gauss-Jordan es:";
		impresionString(s2);
		crearMatriz();
		tipoSolucion();
		reiniciar();
		}else{
			String aux = "\nVerifique que el número no contenga caracteres invalidos";
			impresionString(aux);
		}
	}

	
	public void inicializarMatriz(){
		filas = MainActivity.dimX;
		columnas = MainActivity.dimY;
		numCasillas = filas*columnas;
		array = new ArrayList <Fraccionario> (numCasillas);
		for (int i = 0;i<numCasillas;i++){
			frac = new Fraccionario (0,1);
			array.add(frac);
		}
	}
	public void reiniciar(){
		array.clear();
		valoresPorFila.clear();
		arrayFilas.clear();
		arrayDevolverValoresFila.clear();
		arrayFilasMod.clear();
		arrayOperacion.clear();
		for(int i = 0; i<vector.length;i++){
			vector[i]=0;
		}
		for(int i = 0; i<vectorNume.length;i++){
			vector[i]=0;
		}
		for(int i = 0; i<vectorDeno.length;i++){
			vector[i]=0;
		}
		
	}

	public void llenarMatriz(){
		double num,den;
		valorGeneral = true;
		for (int i = 0;i<numCasillas;i++){
						
			EditText ed = (EditText) Vista.arrayVista.get(i);
            ed.clearFocus();
			String e = ed.getText().toString();

            if(validarTexto(e)){

                if(validarFraccion(e)){

                    if(obtenerNumerador(e) != null && obtenerDenominador(e) != null){
                        num = obtenerNumerador(e);
                        den = obtenerDenominador(e);
                        elemento = new Fraccionario(num,den);
                    }else{
                        den = 1;
                        num = 0;
                        elemento = new Fraccionario(num,den);
                        valorGeneral=false;
                    }

                }else{
                    if (validarLetras(e)){
                        den = 1;
                        num = Double.parseDouble(e);
                        elemento = new Fraccionario(num, den);
                    }else {
                        num = 0;
                        den = 1;
                        elemento = new Fraccionario(num, den);
                        valorGeneral = false;
                    }
                }

            }else{
                den = 1;
                num = 0;
                elemento = new Fraccionario(num,den);

            }

            array.set(i, elemento);
		}
		
	}


	public void imprimirMatriz(){
	    int index = 0;
	    TableLayout tbl = new TableLayout(this);
	    
		for (int i = 0; i<filas;i++){
			t.append("" + "\n\n");
			for (int j = 0; j<columnas;j++){
				Fraccionario frac = array.get(index);
				if(frac.getDenominador() != 1){
	
				String format = String.format("%.1f%s%.1f\t\t\t", frac.getNumerador(),"/",frac.getDenominador());
				t.append(format);
				index++;
				}else{
					
					String format = String.format("%.1f\t\t\t", frac.getNumerador());
					t.append(format);
					index++;
				}
			}
		}
			
		t.append("");
	}
	
	
	public void calcularSolucion(){
		int index = 0;boolean var;
		capturarFilas();
		
		for(int j = 0; j<getColumnas()-1;j++){
			Fraccionario aux = (Fraccionario)arrayFilasMod.get(j).get(j);
			if (  !(comparar(aux,frac2)) ){
		      
		    	   divFila((Fraccionario)arrayFilasMod.get(index+j).get(index+j),arrayFilasMod.get(index+j),index+j);
		    	   
		    	   String s = String.format("%s%d%s%.1f%s%.1f%s","Se divide la fila ",j+1," por: ", aux.getNumerador(),"/",aux.getDenominador() , ":");
		    	   impresionString(s);
		    	   crearMatriz();
		       
			}else {
				if (j+1 < arrayFilasMod.size()){
				var = comparar( (Fraccionario) arrayFilasMod.get(j).get(j), (Fraccionario) arrayFilasMod.get(j + 1).get(j));
				if (var == false){
					intercambiarFilas(arrayFilasMod.get(j),arrayFilasMod.get(j+1));
					divFila((Fraccionario)arrayFilasMod.get(index+j).get(index+j),arrayFilasMod.get(index+j),index+j);
					String s = String.format("%s%d%s%.1f%s%.1f%s","Se divide la fila ",j+1, " por: ", aux.getNumerador(),"/",aux.getDenominador() ,":");
			    	   //t.append("\n" + s);
					 impresionString(s);
					 crearMatriz();
				}				
				}
				
				
			}
			
		       for (int i = arrayFilasMod.indexOf(arrayFilasMod.get(j)); i < arrayFilasMod.size()-1; i++){

		    	Fraccionario escalar = (Fraccionario) arrayFilasMod.get(i+1).get(j);
		   		escalar.setNumerador(escalar.getNumerador()*-1);
		   		mulFila(escalar,arrayFilasMod.get(j),j);
		   		escalar.setNumerador(escalar.getNumerador()*-1);
		   		sumarFilas( arrayFilasMod.get(j) , arrayFilasMod.get(i+1),i+1);
		   		desactualizarFila(j);
		   		String s = String.format("%s%d%s%.1f%s%.1f%s%d%s","Se multiplica la fila ",j+1, " por: -",escalar.getNumerador(),"/"
		   				,escalar.getDenominador()," y se suma con la fila ", i+2 ,":" );
		   	 impresionString(s);
		   	 crearMatriz();
		    	   
		    				
				}
		
		}//fin for j
		
		}//fin calcularSolucion
	
	public void calcularSolucion2(){

		int cont = 0;
		capturarFilas();
		
		for(int j = getColumnas()-1; j>cont;j--){
			
		       for (int i = arrayFilasMod.indexOf(arrayFilasMod.get(j)); i > cont; i--){

		    	Fraccionario escalar = (Fraccionario) arrayFilasMod.get(i-1).get(j);
		   		escalar.setNumerador(escalar.getNumerador()*-1);
		   		mulFila(escalar,arrayFilasMod.get(j),j);
		   		escalar.setNumerador(escalar.getNumerador()*-1);
		   		sumarFilas( arrayFilasMod.get(j) , arrayFilasMod.get(i-1),i-1);
		   		desactualizarFila(j);
		    				
				}
		
		}//fin for j
		
		}//fin calcularSolucion2
	
	
	

	public void actualizar (int numF){
	int index = 0;
		for (int i = 0; i<filas;i++){
			
			for (int j = 0;j<columnas;j++){
				
				if (i==numF){
					array.set(index, arrayOperacion.get(j));
					
				}
				
				index++;
				
			}
		}
	}
	// En la lista array que contiene las filas(ArrayList) obtenga la fila deseada y para esa
	//establcer en el indice indicado el elemento correspondiente del arrayOperacion, es decir 
	//Aquel que contiene la operacion hecha a una fila o unas filas
	public void actualizarFila (int numF){
		
		for (int i = 0; i<filas;i++){
			
			for (int j = 0;j<columnas;j++){
				
				if (i==numF){
					arrayFilasMod.get(numF).set(j, arrayOperacion.get(j));
					
				}
				 
				
			}
		}
	}
		
public void desactualizarFila (int numF){
		
		for (int i = 0; i<filas;i++){
			
			for (int j = 0;j<columnas;j++){
				
				if (i==numF){
					arrayFilasMod.get(numF).set(j, arrayDevolverValoresFila.get(j));
					
				}
				
				
			}
		}
	}

	public void capturarFilas (){
		int index = 0;

		for (int i = 0;i<filas;i++){
			
			valoresPorFila = new ArrayList <Fraccionario> ();
			
			for (int j = 0;j<columnas;j++){
	
				valoresPorFila.add(this.array.get(index));
				index++;
			}
			arrayFilas.add(valoresPorFila);
			arrayFilasMod.add(valoresPorFila);
		}
		

	}

	public void imprimirFila (int fila){
		int numF = fila;
		for (int i = 0 ; i< getFilas();i++){
			System.out.println("");
			for (int j = 0; j < getColumnas();j++){
				if(i==numF){
				Fraccionario fracAux = (Fraccionario) arrayFilasMod.get(i).get(j);
				System.out.print(fracAux.getNumerador() + "/" + fracAux.getDenominador() + "\t");
				}	
			}
			
		}
		System.out.println("");
	}
	
	public void sumarFilas (ArrayList <Fraccionario> array1, ArrayList <Fraccionario> array2 , int f){
		arrayOperacion = new ArrayList<Fraccionario>();
		
		 
			for (int j = 0; j < getColumnas();j++){
				Fraccionario num1 = array1.get(j);
				Fraccionario num2 = array2.get(j);
				
				Fraccionario numSumado = Fraccionario.sumaFraccionario(num1, num2);
				
				arrayOperacion.add(numSumado);
				
			}
		
		
		actualizar(f);
		actualizarFila(f);
	}
	
	public void mulFila (Fraccionario escal,ArrayList <Fraccionario> array,int f){
		arrayOperacion = new ArrayList<Fraccionario>();
		arrayDevolverValoresFila = new ArrayList<Fraccionario>();
		for (int i = 0; i < filas;i++){
			// los ArrayList de tipo ArrayList tienen una longitud "filas-1", dado que se llenaron de esta manera en el metodo 
			//CapturarFilas 
			for (int j = 0; j<getColumnas();j++){
				
				Fraccionario num = array.get(j);
				Fraccionario multiplicado = Fraccionario.mulFraccionario(escal, num);

				arrayOperacion.add(multiplicado);
				arrayDevolverValoresFila.add(array.get(j));
			}
		}
		
		actualizarFila(f);
		
	}
	
	
	public void divFila (Fraccionario escal,ArrayList <Fraccionario> array,int f){
		arrayOperacion = new ArrayList<Fraccionario>();

		
			for (int j = 0; j<getColumnas();j++){
				
				Fraccionario num = array.get(j);
				Fraccionario dividido= Fraccionario.dividirFraccionarios(num, escal);
				arrayOperacion.add(dividido);
				
			}
		
		
		actualizar(f);
		actualizarFila(f);
	}
	
	public void intercambiarFilas(ArrayList <Fraccionario> a,ArrayList <Fraccionario> b){
		
		int pos = arrayFilasMod.indexOf(a);
		int pos2 = arrayFilasMod.indexOf(b);
		arrayFilasMod.set(pos, b);
		arrayFilasMod.set(pos2, a);
	
	}
	
	public boolean comparar(Fraccionario a, Fraccionario b){
		
			if (a.getNumerador()==b.getNumerador())
				return true;
			else
				return false;	
			
	}
	public boolean validarLetras(String stringNum){
		try{
			double num = Double.parseDouble(stringNum);
			return true;
		}catch(Exception e){
			return false;
		}
	}
	public boolean validarFraccion(String string){
		
		int longitud = string.length();
		int cont = 0;
		
		for (int i = 0; i<longitud;i++){
			vector[i] = string.charAt(i);
			
		}
		for (int i = 0; i < vector.length;i++){
            Character aux = vector[i];
			if(aux.equals('/')){
				cont++;
			}	
		}
		
		if(cont==1){
			return true;
		}else{
			return false;
		}
	}
	public Double obtenerNumerador(String string){
		Double num;
		int index = 0;
		boolean value;
		String stringNum;
		for (int  i = 0; i < vector.length; i++){
            Character aux = vector[i];
            if( !(aux.equals('/')))
                vectorNume[i] = vector[i];
			else
                break;
		}
		stringNum = String.copyValueOf(vectorNume);
		value = validarLetras(stringNum);
		if(value==true){
		num = Double.parseDouble(stringNum);
		return num;
		}else{
			return null;
		}
	}
	public Double obtenerDenominador(String string){
		Double num;
		String stringNum;
		boolean value;
		int indexNormal = 0;
		for (int i = 0; i< vector.length;i++){
			Character aux = vector[i];
			if(aux.equals('/')){
				indexDen = i;
			}	
		}
		
		for (int i  = indexDen + 1; i<vector.length;i++){
			vectorDeno[indexNormal]= vector[i];
			indexNormal++;
		}
		stringNum = String.copyValueOf(vectorDeno);
		value = validarLetras(stringNum);
		if(value==true){
		num = Double.parseDouble(stringNum);
		return num;
		}else{
			return null;
		}
	}
	
   public boolean validarTexto(String s){
		
		if (!(s.equals(""))){
			return true;
		}else{
			return false;
		}
	}
   
   public void tipoSolucion(){
	   boolean value;
	   contGen=0;
	   ArrayList <Fraccionario> filaAux = arrayFilasMod.get(arrayFilasMod.size()-1);
	   
	   for (int i = 0; i < filaAux.size();i++){
		   value = comparar(frac2,filaAux.get(i));
		   if(value==true){
			   contGen++;
		   }
	   }
	   
	   if(contGen==filaAux.size()){
			String s = ("\n\nSoluciones infinitas");
			impresionString(s);
		} 
		if (contGen==filaAux.size()-1){
			String s2 = ("\n\nEl sistema es incosistente");
			impresionString (s2);
		}
   }
	public void impresionString(String string){
		TextView t = new TextView(this);
		t.setLayoutParams(params);
		t.setText("" + string);
		l.addView(t);
	}
	public void crearMatriz(){
        char vectorDeIndex [] = new char[2];
        TableLayout tbl2 = new TableLayout(this);
        tbl2.setLayoutParams(params);
        tbl2.setGravity(17);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setLayoutParams(params);
        linearLayout.setOrientation(LinearLayout.HORIZONTAL);
		TableLayout tbl = new TableLayout(this);
		tbl.setLayoutParams(params);
        tbl.setGravity(17);
		TableRow row;
		EditText ed ;
		int index = 0;
		for (int i = 0; i<getColumnas()+1;i++){
			tbl2.setColumnStretchable(i, true);
		}
		row = null;
		for(int i = 0; i < getFilas(); i++){
			row = new TableRow(this);
			row.setLayoutParams(params2);
			for(int j = 0; j<getColumnas()+1;j++){
				Fraccionario frac = array.get(index);
				ed = new EditText(this);
                ed.setEnabled(false);
                if(j==0) {
                    Integer indexFila = i;
                    indexFila = indexFila+1;
                    String sIndexFila = indexFila.toString();
                    Character cIndexFila = sIndexFila.charAt(j);
                    vectorDeIndex[j]=cIndexFila;
                    vectorDeIndex[j+1] = ')';
                    String stringResult = String.copyValueOf(vectorDeIndex);
                    ed.setText(stringResult);
                    row.addView(ed);

                }else{
                    if (frac.getDenominador() != 1) {
                        String format = String.format("%.1f%s%.1f", frac.getNumerador(), "/", frac.getDenominador());
                        ed.setText(format);
                        row.addView(ed);
                        index++;
                    } else {
                        String format = String.format("%.1f", frac.getNumerador());
                        ed.setText(format);
                        row.addView(ed);
                        index++;
                    }
                }
			}
			if(row != null){
				tbl.addView(row);
			}
            for(int k = 0; k < vectorDeIndex.length;k++){
                vectorDeIndex[k] = 0;
            }
		}
        linearLayout.addView(tbl);
        tbl2.addView(linearLayout);
		l.addView(tbl2);
	}
	
	
	
	
	public int getFilas() {
		return filas;
	}

	public void setFilas(int filas) {
		this.filas = filas;
	}

	public int getColumnas() {
		return columnas;
	}

	public void setColumnas(int columnas) {
		this.columnas = columnas;
	}
	
}// fin clase
