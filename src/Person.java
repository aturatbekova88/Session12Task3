import java.time.LocalDate;

public class Person {

    String firstName;
    String lastName;
    LocalDate dateOfBirth;


    public Person(String firstName, String lastName, LocalDate dateOfBirth) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
    }

    public void getInfo() {
        System.out.println("first name: " + firstName + "\nlast name: " + lastName + "\ndate of birth: " + dateOfBirth);
    }
}
