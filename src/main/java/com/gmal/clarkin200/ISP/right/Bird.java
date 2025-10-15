package com.gmal.clarkin200.ISP.right;

public class Bird implements Animal,Flyable{
    @Override
    public void eat() {
        System.out.println("I'm bird and im eat worms too");
    }

    @Override
    public void makeNoise() {
        System.out.println("Pretty noise");
    }

    @Override
    public void fly() {
        System.out.println("I'm bird I can fly so fast");
    }
}
