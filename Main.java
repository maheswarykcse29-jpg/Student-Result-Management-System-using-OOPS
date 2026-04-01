class Student {
    String name;
    int rollNo;
    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }
    void calculateResult() {
        System.out.println("Calculating result...");
    }
    void display() {
        System.out.println("\nName: " + name);
        System.out.println("Roll No: " + rollNo);
    }
}
class SchoolStudent extends Student {
    int m1, m2, m3;
    SchoolStudent(String name, int rollNo, int m1, int m2, int m3) {
        super(name, rollNo);
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }
    // override
    void calculateResult() {
        int total = m1 + m2 + m3;
        double percentage = total / 3.0;
        display();
        System.out.println("Total: " + total);
        System.out.println("Percentage: " + percentage);
    }
}
class CollegeStudent extends Student {
    int m1, m2, m3;
    CollegeStudent(String name, int rollNo, int m1, int m2, int m3) {
        super(name, rollNo);
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }
    // override 
    void calculateResult() {
        int total = m1 + m2 + m3;
        double avg = total / 3.0;
        String grade;
        if (avg >= 80) grade = "A";
        else if (avg >= 60) grade = "B";
        else if (avg >= 40) grade = "C";
        else grade = "Fail";
        display();
        System.out.println("Average: " + avg);
        System.out.println("Grade: " + grade);
    }
}
public class Main {
    public static void main(String[] args) {
        Student s;
        s = new SchoolStudent("Manisha", 1, 80, 75, 85);
        s.calculateResult();
        s = new CollegeStudent("Rahul", 2, 65, 70, 60);
        s.calculateResult();
    }
}

