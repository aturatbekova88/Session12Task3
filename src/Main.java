import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //TODO Task 3
        Person person1 = new Person("Aidana","Turatbekova",LocalDate.of(2007,5,11));

        Group group = new Group("Java-20",LocalDate.of(2025,9,8),"Aizat Talaibekovna",new Person[] {person1});

        Company company = new Company("Peaksoft House","Kyrgyzsnat",2020,"Esen Niazov",new Group[] {group});
        company.getInfo();







    }
}