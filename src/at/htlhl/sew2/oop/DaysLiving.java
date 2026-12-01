package at.htlhl.sew2.oop;

import java.time.LocalDate;

public class DaysLiving {
    void main() {
        LocalDate dob = LocalDate.of(2009, 11, 13);
        IO.println(LocalDate.now().toEpochDay() - dob.toEpochDay());
    }
}
