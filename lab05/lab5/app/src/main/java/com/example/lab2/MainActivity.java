package com.example.lab2;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.text.TextWatcher;

import android.text.Editable;



public class MainActivity extends AppCompatActivity {
    public cal cal;
    public TextView standardweight_display;
    public TextView weightrange_display;
    public TextView caleachday_display;
    public Button gender,reset,mode;
    public EditText h_enter,w_enter,act_enter,leg_enter,age_enter;
    public int height,act,age,leg,weight;
    public String name,weightrange1,weightrange2,caleach1;

    @Override
    protected void onStart() {
        super.onStart();
        overridePendingTransition(R.anim.answer_in, R.anim.question_out);

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cal=new cal();
        standardweight_display=(TextView) findViewById(R.id.textView5);
        weightrange_display=(TextView) findViewById(R.id.textView7);
        caleachday_display=(TextView) findViewById(R.id.textView9);

        h_enter= findViewById(R.id.editTextNumber);
        w_enter=findViewById(R.id.editTextNumber2);
        act_enter= findViewById(R.id.editTextNumber3);
        age_enter=findViewById(R.id.editTextNumber4);
        leg_enter=findViewById(R.id.editTextNumber5);
        gender = findViewById(R.id.button);

        reset = findViewById(R.id.button3);
        mode = findViewById(R.id.button4);

        h_enter.addTextChangedListener(weightTextWatcher);  // listener
        w_enter.addTextChangedListener(weightTextWatcher);
        act_enter.addTextChangedListener(weightTextWatcher);
        leg_enter.addTextChangedListener(heightTextWatcher);
        age_enter.addTextChangedListener(heightTextWatcher);
        leg_enter.setEnabled(true);   //初始填入
        age_enter.setEnabled(true);
        h_enter.setEnabled(false);


    }

    /*@Override
    public void onSaveInstanceState(@NonNull Bundle outState, @NonNull PersistableBundle outPersistentState) {
        Bundle bundle = new Bundle();
        bundle.putFloat("Height_Main",height);
        bundle.putFloat("Weight_Main",weight);
        bundle.putFloat("Age_Main",age);
        bundle.putFloat("Act_Main",act);
        bundle.putFloat("Leg_Main",leg);
        super.onSaveInstanceState(outState, outPersistentState);
    }*/

    private TextWatcher heightTextWatcher = new TextWatcher() {
        //THE INPUT ELEMENT IS ATTACHED TO AN EDITABLE,
        //THEREFORE THESE METHODS ARE CALLED WHEN THE TEXT IS CHANGED
        public void onTextChanged(CharSequence s, int start, int before, int count){
         try{
             cal.getmode();
          if(cal.mode==0){
              int leg;
              int age;
              leg  = Integer.valueOf(leg_enter.getText().toString());
              age = Integer.valueOf(age_enter.getText().toString());
              cal.setLeg(leg);
              cal.setAge(age);
              cal.modeGetHeight();
              h_enter.setText(Long.toString(Math.round(cal.getAge())));

          }
         }
          catch(Exception e){
              return;
          }
        }
        public void afterTextChanged(Editable s) {}
        public void beforeTextChanged(CharSequence s,
                                      int start, int count, int after){}
    };
    private TextWatcher weightTextWatcher = new TextWatcher() {
        //THE INPUT ELEMENT IS ATTACHED TO AN EDITABLE,
        //THEREFORE THESE METHODS ARE CALLED WHEN THE TEXT IS CHANGED

        public void onTextChanged(CharSequence s,
                                  int start, int before, int count){
            height=0;
            act=0;
            age=0;
            leg=0;
            double weight=0;
            cal.getmode();
            try {
                height = Integer.valueOf(h_enter.getText().toString());
                weight = Double.valueOf(w_enter.getText().toString());
                act = Integer.valueOf(act_enter.getText().toString());
            }catch (Exception e){
               // warning.setText(R.string.warning);
                return;
            }
            if(cal.mode==1){
                cal.setHeight(height);
            }
            else
            {
                cal.modeGetHeight();
            }
            cal.setWeight(weight);
            cal.setActivity(act);
            cal.compstandard();
            cal.compavgweightdown();
            cal.compavgweightup();
            cal.compcaleachday();
            name =  String.format("%.01f", cal.getStandardweight());
            weightrange1=String.format("%.01f", cal.getWeightaveragedown());
            weightrange2=String.format("%.01f", cal.getWeightaverageup());
            caleach1=String.format("%.01f",cal.getCaleachday());
        }
        public void afterTextChanged(Editable s) {}
        public void beforeTextChanged(CharSequence s,
                                      int start, int count, int after){}
    };

    public void changegender(View view){

        if(cal.getgender()==1){
            cal.changegender();
            gender.setText(R.string.female);

        }
        else{
            cal.changegender();
            gender.setText(R.string.male);
        }
            height=0;
            act=0;
            age=0;
            leg=0;
            double weight=0;
            cal.getmode();
            try {
                height = Integer.valueOf(h_enter.getText().toString());
                weight = Double.valueOf(w_enter.getText().toString());
                act = Integer.valueOf(act_enter.getText().toString());
            }catch (Exception e){
                // warning.setText(R.string.warning);
                return;
            }
            if(cal.mode==1){
                cal.setHeight(height);
            }
            else
            {
                cal.modeGetHeight();
            }
            cal.setWeight(weight);
            cal.setActivity(act);
            cal.compstandard();
            cal.compavgweightdown();
            cal.compavgweightup();
            cal.compcaleachday();
            name =  String.format("%.01f", cal.getStandardweight());
            weightrange1=String.format("%.01f", cal.getWeightaveragedown());
            weightrange2=String.format("%.01f", cal.getWeightaverageup());
            caleach1=String.format("%.01f",cal.getCaleachday());

    }

    public void changemode(View view){
        if(cal.getmode()==1){
            cal.changemode();
            mode.setText("估算身高"); //mode=0,估算身高;
            leg_enter.setEnabled(true);
            age_enter.setEnabled(true);
            h_enter.setEnabled(false);
        }
        else{
            cal.changemode();
            mode.setText("自行輸入"); //mode=1,自行輸入;
            leg_enter.setEnabled(false);
            age_enter.setEnabled(false);
            h_enter.setEnabled(true);
        }
    }
    public void mode0(View view){
        cal.modeGetHeight();
        h_enter.setText(cal.getHeight());
    }

    public void reset (View view){
        weightrange_display.setText("");
        standardweight_display.setText("");
        caleachday_display.setText("");
        h_enter.setText(null);
        w_enter.setText(null);
        act_enter.setText(null);
        leg_enter.setText(null);
        age_enter.setText(null);
    }
    public void changeToIdeal(View view){
        Bundle bundle = new Bundle();
        Intent intent = new Intent();
        bundle.putString("Name",name);
        bundle.putString("Weightrange1",weightrange1);
        bundle.putString("Weightrange2",weightrange2);
        bundle.putString("caleachday1",caleach1);
        intent.putExtras(bundle);
        intent.setClass(MainActivity.this,MainActivity2.class);
        startActivity(intent);
        //System.exit(0);
    }
    public void changeToIntro(View view){
        Intent intent = new Intent();
        intent.setClass(MainActivity.this,MainActivity3.class);
        startActivity(intent);
    }
}