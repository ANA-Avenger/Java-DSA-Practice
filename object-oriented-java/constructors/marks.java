public class marks {
    public static class Student{
        String name;
        int rno;
        int marks[];
        Student(int a){
            marks = new int[a];
        }
    }
    public static void main(String[] args) {
        Student s1 = new Student(5);
        Student s2 = new Student(4);
    }
}
