package com.gmal.clarkin200.DIP.right;
// Низькорівневі деталі реалізують абстракції
public class SmtpNotifier implements Notifier{
    @Override
    public void send(String to, String message) {
        System.out.println("SMTP -> " + to + ": " + message);
    }
}
