package com.example.lab4;

import android.content.Intent;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.text.*;
import android.view.View;
import android.widget.*;
import android.widget.SeekBar;

public class MainActivity2 extends AppCompatActivity {
    public SeekBar sbnumber;
    public TextView numberoutput;
    public int progress2=2;
    public int Continue1=0;
    public Button button;
    public int [] check0= new int[8];
    public int [] check1= new int[8];
    public int [] check2= new int[8];
    public int [] check3= new int[8];
    public int [] check4= new int[8];
    public int [] check5= new int[8];
    public int [] check6= new int[8];
    public int [] check7= new int[8];
    public int [] check2_0= new int[8];
    public int [] check2_1 = new int[8];
    public int [] check2_2= new int[8];
    public int [] check2_3 = new int[8];
    public int [] check2_4 = new int[8];
    public int [] check2_5 = new int[8];
    public int [] check2_6 = new int[8];
    public int [] check2_7 = new int[8];
    public int p_x;
    public int p_y;
    int hitnumber;
    int missnumber;
    int rednumber;
    int speed;
    Double Score;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        sbnumber=findViewById(R.id.seekBar);
        numberoutput =findViewById(R.id.textView71);
        button= findViewById(R.id.button2);
        button.setEnabled(false);
        test();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Bundle bundle0311 =this.getIntent().getExtras();
        try{
            Continue1 = bundle0311.getInt("Continue");
            numberoutput.setText("Level"+progress2);
        }catch (Exception e) {
            numberoutput.setText("");
        }
        if(Continue1==1){
            try{
                button.setEnabled(true);
                check0 = bundle0311.getIntArray("check0");
                check1 = bundle0311.getIntArray("check1");
                check2 = bundle0311.getIntArray("check2");
                check3 = bundle0311.getIntArray("check3");
                check4 = bundle0311.getIntArray("check4");
                check5 = bundle0311.getIntArray("check5");
                check6 = bundle0311.getIntArray("check6");
                check7 = bundle0311.getIntArray("check7");
                check2_0 = bundle0311.getIntArray("check2_0");
                check2_1 = bundle0311.getIntArray("check2_1");
                check2_2 = bundle0311.getIntArray("check2_2");
                check2_3 = bundle0311.getIntArray("check2_3");
                check2_4 = bundle0311.getIntArray("check2_4");
                check2_5 = bundle0311.getIntArray("check2_5");
                check2_6 = bundle0311.getIntArray("check2_6");
                check2_7 = bundle0311.getIntArray("check2_7");
                p_x = bundle0311.getInt("start_X");
                p_y = bundle0311.getInt("Start_y");
                hitnumber= bundle0311.getInt("Hitnumber");
                missnumber = bundle0311.getInt("Missnumber");
                rednumber = bundle0311.getInt("Rednumber");
                speed=bundle0311.getInt("Speed");
                Score=bundle0311.getDouble("Score");
            }catch (Exception e){
                numberoutput.setText("Error");
            }
        }
    }

    public void test(){
        sbnumber.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override

            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                try{
                numberoutput.setText( ""+progress);
                progress2=progress;
                }catch (Exception e){
                    numberoutput.setText(""+progress2);
                }
            }


            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }
    public void Newgame(View view){
        Bundle bundle = new Bundle();
        Intent intent = new Intent();
        numberoutput.setText( ""+progress2);
        bundle.putInt("Name",progress2);
        intent.putExtras(bundle);
        intent.setClass(MainActivity2.this,MainActivity.class);
        startActivity(intent);

    }
    public void Contiune(View view){
        numberoutput.setText(""+p_x+p_y);
        Bundle bundle = new Bundle();
        Intent intent = new Intent();
        bundle.putInt("Name",progress2);
        bundle.putIntArray("check0",check0);
        bundle.putIntArray("check1",check1);
        bundle.putIntArray("check2",check2);
        bundle.putIntArray("check3",check3);
        bundle.putIntArray("check4",check4);
        bundle.putIntArray("check5",check5);
        bundle.putIntArray("check6",check6);
        bundle.putIntArray("check7",check7);
        bundle.putIntArray("check2_0",check2_0);
        bundle.putIntArray("check2_1",check2_1);
        bundle.putIntArray("check2_2",check2_2);
        bundle.putIntArray("check2_3",check2_3);
        bundle.putIntArray("check2_4",check2_4);
        bundle.putIntArray("check2_5",check2_5);
        bundle.putIntArray("check2_6",check2_6);
        bundle.putIntArray("check2_7",check2_7);
        bundle.putInt("start_X",p_x);
        bundle.putInt("start_y",p_y);
        bundle.putInt("Hitnumber",hitnumber);
        bundle.putInt("Missnumber",missnumber);
        bundle.putInt("Rednumber",rednumber);
        bundle.putInt("Speed",speed);
        bundle.putDouble("Score",Score);
        bundle.putInt("Continue",Continue1);
        intent.putExtras(bundle);
        intent.setClass(MainActivity2.this,MainActivity.class);
        startActivity(intent);

    }
    public void Exit(View view){
        Intent startMain = new Intent(Intent.ACTION_MAIN); startMain.addCategory(Intent.CATEGORY_HOME);
        startMain.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK); startActivity(startMain); System.exit(0);
    }

}