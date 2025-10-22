public class Company {

    String companyName;
    String country;
    int yearOfFoundation;
    String founder;
    Group [] groups;


    
    public Company(String companyName, String country, int yearOfFoundation, String founder, Group[] groups) {
        this.companyName = companyName;
        this.country = country;
        this.yearOfFoundation =yearOfFoundation;
        this.founder = founder;
        this.groups = groups;
    }

    public void getInfo() {
        System.out.println("company name: "+companyName+"\ncountry: "+country+"\nyear of foundation: "+yearOfFoundation+"\nfounder: "+founder);
        for (Group group : groups) {
            group.getInfo();
        }
    }

}
