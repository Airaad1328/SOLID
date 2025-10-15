package com.gmal.clarkin200.DIP.wrong;

//Низькорівнений модуль
public class SmtpEmailSender {
    void send (String to,String message) {
        System.out.println("SMTP -> " + to + ": " + message);
    }
}
