package com.example.androidalgebra;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

/**
 * Created by camilo on 21/04/15.
 */
public class MenuMatriz extends Activity {

    static int filas,col;
    Button button;
    EditText editText1, editText2;
    String s2,s;


    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.vista_inversa);

        editText1 = (EditText) findViewById(R.id.editText_matriz_inversa1);
        editText2 = (EditText) findViewById(R.id.editText_matriz_inversa2);
        button = (Button) findViewById(R.id.button_matriz_inversa);

        button.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                 s = editText1.getText().toString();
                s2 = editText2.getText().toString();

                if(validarTexto(s) && validarTexto(s2)){

                    if(validarLetras(s) && validarLetras(s2)){

                        if(s.equals(s2)){
                            filas = Integer.parseInt(s);
                            col = Integer.parseInt(s2);
                            if(filas>1&&col>1){
                                VistaMatrizInversa.arrayVistaInversa.clear();
                                lanzarMatrizInversa();
                            }
                        }
                    }
                }


            }
        });


    }

    private void lanzarMatrizInversa() {
        Intent i = new Intent(this, VistaMatrizInversa.class);
        startActivity(i);
    }


    public boolean validarTexto(String s) {

        if (!(s.equals(""))) {
            return true;
        } else {
            return false;
        }
    }

    public boolean validarLetras(String stringNum) {
        try {
            int num = Integer.parseInt(stringNum);
            return true;
        } catch (Exception e) {
            return false;
        }


    }
}