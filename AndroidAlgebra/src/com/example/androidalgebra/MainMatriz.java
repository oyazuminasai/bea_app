package com.example.androidalgebra;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import java.util.ArrayList;

/**
 * Created by camilo on 21/04/15.
 */
public class MainMatriz extends Activity {

    private int filas,cont,columnas;
    private ArrayList <Fraccionario> array;
    private int numCasillas;
    private Fraccionario frac,fracDet;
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
    private ArrayList <Fraccionario> arrayElementos = new ArrayList <Fraccionario>();
    TextView t;
    Fraccionario elemento;
    Button bLim;
    boolean valorGeneral;
    private ArrayList<Fraccionario> arrayIdeal = new ArrayList<Fraccionario>();
    LinearLayout l;
    TableRow.LayoutParams params;
    private ArrayList <Fraccionario> arrayConservadorValores = new ArrayList<Fraccionario>();


    public void onCreate (Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_matriz_inversa);
        params = new TableRow.LayoutParams(
                android.widget.TableRow.LayoutParams.WRAP_CONTENT);
        l = (LinearLayout) findViewById(R.id.layout_vista_matrizInversa);


        inicializarMatriz();
        llenarMatriz();
        if(valorGeneral==true){
            if(calcularDeterminante()!= null){
            	Fraccionario det = calcularDeterminante();
            if( det.getNumerador() != 0){
            reiniciar();
            inicializarMatriz();
            llenarMatriz();
            calcularSolucion();
            calcularSolucion2();
            inicializarArrayIdeal();
            reiniciar();
            inicializarMatriz2();
            llenarMatriz2();
            calcularSolucion();
            calcularSolucion2();
            String s = "La matriz inversa es:";
            impresionString(s);
            crearMatriz();
            arrayIdeal.clear();
            reiniciar();
            }else{
            String s = "La matriz no es invertible";
            impresionString(s);
            }
            }else{
            	 String s = "La matriz no es invertible";
                 impresionString(s);
            }
        }else{
            String aux = "\nVerifique que el número no contenga caracteres invalidos";
            impresionString(aux);
        }
    }


    public void inicializarMatriz(){
        filas = MenuMatriz.filas;
        columnas = MenuMatriz.col;
        numCasillas = filas*columnas;
        array = new ArrayList <Fraccionario> (numCasillas);
        for (int i = 0;i<numCasillas;i++){
            frac = new Fraccionario (0,1);
            array.add(frac);
        }
    }
    public void inicializarMatriz2(){
        filas = MenuMatriz.filas;
        columnas = MenuMatriz.col*2;
        numCasillas = filas*columnas;
        array = new ArrayList <Fraccionario> (numCasillas);
        for (int i = 0;i<numCasillas;i++){
            frac = new Fraccionario (0,1);
            array.add(frac);
        }
    }
    
    public void inicializarArrayIdeal(){
    	
    	for(int i = 0; i < numCasillas;i++ ){
    		arrayIdeal.add(array.get(i));
    	}
    }
    public void reiniciar(){
        cont = 0;
        array.clear();
        valoresPorFila.clear();
        arrayFilas.clear();
        arrayDevolverValoresFila.clear();
        arrayFilasMod.clear();
        arrayOperacion.clear();
        arrayConservadorValores.clear();
        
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
		Double num,den;boolean value,value2,value3,value4;
		valorGeneral = true;
		for (int i = 0;i<numCasillas;i++){
						
			EditText ed = (EditText) VistaMatrizInversa.arrayVistaInversa.get(i);
			String e = ed.getText().toString();
			value2 = validarTexto(e);
			if(value2==true){
				value3 = validarLetras(e);
				value4 = validarFraccion(e);
				if(value3 == false && value4==true || value3 ==true){
			value = validarFraccion(e);
			if (value == true){
				num = obtenerNumerador(e);
				den = obtenerDenominador(e);
				if (num!=null && den !=null){
					elemento = new Fraccionario (num,den);
					
				}else{
					valorGeneral = false;
					elemento = new Fraccionario(0,1);
					
				}
				
			}else{
				num = Double.parseDouble(e);
				elemento = new Fraccionario (num,1);
				
			}
			
			}else{
				
				valorGeneral = false;
				elemento = new Fraccionario(0,1);
				
			}
		}else{
			elemento = new Fraccionario(0,1);
			
		}
			
			
			array.set(i, elemento);
			
		}
		
	}
    
    
    
    public void llenarMatriz2(){
        Double num,den;boolean value,value2,value3,value4;
        valorGeneral = true;
        for (int i = 0;i<numCasillas;i++){
        	
        	if(i < (MenuMatriz.col*MenuMatriz.filas) ){
            EditText ed = (EditText) VistaMatrizInversa.arrayVistaInversa.get(i);
        	
            String e = ed.getText().toString();
            value2 = validarTexto(e);
            if(value2==true){
                value3 = validarLetras(e);
                value4 = validarFraccion(e);
                if(value3 == false && value4==true || value3 ==true){
                    value = validarFraccion(e);
                    if (value == true){
                        num = obtenerNumerador(e);
                        den = obtenerDenominador(e);
                        if (num!=null && den !=null){
                        	
                            elemento = new Fraccionario (num,den);
                            arrayElementos.add(elemento);
                        }else{
                            valorGeneral = false;
                            elemento = new Fraccionario(0,1);
                            arrayElementos.add(elemento);
                        }

                    }else{
                        num = Double.parseDouble(e);
                        elemento = new Fraccionario (num,1);
                        arrayElementos.add(elemento);
                    }

                }else{

                    valorGeneral = false;
                    elemento = new Fraccionario(0,1);
                    arrayElementos.add(elemento);
                }
            }else{
                elemento = new Fraccionario(0,1);
                arrayElementos.add(elemento);

            }
        	}

        }

       establecerValores(); 
    }
    
    public void establecerValores(){
    	int k = 0;
    	int index,index2;
    	index = 0;index2= 0;
    	for (int i = 0; i < getFilas(); i++){
    		
    		for(int j = 0; j < getColumnas();j++){
    			
    			if(getColumnas()/2 > j){
    				array.set(k, arrayElementos.get(index2));
    				index2++;
    			}else{
    				array.set(k, arrayIdeal.get(index));
    				index++;
    			}
    			k++;
    		}
    	}
    	arrayElementos.clear();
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


    public Fraccionario calcularDeterminante(){
        boolean var;cont = 0;
        capturarFilas();

        for(int j = 0; j<getColumnas();j++){
            Fraccionario aux = (Fraccionario)arrayFilasMod.get(j).get(j);
                if (!(comparar(aux, frac2))) {
                    arrayConservadorValores.add((Fraccionario) arrayFilasMod.get(j).get(j));
                    divFila((Fraccionario) arrayFilasMod.get(j).get(j), arrayFilasMod.get(j), j);
                } else {
                    if (j + 1 < arrayFilasMod.size()) {
                        var = comparar((Fraccionario) arrayFilasMod.get(j).get(j), (Fraccionario) arrayFilasMod.get(j + 1).get(j));
                        if (var == false) {
                            intercambiarFilas(arrayFilasMod.get(j), arrayFilasMod.get(j + 1));
                            arrayConservadorValores.add((Fraccionario) arrayFilasMod.get(j).get(j));
                            divFila((Fraccionario) arrayFilasMod.get(j).get(j), arrayFilasMod.get(j), j);
                            cont++;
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
            }

        }//fin for j
        if(cont%2==0){
            int contArt = 1;
            for(int i = 0; i < arrayConservadorValores.size(); i++){
                if(contArt == 1) {
                    fracDet = Fraccionario.mulFraccionario(new Fraccionario(1,1), arrayConservadorValores.get(i));
                    contArt++;
                }else{
                    fracDet = Fraccionario.mulFraccionario(fracDet,arrayConservadorValores.get(i));
                }
            }
            contArt=0;
            return fracDet;
        }else{
            int contArt = 1;
            for(int i = 0; i < arrayConservadorValores.size(); i++){
                if(contArt == 1) {
                    fracDet = Fraccionario.mulFraccionario(new Fraccionario(1,1), arrayConservadorValores.get(i));
                    contArt++;
                }else{
                    fracDet = Fraccionario.mulFraccionario(fracDet,arrayConservadorValores.get(i));
                }
            }
            contArt=0;
            Fraccionario negativo = new Fraccionario(-1,1);
            Fraccionario aux = Fraccionario.mulFraccionario(fracDet,negativo);
            return aux;
        }
    }//fin calcularSolucion

    public void calcularSolucion2(){

        int cont = 0;
        capturarFilas();

        for(int j = MenuMatriz.col; j>cont;j--){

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
            if(vector[i] == '/'){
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
        double num;
        int index = 0;
        boolean value;
        String stringNum;
        while (vector[index] != '/'){
            vectorNume[index] = vector[index];
            index++;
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

    public void impresionString(String string){
        TextView t = new TextView(this);
        t.setLayoutParams(params);
        t.setText("" + string + "\n");
        l.addView(t);
    }
   
    public void crearMatriz(){
        TableLayout tbl = new TableLayout(this);
        tbl.setLayoutParams(params);
        TableRow row;
        TextView t ;
        int index = 0;
        for (int i = 0; i<getColumnas();i++){
            tbl.setColumnStretchable(i, true);
        }
        row = null;
        for(int i = 0; i < getFilas(); i++){
            row = new TableRow(this);
            row.setLayoutParams(params);
            for(int j = 0; j<getColumnas();j++){
            
                Fraccionario frac = array.get(index);
                t = new TextView(this);
                t.setLayoutParams(params);
                if(frac.getDenominador() != 1){
                    String format = String.format("%.1f%s%.1f", frac.getNumerador(),"/",frac.getDenominador());
                    t.setText("" + format);
                    row.addView(t);
                   index++;
                }else{
                    String format = String.format("%.1f", frac.getNumerador());
                    t.setText("" + format);
                    row.addView(t);
                    index++;
                }
           
            }
            if(row != null){
                tbl.addView(row);
            }

        }
        l.addView(tbl);
    }


    public void calcularSolucion(){
		int index = 0;boolean var;
		capturarFilas();
		
		for(int j = 0; j < MenuMatriz.col;j++){
			Fraccionario aux = (Fraccionario)arrayFilasMod.get(j).get(j);
			if (  !(comparar(aux,frac2)) ){
		      
		    	   divFila((Fraccionario)arrayFilasMod.get(index+j).get(index+j),arrayFilasMod.get(index+j),index+j);
			}else {
				if (j+1 < arrayFilasMod.size()){
				var = comparar( (Fraccionario) arrayFilasMod.get(j).get(j), (Fraccionario) arrayFilasMod.get(j + 1).get(j));
				if (var == false){
					intercambiarFilas(arrayFilasMod.get(j),arrayFilasMod.get(j+1));
					divFila((Fraccionario)arrayFilasMod.get(index+j).get(index+j),arrayFilasMod.get(index+j),index+j);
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
				}
		
		}//fin for j
		
		}//fin calcularSolucion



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
}
