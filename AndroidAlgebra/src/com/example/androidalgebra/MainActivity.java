package com.example.androidalgebra;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity  {

	EditText editText1,editText2;
	
	String stringDimX,stringDimY;
	static int dimX,dimY,casillas;
	Button b1 ;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		
		editText1 = (EditText) findViewById(R.id.editText1);
		editText2 = (EditText) findViewById(R.id.editText2);
		
		b1 = (Button) findViewById(R.id.button_array);
		b1.setOnClickListener(new OnClickListener(){
			public void onClick(View view){
				boolean value = establecerValores();
				if(value==true){
				lanzarVista();
				}
			}
		});
	
		
		
	}
	
	
	public void lanzarVista(){
		Intent i = new Intent(this,Vista.class);
		Vista.arrayVista.clear();
		startActivity(i);
	}
	public boolean establecerValores(){
		boolean value1,value2,value3,value4;
		int dif= 0;
		stringDimX =  editText1.getText().toString();
		stringDimY =  editText2.getText().toString();
		value1 = validarTexto(stringDimX);
		value2 = validarTexto(stringDimY);
		if(value1==true&&value2==true){
			value3 = validarLetras(stringDimX);
			value4 = validarLetras(stringDimY);
			if(value3==true&&value4==true){
		dimX = Integer.parseInt(stringDimX);
		dimY = Integer.parseInt(stringDimY);
		casillas = dimX*dimY;
		dif = dimY-dimX;
		if(dif==1 && dimY !=0  && dimX > 1){
			return true;
		}else{
			return false;
		}
		
			}else{
				return false;
			}
			
		}else{
			return false;
		}
	}
	
	
	public int getDimX() {		
		return dimX;
	}
	public void setDimX(int dimX) {
		MainActivity.dimX = dimX;
	}
	public int getDimY() {
		return dimY;
	}
	public void setDimY(int dimY) {
		MainActivity.dimY = dimY;
	}
	public int getCasillas() {
		return casillas;
	}
	public void setCasillas(int casillas) {
		MainActivity.casillas = casillas;
	}


	public boolean validarTexto(String s){
		
		if (!(s.equals(""))){
			return true;
		}else{
			return false;
		}
	}
	
	public boolean validarLetras(String stringNum){
		try{
			int num = Integer.parseInt(stringNum);
			return true;
		}catch(Exception e){
			return false;
		}
	}


	
}
