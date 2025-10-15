package com.gmal.clarkin200.singleresponsibility.wrong;

import java.util.Objects;

public class User {

    private Long id;
    private String name;
    private String email;
    private Integer age;

    public User(Long id, String name, String email, Integer age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    //  Порушення принципу Single Responsibility

    public boolean isAdult () {
        return age >= 18;
    }



    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                '}';
    }
}
