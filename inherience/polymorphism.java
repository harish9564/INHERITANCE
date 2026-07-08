class Addition {
    void add(int a, int b) {
        System.out.println("Sum: " + (a + b));
    }

    void add(int a, int b, int c) {
        System.out.println("Sum: " + (a + b + c));
    }
}

public class polymorphism {
    public static void main(String[] args) {
        Addition com = new Addition();
        com.add(50, 60);
        com.add(50, 60, 20);
    }
    
}
