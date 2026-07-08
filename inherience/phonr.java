class phoneType1 {
    void type1() {
        System.out.println("1. Android");
    }
}

class phoneType2 extends phoneType1 {
    void type2() {
        System.out.println("2. iOS");
    }
}

class phoneType3 extends phoneType2 {
    void type3() {
        System.out.println("3. Key Pad");
    } 
}      

public class phonr {
    public static void main(String[] args) {
        phoneType3 mobile = new phoneType3();
        
        mobile.type1();
        mobile.type2();
        mobile.type3();
    }
}