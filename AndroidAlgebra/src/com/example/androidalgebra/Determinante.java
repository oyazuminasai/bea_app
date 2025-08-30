package com.example.androidalgebra;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.TextView;

public class Determinante extends Activity{

	Button b1,b2;TextView t1;
	
	public void onCreate (Bundle savedInstanceState){
		super.onCreate(savedInstanceState);
		setContentView(R.layout.inverse_activity);
		
		t1 = (TextView) findViewById(R.id.textView_bienvenido);
		Typeface font = Typeface.createFromAsset(getAssets(), "fonts/grunge.ttf");
		t1.setTypeface(font);
		b1 = (Button) findViewById(R.id.button1);
		b2 = (Button) findViewById(R.id.button2);
		
		b1.setOnClickListener(new OnClickListener(){
			
			@Override
			public void onClick(View v) {
				lanzarGauss();
				
			}
		});
		b2.setOnClickListener(new OnClickListener(){
			
			public void onClick(View v){
				lanzarInversa();
			}
		});
		
	}
	
	
	public void lanzarGauss(){
		Intent i = new Intent (this,MainActivity.class);
		startActivity(i);
	}
	public void lanzarInversa(){
		Intent i = new Intent (this,MenuMatriz.class);
		startActivity(i);
	}
}
