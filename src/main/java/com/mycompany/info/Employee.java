package com.mycompany.info;

public class Employee {
    
    String fname, lname, address;
    String title, dream;
    int age;
    
    Employee(String fname, String lname, String address, String title, String dream, int age){
        this.fname = fname;
        this.lname = lname;
        this.address = address;
        this.title = title;
        this.dream = dream;
        this.age = age;
    }
    
    Employee(String fname, String lname, String title){
        this.fname = fname;
        this.lname = lname;
        this.title = title;
    }
    Employee(){
        fname = "NA";
        lname = "NA";
        address = "NA";
        title = "NA";
        dream = "NA";
        age = 0;
    }
    
    void setfname(String fname){
        this.fname = fname;
    }
    void setlname(String lname){
        this.lname = lname;
    }
    String getfname(){
        return fname;
    }
    String getlname(){
        return lname;
    }
    
    
    
    
    

    }





