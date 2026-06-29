class Demo {
    void show(int a) {
        System.out.println("Integer: " + a);
    }
    void show(String s) {
        System.out.println("String: " + s);
    }
    public static void main(String[] args) {
        Demo d = new Demo();
        d.show(5);
        d.show("Hello");
    }
}
