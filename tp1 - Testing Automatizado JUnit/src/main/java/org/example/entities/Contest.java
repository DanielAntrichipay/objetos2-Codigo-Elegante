package org.example.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Contest {

    private String name;
    private LocalDate startEnrollDate;
    private LocalDate endEnrollDate;

    private List<Enrollment> enrollmentParticipants = new ArrayList<>();

    public Contest(String name, LocalDate startEnrollDate, LocalDate endEnrollDate) {
        this.name = name;
        this.startEnrollDate = startEnrollDate;
        this.endEnrollDate = endEnrollDate;
    }

    public void enroll (Participant participant) throws RuntimeException {
        LocalDate currentDate = LocalDate.now();

        if (currentDate.isEqual(this.startEnrollDate) || ((currentDate.isAfter(this.startEnrollDate)) && (currentDate.isBefore(this.endEnrollDate)))){
            Enrollment newEnrollment = new Enrollment(participant);
            this.enrollmentParticipants.add(newEnrollment);
        }
        else{ throw new RuntimeException ("Fuera del periodo de inscripción."); }
    }

    public boolean isEnroll (Participant participant) {
        for (Enrollment enrollment : enrollmentParticipants) {
            if (enrollment.isParticipant(participant)){
                return true;
            }
        }
        return false;
    }
}
