package co.edu.cesde.ga.app;
import co.edu.cesde.ga.model.Person;

public class Main {
    public static void main(String[] args) {

        Person person = new Person();

        person.setUserId(1L);
        person.setCode("654321");
        person.setDocumentNumber("10407829");
        person.setFirstName("Jose");
        person.setLastName("Angel");
        person.setStatus("ACTIVE");

        System.out.println("User ID: " + person.getUserId());
        System.out.println("Code: " + person.getCode());
        System.out.println("Document Number: " + person.getDocumentNumber());
        System.out.println("First Name: " + person.getFirstName());
        System.out.println("Last Name: " + person.getLastName());
        System.out.println("Status: " + person.getStatus());
    }
}

