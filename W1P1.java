public class W1P1 {

    public static void main(String[] args) {

        student s = new student("Adrian","backend","Atlanta");

        System.out.println(s.name);
        System.out.println(s.course);
        System.out.println(s.city);
    }
}

class student {

    String name;
    String course;
    String city;

    student(String name, String course, String city) {
        this.name = name;
        this.course = course;
        this.city = city;
    }

}