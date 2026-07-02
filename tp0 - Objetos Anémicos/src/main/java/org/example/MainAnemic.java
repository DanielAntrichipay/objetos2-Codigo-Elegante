package org.example;

import org.example.entities.TimeAnemic;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MainAnemic {
    static void main() {
        TimeAnemic date = new TimeAnemic();
        LocalDate newDate = LocalDate.now();
        date.setDate(newDate);

        DateTimeFormatter shortFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter longFormat = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy");
        System.out.println(date.getDate().format(shortFormat));
        System.out.println(date.getDate().format(longFormat));
    }
}
