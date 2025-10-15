package com.gmal.clarkin200.ISP.wrong;

public class Snake implements Animal{
    @Override
    public void makeNoise() {
        System.out.println("SHHHHHH!!!");
    }

    @Override
    public void eat() {
        System.out.println("I'm snake i eat rats");
    }

    @Override
    public void run() {
        // Змія не має ніг тож нам треба робити заглушку на цей метод
        // Але якщо якийсь розробник не знає про це може бути Exception
        // Це порушення принципу ISP
        throw new IDontHaveLegsException("I'm snake i can't run");
    }
}
