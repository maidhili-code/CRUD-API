package com.example.studentmanagement;

public class Student {
    private int id;
    private String name;
    private String branch;
    private float cgpa;
    public Student(int id,String name,String branch,float cgpa){
        this.id=id;
        this.name=name;
        this.branch=branch;
        this.cgpa=cgpa;
    }
    public void setId(int id){
        this.id=id;
    }
    public int getId(){
        return id;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setBranch(String branch){
        this.branch=branch;
    }
    public String getBranch(){
        return branch;
    }
    public void setCgpa(float cgpa){
        this.cgpa=cgpa;
    }
    public float getCgpa(){
        return cgpa;
    }
}

