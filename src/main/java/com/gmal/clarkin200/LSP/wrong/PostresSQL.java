package com.gmal.clarkin200.LSP.wrong;
// Приклад без реалізації але щоб було зрозуміло принцип
// Поки що все добре ми маємо всі стандартні операції доступні в PostgresSQL
public class PostresSQL implements Database{

    @Override
    public void join() {
        System.out.println("Приэднати об'єкт PostgresSQL");
    }

    @Override
    public void create() {
        System.out.println("Створити об'єкт PostgresSQL");
    }

    @Override
    public void read() {
        System.out.println("Зчитати об'єкт PostgresSQL");
    }

    @Override
    public void update() {
        System.out.println("Оновити об'єкт PostgresSQL");
    }

    @Override
    public void delete() {
        System.out.println("Видалити об'єкт PostgresSQL");
    }
}
