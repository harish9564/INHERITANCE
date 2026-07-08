class employee {
    void employeedetails(){
        System.out.println("Name : Salman");
    }
}

class role extends employee {
    void roleDetail(){
        System.out.println("Role : HR");
    }
}

public class studentperson {
    public static void main(String[] args) {
        role emp = new role();
        emp.employeedetails();
        emp.roleDetail();
        
    }
}
