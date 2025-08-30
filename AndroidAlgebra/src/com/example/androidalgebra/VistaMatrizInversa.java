package com.example.androidalgebra;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import java.util.ArrayList;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;

/**
 * Created by camilo on 21/04/15.
 */
public class VistaMatrizInversa extends Activity{


    EditText ed;
    TableLayout tbl,tbl2;
    TextView t,t2;
    LinearLayout l,l2,l3,l4,layout;
    TableRow row,row2;
    MainActivity m;
    Button b;
    static ArrayList <EditText> arrayVistaInversa = new ArrayList <EditText>();

    public void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);

        Typeface font = Typeface.createFromAsset(getAssets(), "fonts/grunge.ttf");
        TableRow.LayoutParams params = new TableRow.LayoutParams(
                TableRow.LayoutParams.MATCH_PARENT, WRAP_CONTENT);
        TableRow.LayoutParams params2 = new TableRow.LayoutParams(
                TableRow.LayoutParams.WRAP_CONTENT, WRAP_CONTENT);
        TableRow.LayoutParams params3 = new TableRow.LayoutParams(
                TableRow.LayoutParams.MATCH_PARENT, MATCH_PARENT);
        layout = new LinearLayout(this);
        layout.setLayoutParams(params3);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(17);
        l3 = new LinearLayout(this);
        l3.setLayoutParams(params);
        l3.setOrientation(LinearLayout.HORIZONTAL);
        t2 = new TextView(this);
        t2.setLayoutParams(params2);
        t2.setTextSize(20);
        t2.setGravity(17);
        t2.setText("\t\tINVERSA DE UNA MATRIZ");
        tbl = new TableLayout(this);
        l= new LinearLayout(this);
        l.setLayoutParams(params);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(17);
        l2= new LinearLayout(this);
        l2.setLayoutParams(params);
        t = new TextView(this);
        t.setLayoutParams(params2);
        t.setGravity(17);
        tbl.setLayoutParams(params);
        tbl.setGravity(17);
        l4 = new LinearLayout(this);
        l4.setLayoutParams(params);
        l4.setOrientation(LinearLayout.HORIZONTAL);
        tbl2 = new TableLayout(this);
        tbl2.setLayoutParams(params);
        tbl2.setGravity(17);
        t.setText("\nIngrese los valores correspondientes para la matriz aumentada:\n");
        l2.addView(t);
        l3.addView(t2);
        //tbl.addView(l3);
        tbl.addView(l2);
        for (int i = 0; i<MenuMatriz.col;i++){
            tbl.setColumnStretchable(i, true);
        }
        row = null;


        for (int i = 0; i < MenuMatriz.filas;i++){
            row = new TableRow(this);
            row.setLayoutParams(params2);
            for (int y = 0; y<MenuMatriz.col;y++){
                ed = new EditText(this);
                ed.setText("\t");
                arrayVistaInversa.add(ed);
                row.addView(ed);
            }

            if (row != null){
                tbl2.addView(row);
            }
        }
        l4.addView(tbl2);
        b = new Button (this);
        b.setLayoutParams(params2);
        b.setText("Calcular Solución");
        b.setGravity(17);
        b.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick (View v){
                lanzarMatriz();
            }
        });
        tbl.addView(l4);
        l.addView(b);
        tbl.addView(l);
        layout.addView(l3);
        layout.addView(tbl);
        //layout.addView(l);
        setContentView(layout);
    }

    public void lanzarMatriz(){
        Intent i = new Intent (this,MainMatriz.class);
        startActivity(i);
    }


}
