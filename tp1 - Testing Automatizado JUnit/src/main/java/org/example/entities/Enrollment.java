package org.example.entities;

import java.time.LocalDate;

public class Enrollment {
    private LocalDate enrollmentDate;
    private Participant enrollmentParticipant;

    public Enrollment(Participant enrollmentParticipant) {
        this.enrollmentDate = LocalDate.now();
        this.enrollmentParticipant = enrollmentParticipant;
    }

    public boolean isParticipant (Participant participant){
        return participant.getId() == enrollmentParticipant.getId();
    }
}
