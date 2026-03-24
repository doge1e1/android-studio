package com.example.lab2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {
    public cal cal;
    public TextView standardweight_display;
    public TextView weightrange_display;
    public TextView caleachday_display;
    public TextView warning;
    public Button gender,comp,reset;
    public EditText h_enter,w_enter,act_enter;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cal=new cal();
        standardweight_display=(TextView) findViewById(R.id.textView5);
        weightrange_display=(TextView) findViewById(R.id.textView7);
        caleachday_display=(TextView) findViewById(R.id.textView9);
        warning = (TextView) findViewById(R.id.textView8);
        h_enter= findViewById(R.id.editTextNumber);
        w_enter=findViewById(R.id.editTextNumber2);
        act_enter= findViewById(R.id.editTextNumber3);
        gender = findViewById(R.id.button);
        comp = findViewById(R.id.button2);
        reset = findViewById(R.id.button3);

        /*gender.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(cal.getgender()==1){
                    cal.changegender();
                    gender.setText(R.string.female);

                }
                else{
                    cal.changegender();
                    gender.setText(R.string.male);

                }
            }
        });
        h_enter.getText().toString();
        w_enter.getText().toString();
        act_enter.getText().toString();
        int height,act;
        double weight;

        height=Integer.valueOf(h_enter.getText().toString());
        weight=Double.valueOf(w_enter.getText().toString());
        act=Integer.valueOf(act_enter.getText().toString());
        /*h_enter.addTextChangedListener(heightTextWatcher);
        public TextWatcher heightTextWatcher= new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        }*/
        /*int htemp=0;
        double wtemp=0;
        int acttemp=0;
        try {
             //htemp=Integer.parseInt((height));
            //cal.setHeight((int) Integer.parseInt(h_enter.getText().toString()));
            cal.setHeight(height);
           // cal.setWeight((double) Double.parseDouble(w_enter.getText().toString()));
            cal.setWeight(weight);
            //cal.setActivity((int) Integer.parseInt(act_enter.getText().toString()));
            cal.setActivity(act);
        }catch(Exception e){
            warning.setText(R.string.warning);
            //htemp=0;
        }
        /*try {
             //wtemp=Double.parseDouble((weight));

        }catch(Exception e){
            warning.setText(R.string.warning);
            //wtemp=0;
        }*/
        /*try {
             //acttemp=Integer.parseInt((act));
            cal.setActivity((int) Integer.parseInt(act_enter.getText().toString()));
            cal.setActivity(Integer.parseInt(act));
        }catch(Exception e){
            warning.setText(R.string.warning);
            //acttemp=0;
        }*/
        /*int finalHtemp = htemp;
        double finalWtemp = wtemp;
        int finalActtemp = acttemp;
        comp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cal.compstandard();
                cal.compavgweightdown();
                cal.compavgweightup();
                cal.compcaleachday();
                standardweight_display.setText(String.format("%.01f", cal.getStandardweight()));
                weightrange_display.setText((String.format("%.01f", cal.getWeightaveragedown()) + "~" + String.format("%.01f", cal.getWeightaverageup())));
                //caleachday_display.setText(String.format("%f",cal.getCaleachday()));
                }
        });*/

    }
    public void changegender(View view){
        if(cal.getgender()==1){
            cal.changegender();
            gender.setText(R.string.female);

        }
        else{
            cal.changegender();
            gender.setText(R.string.male);
        }
    }
    public void compute(View view) {
        int height,act;
        double weight;
        try {
            height = Integer.valueOf(h_enter.getText().toString());
            weight = Double.valueOf(w_enter.getText().toString());
            act = Integer.valueOf(act_enter.getText().toString());
        }catch (Exception e){
            warning.setText(R.string.warning);
            return;
        }


        cal.setHeight(height);
        cal.setWeight(weight);
        cal.setActivity(act);

        cal.compstandard();
        cal.compavgweightdown();
        cal.compavgweightup();
        cal.compcaleachday();
        standardweight_display.setText(String.format("%.01f", cal.getStandardweight()));
        weightrange_display.setText((String.format("%.01f", cal.getWeightaveragedown()) + "~" + String.format("%.01f", cal.getWeightaverageup())));
        caleachday_display.setText(String.format("%.01f",cal.getCaleachday()));
    }
    public void reset (View view){
        weightrange_display.setText("");
        standardweight_display.setText("");
        caleachday_display.setText("");
        h_enter.setText(null);
        w_enter.setText(null);
        act_enter.setText(null);
    }

}