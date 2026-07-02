import org.example.entities.Contest;
import org.example.entities.Participant;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class EnrollTest {
    @Test
    public void enroll(){
        LocalDate startEnrollDate = LocalDate.of(2026, 1, 1);
        LocalDate endEnrollDate = LocalDate.MAX;

        Participant participant = new Participant("FirstName", "LastName", "dni");
        Contest contest = new Contest("Contest", startEnrollDate, endEnrollDate);

        contest.enroll(participant);

        Assertions.assertTrue(contest.isEnroll(participant));
    }
    @Test
    public void enrollFirstDay (){
        LocalDate startEnrollDate = LocalDate.now();
        LocalDate endEnrollDate = LocalDate.MAX;

        Participant participant = new Participant("FirstName", "LastName", "dni");
        Contest contest = new Contest("Contest", startEnrollDate, endEnrollDate);

        contest.enroll(participant);

        Assertions.assertTrue(contest.isEnroll(participant));
    }
    @Test
    public void enrollAfterDeadline (){
        LocalDate startEnrollDate = LocalDate.MAX;
        LocalDate endEnrollDate = LocalDate.MAX;

        Participant participant = new Participant("FirstName", "LastName", "dni");
        Contest contest = new Contest("Contest", startEnrollDate, endEnrollDate);

        Assertions.assertThrows(RuntimeException.class, () -> contest.enroll(participant));
    }
}
