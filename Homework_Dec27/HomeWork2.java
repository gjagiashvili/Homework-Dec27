abstract class Employee {
    String name;
    String surname;
    String Id;
    int age;

    public Employee(String name, String surname, String Id, int age) {
        this.name = name;
        this.surname = surname;
        this.Id = Id;
        this.age = age;
    }

    abstract double getSalary();
    
    @Override
    public String toString() {
        return "სახელი: " + name + " " + surname + ", ხელფასი: " + getSalary();
    }
}

class FullTime extends Employee {
    double fixedSalary;

    public FullTime(String name, String surname, String Id, int age, double fixedSalary) {
        super(name, surname, Id, age);
        this.fixedSalary = fixedSalary;
    }

    @Override
    double getSalary() {
        return fixedSalary;
    }
}

class PartTime extends Employee {
    int workedDays;
    double dailyRate;

    public PartTime(String name, String surname, String Id, int age, int workedDays, double dailyRate) {
        super(name, surname, Id, age);
        this.workedDays = workedDays;
        this.dailyRate = dailyRate;
    }

    @Override
    double getSalary() {
        return workedDays * dailyRate;
    }
}


class EmployeeFactory {
    public Employee getEmployee(Boolean t) {
        if (t) {
            return new FullTime("Gio", "Jagiashvili", "01024073220", 45, 2000);
        } else {
            // სხვა შემთხვევაში PartTime
            return new PartTime("ნიკა", "დოლიძე", "0102402032322", 19, 50, 700);
        }
    }
}

public class HomeWork2 {
    public static void main(String[] args) {
        EmployeeFactory factory = new EmployeeFactory();

        Employee emp1 = factory.getEmployee(true);
        Employee emp2 = factory.getEmployee(false);

        System.out.println(emp1);
        System.out.println(emp2);
    }
}