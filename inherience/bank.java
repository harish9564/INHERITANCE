class bankName {
    void bName() {
        System.out.println("Bank Name : BOB");
    }
}

class acc extends bankName {
    void Accno() {
        System.out.println("ACC NO : 12345");
    }
}

class type extends acc {
    void accType() {
        System.out.println("ACC Type : Savings Account");
    }
}

class inte extends type {
    void interest() {
        System.out.println("Interest : 7%");
    }
}

public class bank {
    public static void main(String[] args) {
        inte d = new inte();
        d.bName();
        d.Accno();
        d.accType();
        d.interest();
    }
}