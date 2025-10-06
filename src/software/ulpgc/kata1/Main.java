package software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person alba = new Person("Alba", LocalDate.of(2005, 3, 6));
        System.out.println(alba);
    }
}
