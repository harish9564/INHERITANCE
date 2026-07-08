class rcas {
    void collegeDetail() {
        System.out.println("College : Rathinam");
    }
}

class staff extends rcas {
    void staffDetails() {
        System.out.println("Staff : Inform to Student that Saturday is holiday");
    }
}

class student extends staff {
    void studentDetails() {
        System.out.println("Dear Student : On Saturday is holiday informed by Managament");
    }
}

public class college {
    public static void main(String[] args) {
        student managament = new student();
        managament.collegeDetail();
        managament.staffDetails();
        managament.studentDetails();
    }
}