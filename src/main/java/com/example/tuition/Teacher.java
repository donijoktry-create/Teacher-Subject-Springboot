package com.example.tuition;

public class Teacher {
    private Pl pl;

    public Teacher(Pl pl){
        this.pl = pl;
    }


    public void StartClass(){
        this.pl.syntax();

    }
}

