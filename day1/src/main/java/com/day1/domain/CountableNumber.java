package com.day1.domain;

public class CountableNumber {
    private int number;
    private int count;

    public CountableNumber(int number){
        this.number = number;
        this.count = 0;
    }

    public void incrementCount(){
        this.count++;
    }

    public int getCount(){
        return this.count;
    }

    public int getNumber(){
        return this.number;
    }

    public  void setNumber(int number){
        this.number = number;
        this.count = 0;
    }

    @Override
    public String toString(){
        return "Number: " + this.number + " " + "Count: " + this.count;
    }
}
