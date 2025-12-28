// BIT504 - YourName - YourStudentID - Assessment 2
package library;  // ← change only if your package has a different name

public class Member {
    private String id;
    private String firstName;
    private String lastName;
    private int age;

    // Constructor
    public Member(String id, String firstName, String lastName, int age) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    // Nice display format
    @Override
    public String toString() {
        return "ID: " + id + " | " + firstName + " " + lastName + " | Age: " + age;
    }
}