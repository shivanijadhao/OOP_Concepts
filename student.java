class student {
    String name;

    student(String n) {
        name = n;
    }

    public static void main(String[] args) {
        student s = new student("Shivani");
        System.out.println(s.name);
    }
}