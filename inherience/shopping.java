class lap {
    void pur(String laptop){
        System.out.println("Ordered Product: " + laptop);
    }

    void pur2(String mobile, int quantity){
        System.out.println("Ordered Product: " + mobile + " Quantity: " + quantity);
    }
}

public class shopping {
    public static void main(String[] args) {
        lap purchase = new lap();
        purchase.pur("HP");
        purchase.pur2("Samsung", 2);
    }
}