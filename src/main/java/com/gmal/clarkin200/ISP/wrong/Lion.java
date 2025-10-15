package com.gmal.clarkin200.ISP.wrong;
//Лев це звір він може робити все що робить тварина
public class Lion implements Animal{
    @Override
    public void makeNoise() {
        System.out.println("ROAAR!!!");
    }

    @Override
    public void eat() {
        System.out.println("I'm Lion im eat meat");
    }

    @Override
    public void run() {
        System.out.println("I'm Lion I can run so fast!!!");
    }
}
