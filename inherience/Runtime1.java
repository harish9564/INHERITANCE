class Food {
    void order(){
        System.out.println("Order your food");
    }
}

class Pizza extends Food {
    @Override
    void order(){
        System.out.println("Order your pizza");
    }
}


public class Runtime1 {
    public static void main(String[] args) {
        Food f = new Pizza();
        f.order();
    }
}
