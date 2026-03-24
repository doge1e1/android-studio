package com.example.lab1;

import androidx.appcompat.app.AppCompatActivity;
import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    public HI hi;
    public TextView celdisplay;
    public TextView humdisplay;
    public TextView hidisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        hi = new HI();
        celdisplay=(TextView) findViewById(R.id.textView4);
        humdisplay=(TextView) findViewById(R.id.textView5);
        hidisplay=(TextView) findViewById(R.id.textView6);
    }
    public void addcel(View view){
        hi.addcel();
        celdisplay.setText(hi.getcel().toString());
    }
    public void minuscel(View view){
        hi.minuscel();
        celdisplay.setText(hi.getcel().toString());
    }
    public void addhum(View view){
        hi.addhum();
        humdisplay.setText(hi.gethum().toString());
    }
    public void minushum(View view){
        hi.minushum();
        humdisplay.setText(hi.gethum().toString());
    }
    public void compute(View view){
        hidisplay.setText(hi.gethi().toString());
    }
    public void reset(View view){
        hi.resetcel();
        hi.resethum();
        hi.resethi();
        celdisplay.setText(hi.getcel().toString());
        humdisplay.setText(hi.gethum().toString());
        hidisplay.setText(hi.resethi().toString());
    }

}