import java.util.Scanner;

class Student {

    String name;
    int age;
    String course;

 
    void displayInfo() {
        System.out.println("Student Information");
        System.out.println("-------------------");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

    
        Student student1 = new Student();
        System.out.println("Enter details for Student 1:");
        System.out.print("Name: ");
        student1.name = input.nextLine();
        System.out.print("Age: ");
        student1.age = input.nextInt();
        input.nextLine(); 
        System.out.print("Course: ");
        student1.course = input.nextLine();

        System.out.println();


        Student student2 = new Student();
        System.out.println("Enter details for Student 2:");
        System.out.print("Name: ");
        student2.name = input.nextLine();
        System.out.print("Age: ");
        student2.age = input.nextInt();
        input.nextLine(); 
        System.out.print("Course: ");
        student2.course = input.nextLine();

        System.out.println();

    
        student1.displayInfo();
        student2.displayInfo();

        input.close();
    }
}
