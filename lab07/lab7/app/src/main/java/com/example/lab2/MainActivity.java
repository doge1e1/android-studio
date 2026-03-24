package com.example.lab2;


import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.SparseBooleanArray;

import android.view.LayoutInflater;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import android.content.Intent;
import android.widget.Toast;
import android.widget.ArrayAdapter;

import java.util.List;

import android.widget.ListView;


import java.util.ArrayList;


public class MainActivity extends Activity {
    public static String a;
    protected DBHelper mDBHelper;
    //private ListView listView;
    private List<Member> list;
    private MyAdapter adapt;
    public cal cal;
    public Button gender,reset,mode;
    public EditText h_enter,w_enter,act_enter,leg_enter,age_enter;
    public int height,act,age,leg;
    public double weight;
    public String name,weightrange1,weightrange2,caleach1;
    public int contiune1;
    //SQLite

    //private ListView listView;


    private SparseBooleanArray selected;
    private EditText Name;//輸入名字
    private Button delete;
    private Button add;
    private Button load;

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
        mDBHelper = new DBHelper(this);//架設DATABASE

        h_enter= findViewById(R.id.editTextNumber);
        w_enter=findViewById(R.id.editTextNumber2);
        act_enter= findViewById(R.id.editTextNumber3);
        age_enter=findViewById(R.id.editTextNumber4);
        leg_enter=findViewById(R.id.editTextNumber5);
        gender = findViewById(R.id.button);
        Name = (EditText) findViewById(R.id.editText4);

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
        Bundle bundle0311 =this.getIntent().getExtras();
        try{
            contiune1 = bundle0311.getInt("contiune");
        }
        catch(Exception e){

        }
        if(contiune1==1){
            weight =  bundle0311.getDouble("weight");
            height = bundle0311.getInt("height");
            age = bundle0311.getInt("age");
            leg = bundle0311.getInt("leg");
            act = bundle0311.getInt("act");
            contiune1 = bundle0311.getInt("contiune");
            h_enter.setText(""+height);
            leg_enter.setText(""+leg);
            act_enter.setText(""+act);
            age_enter.setText(""+age);
            w_enter.setText(""+weight);

        }
        //sqlite
        list = mDBHelper.getAllMembers();
        adapt = new MyAdapter(this, R.layout.checkbox, list);
        ListView listTask = (ListView) findViewById(R.id.listView1);
        listTask.setAdapter(adapt);
        listTask.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);


    }

    @Override
    protected void onResume() {
        super.onResume();
        list = mDBHelper.getAllMembers();
        adapt = new MyAdapter(this, R.layout.checkbox, list);
        ListView listTask = (ListView) findViewById(R.id.listView1);
        listTask.setAdapter(adapt);
    }
     public void Add(View view) {//加入TASK
        String s = Name.getText().toString();
        if (s.isEmpty()) {
            Toast.makeText(getApplicationContext(), "不進行新增", Toast.LENGTH_SHORT).show();
        } else {
            Member task;

            height = Integer.valueOf(h_enter.getText().toString());
            int weight1 = Math.round(Integer.valueOf(w_enter.getText().toString()));
            act = Integer.valueOf(act_enter.getText().toString());
            int sex;
            if(cal.gender==0){sex=0;}else{sex=1;}
            if (cal.getmode()==0) {//估算身高

                age = Integer.valueOf(age_enter.getText().toString());
                leg = Integer.valueOf(leg_enter.getText().toString());
                task = new Member(s, leg, age, height , weight1 ,act ,sex);
                    // Name.setText(shipItem.getknee());
                mDBHelper.addName(task);

                    // CLEAR OUT THE TASK EDITVIEW
                Name.setText("");
                leg_enter.setText("");
                age_enter.setText("");
                h_enter.setText("");
                w_enter.setText("");
                act_enter.setText("");

                adapt.add(task);
                // ADD THE TASK AND SET A NOTIFICATION OF CHANGES
            }
            else {//自行輸入
                task = new Member(s, height , weight1 , act , sex);
                mDBHelper.addName(task);
                    //Name.setText(task.getHeight()+"");
                    // CLEAR OUT THE TASK EDITVIEW
                Name.setText("");
                leg_enter.setText("");
                age_enter.setText("");
                h_enter.setText("");
                w_enter.setText("");
                act_enter.setText("");

                adapt.add(task);
                // ADD THE TASK AND SET A NOTIFICATION OF CHANGES
            }

            adapt.notifyDataSetChanged();

            list = mDBHelper.getAllMembers();
            adapt = new MyAdapter(this, R.layout.checkbox, list);
            ListView listTask = (ListView) findViewById(R.id.listView1);
            listTask.setAdapter(adapt);
        }
    }
    public void Load(View view) { // load only one row data,
        list = mDBHelper.getAllMembers();
        adapt = new MyAdapter(this, R.layout.checkbox, list);
        ListView listTask = (ListView) findViewById(R.id.listView1);
        //listTask.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
        listTask.setAdapter(adapt);
        listTask.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        SparseBooleanArray checkedItemPositions = listTask.getCheckedItemPositions().clone();
        int itemCount = listTask.getAdapter().getCount();
        int selectedItemCount = 0;

        for (int i = 0; i < itemCount; i++) {
            if (list.get(i).getIs_done() == 1) {
                selectedItemCount++;
            }
        }

        if (selectedItemCount != 1) {
            Toast.makeText(getApplicationContext(), "不進行載入", Toast.LENGTH_SHORT).show();
        } else {

            Member member = mDBHelper.getMember(list);

            age_enter.setText(member.getAge() + "");
            leg_enter.setText(member.getKnee() + "");
            h_enter.setText(member.getHeight()+"");
            w_enter.setText(member.getWeight()+"");
            act_enter.setText(member.getAct()+"");
            if(member.getSex()==0){
                cal.gender=0;
                gender.setText(R.string.female);
            }
            else{
                cal.gender=1;
                gender.setText(R.string.male);
            }


            //     height.setText(member.getHeight()+"");
            Name.setText(member.getName() + "");
            member.setIs_done(0);
            mDBHelper.updateTask(member);
            adapt.notifyDataSetChanged();


        }

        //listTask.clearChoices();
        //adapt.notifyDataSetChanged();
        list = mDBHelper.getAllMembers();
        adapt = new MyAdapter(this, R.layout.checkbox, list);
        listTask = (ListView) findViewById(R.id.listView1);
        listTask.setAdapter(adapt);
    }
    public void delete(View view) {//delete

        list = mDBHelper.getAllMembers();
        adapt = new MyAdapter(this, R.layout.checkbox, list);
        ListView listTask = (ListView) findViewById(R.id.listView1);
        listTask.setAdapter(adapt);
        listTask.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
        //SparseBooleanArray checkedItemPositions = listTask.getCheckedItemPositions();
        int itemCount = listTask.getAdapter().getCount();
        // reset.setText(itemCount+"");
        int selectedItemCount = 0;


        for (int i = 0; i < itemCount; i++) {
            if (list.get(i).getIs_done() == 1) {
                selectedItemCount++;
            }
        }
        //Name.setText(""+selectedItemCount);


        if (selectedItemCount == 0) {
            Toast.makeText(getApplicationContext(), "不進行刪除", Toast.LENGTH_SHORT).show();
            //break;
        } else {
            mDBHelper.deleteMember(list);
            adapt.notifyDataSetChanged();
        }


        list = mDBHelper.getAllMembers();
        adapt = new MyAdapter(this, R.layout.checkbox, list);
        listTask = (ListView) findViewById(R.id.listView1);
        listTask.setAdapter(adapt);
    }
    public void reset(View view) {
        list = mDBHelper.getAllMembers();
        adapt = new MyAdapter(this, R.layout.checkbox, list);
        ListView listTask = (ListView) findViewById(R.id.listView1);
        //listTask.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
        listTask.setAdapter(adapt);
        listTask.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);

        SparseBooleanArray checkedItemPositions = listTask.getCheckedItemPositions();
        int itemCount = listTask.getAdapter().getCount();
        int selectedItemCount = 0;


        mDBHelper.resetMember(list);

        //checkedItemPositions.clear();
        adapt.notifyDataSetChanged();

        listTask.clearChoices();
        list = mDBHelper.getAllMembers();
        adapt = new MyAdapter(this, R.layout.checkbox, list);
        listTask = (ListView) findViewById(R.id.listView1);
        listTask.setAdapter(adapt);
        //adapt.notifyDataSetChanged();

        age_enter.setText("");
        leg_enter.setText("");
        h_enter.setText("");
        Name.setText("");
        w_enter.setText("");
        act_enter.setText("");
    }

    private class MyAdapter extends ArrayAdapter<Member> {
        Context context;
        List<Member> taskList = new ArrayList<Member>();

        public MyAdapter(Context c, int rId, List<Member> objects) {
            super(c, rId, objects);
            taskList = objects;
            context = c;
        }


        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            CheckBox isDoneChBx = null;
            if (convertView == null) {
                LayoutInflater inflater = (LayoutInflater) context
                        .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                convertView = inflater.inflate(R.layout.checkbox, parent, false);
                isDoneChBx = (CheckBox) convertView.findViewById(R.id.chkStatus);
                convertView.setTag(isDoneChBx);
                isDoneChBx.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        CheckBox cb = (CheckBox) view;
                        Member changeTask = (Member) cb.getTag();
                        changeTask.setIs_done(cb.isChecked() == true ? 1 : 0);
                        mDBHelper.updateTask(changeTask);
                    }
                });
            } else {
                isDoneChBx = (CheckBox) convertView.getTag();
            }
            Member current = taskList.get(position);
            isDoneChBx.setText(current.getName());
            isDoneChBx.setChecked(current.getIs_done() == 1 ? true : false);
            isDoneChBx.setTag(current);
            return convertView;
        }
    }


    private TextWatcher heightTextWatcher = new TextWatcher() {
        //THE INPUT ELEMENT IS ATTACHED TO AN EDITABLE,
        //THEREFORE THESE METHODS ARE CALLED WHEN THE TEXT IS CHANGED
        public void onTextChanged(CharSequence s, int start, int before, int count){
         try{
             cal.getmode();
          if(cal.mode==0){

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


    public void changeToIdeal(View view){
        contiune1=1;
        Bundle bundle = new Bundle();
        Intent intent = new Intent();
        bundle.putString("Name",name);
        bundle.putString("Weightrange1",weightrange1);
        bundle.putString("Weightrange2",weightrange2);
        bundle.putString("caleachday1",caleach1);
        bundle.putDouble("weight",weight);
        bundle.putInt("height",height);
        bundle.putInt("age",age);
        bundle.putInt("leg",leg);
        bundle.putInt("act",act);
        bundle.putInt("contiune",contiune1);

        intent.putExtras(bundle);
        intent.setClass(MainActivity.this,MainActivity2.class);
        startActivity(intent);
        //System.exit(0);
    }
    public void changeToIntro(View view){

        contiune1=1;
        Bundle bundle = new Bundle();
        Intent intent = new Intent();
        bundle.putString("Name",name);
        bundle.putString("Weightrange1",weightrange1);
        bundle.putString("Weightrange2",weightrange2);
        bundle.putString("caleachday1",caleach1);
        bundle.putDouble("weight",weight);
        bundle.putInt("height",height);
        bundle.putInt("age",age);
        bundle.putInt("leg",leg);
        bundle.putInt("act",act);
        bundle.putInt("contiune",contiune1);

        intent.putExtras(bundle);
        intent.setClass(MainActivity.this,MainActivity3.class);
        startActivity(intent);
    }

}

