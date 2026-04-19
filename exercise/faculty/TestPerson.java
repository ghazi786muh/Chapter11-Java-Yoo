package exercise.faculty;

public class TestPerson {
    public static void main(String[] args) {

        // create one of each as question says
        Person person = new Person(
            "John Smith",
            "123 Main St",
            "555-1234",
            "john@email.com"
        );

        Student student = new Student(
            "Alice Johnson",
            "456 Oak Ave",
            "555-5678",
            "alice@email.com",
            Student.FRESHMAN
        );

        Employee employee = new Employee(
            "Bob Williams",
            "789 Pine Rd",
            "555-9012",
            "bob@email.com",
            "Office 101",
            55000.0
        );

        Faculty faculty = new Faculty(
            "Dr. Sarah Davis",
            "321 Elm St",
            "555-3456",
            "sarah@email.com",
            "Office 202",
            80000.0,
            "Mon/Wed 2-4pm",
            "Professor"
        );

        Staff staff = new Staff(
            "Mike Brown",
            "654 Maple Dr",
            "555-7890",
            "mike@email.com",
            "Office 303",
            45000.0,
            "IT Manager"
        );

        // invoke toString() on each — exactly what question asks
        System.out.println(person.toString());
        System.out.println(student.toString());
        System.out.println(employee.toString());
        System.out.println(faculty.toString());
        System.out.println(staff.toString());
    }
}