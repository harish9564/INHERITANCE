class students {
    void name(String name){
        System.out.println("Student Name: " + name);
    }

    void name(String name, String status){
        System.out.println("Student Name: " + name + ", Status: " + status);
    }
}

public class attendance {
    public static void main(String[] args) {
        students stu = new students();
        stu.name("Prem");
        stu.name("Prem", "Absent");
    }
}