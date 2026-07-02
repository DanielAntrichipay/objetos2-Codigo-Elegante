package org.example.entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Time {

    public void printShortFormat() {
        DateTimeFormatter shortFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println(shortFormat.format(LocalDate.now()));
    }

    public void printLongFormat() {
        DateTimeFormatter longFormat = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy");
        System.out.println(longFormat.format(LocalDate.now()));
    }
}
