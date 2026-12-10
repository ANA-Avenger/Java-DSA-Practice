class Student {
    String name;
    int roll;
    double cgpa;
}

public class UserDefDataType {
    // public static class Student {
    // String name;
    // int roll;
    // double cgpa;
    // }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        s1.name = "Student A";
        s1.roll = 1;
        s1.cgpa = 8.0;

        s2.name = "Student B";
        s2.roll = 2;
        s2.cgpa = 9.0;
        System.out.println(s1.name + " " + s2.roll + " " + s2.name);
    }
}
