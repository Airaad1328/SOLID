package com.gmal.clarkin200.opencloseprincipal.right;


import com.gmal.clarkin200.opencloseprincipal.PaymentType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//Так через рефлексію можна буде підтягнути відповідний PaymentProcess

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface PaymentProcess {
    PaymentType value();
}
