package org.example.entities;

import java.util.UUID;

public class Participant {
    private UUID userId = UUID.randomUUID();
    private String firstname;
    private String lastname;
    private String dni;

    public Participant(String firstname, String lastname, String dni) {
        this.userId = UUID.randomUUID();
        this.firstname = firstname;
        this.lastname = lastname;
        this.dni = dni;
    }

    public Object getId() { return userId; }
}
