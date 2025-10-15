package com.gmal.clarkin200.ISP.right;

public class Fish implements Animal,Swimmable{

    @Override
    public void eat() {
        System.out.println("I'm fish a eat worms");
    }

    @Override
    public void makeNoise() {
        System.out.println("BULB BULB!");
    }

    @Override
    public void swim() {
        System.out.println("Im fish i swim so fast");
    }
}
