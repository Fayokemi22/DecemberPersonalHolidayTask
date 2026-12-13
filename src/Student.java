public class Student {
    private String name;
    private int age;

//    void study() {
//        System.out.println("Student is studying");
//    }

    public static void main(String[] args) {

        Student one = new Student();
        Student two = new Student();
        Student three = new Student();

        one.name = "Kemi";
        one.age = 25;

        two.name = "Kemi";
        two.age = 25;

        three.name = "Bright";
        three.age = 26;

        System.out.println(one.name);
        System.out.println(one.age);

        System.out.println(two.name);
        System.out.println(two.age);

        System.out.println(three.name);
        System.out.println(three.age);

//        one.study();
    }
}

