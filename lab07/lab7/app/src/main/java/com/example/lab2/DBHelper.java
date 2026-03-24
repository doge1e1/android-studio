package com.example.lab2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.SparseBooleanArray;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {
    //TASK 1: DEFINE THE DATABASE AND TABLE
    private static final int DATABASE_VERSION = 3;
    private static final String DATABASE_NAME = "BB";
    private static final String DATABASE_TABLE = "personalDat";

    //TASK 2: DEFINE THE COLUMN NAMES FOR THE TABLE
    private static final String KEY_TASK_ID = "_id";
    private static final String KEY_NAME = "name";
    private static final String KEY_KNEE = "knee";
    private static final String KEY_AGE = "age";
    private static final String KEY_HEIGHT = "height";
    private static final String KEY_WEIGHT = "weight";
    private static final String KEY_ACT = "act";
    private static final String KEY_SEX ="sex";
    private static final String KEY_IS_DONE = "is_done";
    private int taskCount;

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        MainActivity.a = "i do it ";
        String table = "CREATE TABLE " + DATABASE_TABLE + "("
                + KEY_TASK_ID +
                " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + KEY_NAME + " TEXT NOT NULL, "
                + KEY_KNEE + " INTEGER, "
                + KEY_AGE + " INTEGER, "
                + KEY_HEIGHT + " INTEGER, "
                + KEY_WEIGHT + " INTEGER, "
                + KEY_ACT + " INTEGER, "
                + KEY_SEX + " INTEGER, "
                + KEY_IS_DONE + " INTEGER " + ")";
        db.execSQL(table);
    }

    @Override
    public void onUpgrade(SQLiteDatabase database, int oldVersion, int newVersion) {
        // DROP OLDER TABLE IF EXISTS
        database.execSQL("DROP TABLE IF EXISTS " + DATABASE_TABLE);
        // CREATE TABLE AGAIN
        onCreate(database);
        MainActivity.a = "i do it ";
    }

    //************* DATABASE OPERATIONS: ADD, EDIT, DELETE
    // Adding new task
    public void addName(Member member) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        // ADD KEY-VALUE PAIR INFORMATION FOR THE MEMBER NAME

        values.put(KEY_NAME, member.getName()); // member name

        // ADD KEY-VALUE PAIR INFORMATION FOR
        values.put(KEY_KNEE, member.getKnee());
        values.put(KEY_AGE, member.getAge());
        values.put(KEY_HEIGHT, member.getHeight());
        values.put(KEY_WEIGHT, member.getWeight());
        values.put(KEY_ACT, member.getAct());
        values.put(KEY_SEX, member.getSex());
        values.put(KEY_IS_DONE, member.getIs_done());

        // INSERT THE ROW IN THE TABLE
        db.insert(DATABASE_TABLE, null, values);


        taskCount++;

        // CLOSE THE DATABASE CONNECTION
        db.close();
    }

    public List<Member> getAllMembers() {
        // GET ALL THE TASK ITEMS ON THE LIST
        List<Member> memberList = new ArrayList<Member>();

        // SELECT ALL QUERY FROM THE TABLE
        String selectQuery = "SELECT * FROM " + DATABASE_TABLE;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);
        Member member = null;

        // LOOP THROUGH THE MEMBERS
        if (cursor.moveToFirst()) {
            do {
                try {
                    member = new Member();
                    member.setId(cursor.getInt(0));
                    member.setName(cursor.getString(1));
                    member.setKnee(cursor.getInt(2));
                    member.setAge(cursor.getInt(3));
                    member.setHeight(cursor.getInt(4));
                    member.setWeight(cursor.getInt(5));
                    member.setAct(cursor.getInt(6));
                    member.setSex(cursor.getInt(7));
                    member.setIs_done(cursor.getInt(8));
                    memberList.add(member);
                }catch(Exception e){

                }


                // if (cursor.getCount() == 3) {
                // member.setHeight(cursor.getInt(2));

                //}

                //if (cursor.getCount() == 4) {


                //}
            } while (cursor.moveToNext());
        }

        // RETURN THE LIST OF TASKS FROM THE TABLE
        return memberList;
    }

    public void clearOne(List<Member> list) {
        // GET ALL THE LIST TASK ITEMS AND CLEAR THEM
        //  list.clear();
        list.remove(0);
        SQLiteDatabase db = this.getWritableDatabase();
        //  db.delete(DATABASE_TABLE, null, new String[]{});
        db.close();
    }

    public void updateTask(Member member) {
        // updating row
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NAME, member.getName());
        values.put(KEY_KNEE, member.getKnee());
        values.put(KEY_AGE, member.getAge());
        values.put(KEY_HEIGHT, member.getHeight());
        values.put(KEY_WEIGHT, member.getWeight());
        values.put(KEY_ACT, member.getAct());
        values.put(KEY_SEX, member.getSex());
        values.put(KEY_IS_DONE, member.getIs_done());
        db.update(DATABASE_TABLE, values, KEY_TASK_ID + " = ?", new String[]{String.valueOf(member.getId())});
        db.close();
    }


    // Undone
    public void deleteMember(List<Member> list) {

        List<Member> memberList = new ArrayList<Member>();

        // SELECT ALL QUERY FROM THE TABLE
        String selectQuery = "SELECT * FROM " + DATABASE_TABLE;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);
        Member member = null;
        int count = 0;


        // LOOP THROUGH THE MEMBERS
        if (cursor.moveToFirst()) {
            do {
                if (cursor.getInt(8) == 1) {
                    member = new Member();
                    member.setId(cursor.getInt(0));
                    member.setName(cursor.getString(1));
                    member.setKnee(cursor.getInt(2));
                    member.setAge(cursor.getInt(3));
                    member.setHeight(cursor.getInt(4));
                    member.setWeight(cursor.getInt(5));
                    member.setAct(cursor.getInt(6));
                    member.setSex(cursor.getInt(7));
                    member.setIs_done(cursor.getInt(8));
                    //  list.remove(cursor);
                    list.remove(count);
                    count--;

                    //memberList.add(member);
                    db.delete(DATABASE_TABLE, KEY_TASK_ID + " = ?",
                            new String[]{String.valueOf(Integer.toString(cursor.getInt(0)))});
                }

                count++;
            } while (cursor.moveToNext());
        }


        db.close();
    }


    public Member getMember(List<Member> list) {

        List<Member> memberList = new ArrayList<Member>();

        // SELECT ALL QUERY FROM THE TABLE
        String selectQuery = "SELECT * FROM " + DATABASE_TABLE;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);
        Member member = null;
        int count = 0;


        // LOOP THROUGH THE MEMBERS
        if (cursor.moveToFirst()) {
            do {
                if (cursor.getInt(8) == 1) {

                    member = new Member();
                    member.setId(cursor.getInt(0));
                    member.setName(cursor.getString(1));
                    member.setKnee(cursor.getInt(2));
                    member.setAge(cursor.getInt(3));
                    member.setHeight(cursor.getInt(4));
                    member.setWeight(cursor.getInt(5));
                    member.setAct(cursor.getInt(6));
                    member.setSex(cursor.getInt(7));
                    member.setIs_done(cursor.getInt(8));
                    //member.setIs_done(0);
                    //list.remove(count);
                    //memberList.add(member);

                    ContentValues values = new ContentValues();
                    values.put(KEY_NAME, member.getName());
                    values.put(KEY_KNEE, member.getKnee());
                    values.put(KEY_AGE, member.getAge());
                    values.put(KEY_HEIGHT, member.getHeight());
                    values.put(KEY_WEIGHT, member.getWeight());
                    values.put(KEY_ACT, member.getAct());
                    values.put(KEY_SEX, member.getSex());
                    //values.put(KEY_IS_DONE, member.getIs_done());
                    values.put(KEY_IS_DONE, 0);

                    db.update(DATABASE_TABLE, values, KEY_TASK_ID + " = ?", new String[]{String.valueOf(member.getId())});
                }

                //     count++;
            } while (cursor.moveToNext());
        }
        //   list.remove(list.get(i).getIs_done());
        //String id = "1"; //刪除id為1的資料

        db.close();

        return member;
    }

    public Member resetMember(List<Member> list) {

        List<Member> memberList = new ArrayList<Member>();

        // SELECT ALL QUERY FROM THE TABLE
        String selectQuery = "SELECT * FROM " + DATABASE_TABLE;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);
        Member member = null;
        int count = 0;


        // LOOP THROUGH THE MEMBERS
        if (cursor.moveToFirst()) {
            do {
                if (cursor.getInt(5) == 1) {

                    member = new Member();
                    member.setId(cursor.getInt(0));
                    member.setName(cursor.getString(1));
                    member.setKnee(cursor.getInt(2));
                    member.setAge(cursor.getInt(3));
                    member.setHeight(cursor.getInt(4));
                    member.setWeight(cursor.getInt(5));
                    member.setAct(cursor.getInt(6));
                    member.setSex(cursor.getInt(7));

                    //member.setIs_done(cursor.getInt(5));
                    member.setIs_done(0);
                    //list.remove(count);
                    //memberList.add(member);

                    ContentValues values = new ContentValues();
                    values.put(KEY_NAME, member.getName());
                    values.put(KEY_KNEE, member.getKnee());
                    values.put(KEY_AGE, member.getAge());
                    values.put(KEY_HEIGHT, member.getHeight());
                    values.put(KEY_WEIGHT, member.getWeight());
                    values.put(KEY_ACT, member.getAct());
                    values.put(KEY_SEX, member.getSex());
                    values.put(KEY_IS_DONE, member.getIs_done());
                    //values.put(KEY_IS_DONE, 0);

                    db.update(DATABASE_TABLE, values, KEY_TASK_ID + " = ?", new String[]{String.valueOf(member.getId())});
                }

                //     count++;
            } while (cursor.moveToNext());
        }
        //   list.remove(list.get(i).getIs_done());
        //String id = "1"; //刪除id為1的資料

        db.close();

        return member;
    }
}
