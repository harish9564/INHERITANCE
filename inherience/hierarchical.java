class hospital {
    void hospitalName() {
        System.out.println("Hospital Name : Apollo");
    }
}

class doctor extends hospital {
    void doctorDetail() {
        System.out.println("Doctor : Patient is in critical condition");
    }
}

class nurse extends hospital {
    void nurseDetail() {
        System.out.println("Nurse : Patient is stable");
    }
}

public class hierarchical { 
    public static void main(String[] args) {
        doctor d = new doctor();
        d.hospitalName();
        d.doctorDetail();

        nurse n = new nurse();
        n.hospitalName();
        n.nurseDetail();
    }
}