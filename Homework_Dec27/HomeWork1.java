import java.util.ArrayList;
import java.util.List;


class University {
    private static University instance = null; 
    
    public String name;
    public boolean isPublic;
    public List<String> faculties;


    private University() {
        this.name = "TSU";
        this.isPublic = true;
        this.faculties = new ArrayList<>();
        this.faculties.add("Computer Science");
        this.faculties.add("Business");
    }

    public static University getInstance() {
        if (instance == null) {
            instance = new University();
        }
        return instance;
    }

    @Override
    public String toString() {
        return "University " + name + ", Is Public: " + isPublic + ", Faculties: " + faculties;
    }
}

class Student {
    String name;
    String surname;
    String Id;
    int age;
    University university;

    public Student(String name, String surname, String Id, int age) {
        this.name = name;
        this.surname = surname;
        this.Id = Id;
        this.age = age;
      
        this.university = University.getInstance();
    }

    public void printInfo() {
        System.out.println("Student: " + name + " " + surname + ", Age: " + age);
        System.out.println(university.toString());
    }
}

public class HomeWork1 {
    public static void main(String[] args) {
        Student student = new Student("Gio", "Jagiashvili", "0102787001829", 29);
        student.printInfo();
    }
}