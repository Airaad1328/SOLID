package com.gmal.clarkin200.singleresponsibility.right;

public class AgeValidationService {

    // Правильний підхід відокремлення логіки
    public String checkAge (User user) {
        return user.getAge() >= 18 ?
                "User is adult" :
                "ACCESS DENIED";
    }
}
