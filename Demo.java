class Demo {

    static void show() {
        System.out.println("Static Method");
    }

    void display() {
        System.out.println("Instance Method");
    }

    public static void main(String[] args) {

        Demo.show();

        Demo d = new Demo();
        d.display();
    }
}
