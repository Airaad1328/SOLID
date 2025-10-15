package com.gmal.clarkin200.LSP.wrong;


//Але тут ми розуміємо що в не реляційних базах данних немає JOIN
// Що нам тоді повертати в методі
// А якщо в нас буде ще MongoDB
public class RedisDB implements Database {

    @Override
    public void join() {
        // Це порушення принципу LSP
    }

    @Override
    public void create() {
        System.out.println("Створити об'єкт RedisDB");
    }

    @Override
    public void read() {
        System.out.println("Зчитати об'єкт RedisDB");
    }

    @Override
    public void update() {
        System.out.println("Оновити об'єкт RedisDB");
    }

    @Override
    public void delete() {
        System.out.println("Видалити об'єкт RedisDB");
    }
}
