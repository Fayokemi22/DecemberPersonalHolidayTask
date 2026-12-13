public class Student {
    private String name;
    private int age;

    void study() {
        System.out.println("Student is studying");
    }

    public static void main(String[] args) {

        Student kemi = new Student();

        kemi.name = "Kemi";
        kemi.age = 20;

        kemi.study();
    }
}

