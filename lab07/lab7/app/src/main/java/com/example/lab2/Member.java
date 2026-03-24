package com.example.lab2;
public class Member {
    // MEMBER ATTRIBUTES
    private int _id;
    private String name;
    private int knee;
    private int age;
    private int height;
    private int weight;
    private int is_done;
    private int act;
    private int sex;


    public Member() {

    }

    public Member(String name, int knee, int age,int height,int weight,int act, int sex) {

        this.name = name;
        this.knee = knee;
        this.age = age;
        this.height = height;
        this.weight = weight;
        this.act = act;
        this.sex = sex;
        is_done=0;



    }

    public Member(String name, int height , int weight , int act , int sex) {
        this.name = name;
        this.height = height;
        this.knee = 0;
        this.age = 0;
        this.weight = weight;
        this.act = act;
        this.sex = sex;
        is_done=0;
    }

    public int getId() {
        return this._id;
    }

    public void setId(int _id) {
        this._id = _id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getKnee() {
        return this.knee;
    }

    public void setKnee(int knee) {
        this.knee = knee;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWeight() {
        return this.weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getAct() {
        return this.act;
    }

    public void setAct(int act) {
        this.act = act;
    }

    public int getSex() {
        return this.sex;
    }

    public void setSex(int sex) { this.sex = sex; }

    public int getIs_done() {
        return is_done;
    }

    public void setIs_done(int done) {
        is_done = done;
    }
}
