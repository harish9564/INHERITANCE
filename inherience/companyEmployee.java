class company {
    void companyDetail() {
        System.out.println("Company : Gensyx Solutions");
    }
}

class role1 extends company {
    void roleNAme1() {
        System.out.println("Role 1 : Manager");
    }
}

class role2 extends role1 {
    void roleNAme2() {
        System.out.println("Role 2 : Developer");
    }
}

public class companyEmployee {
    public static void main(String[] args) {
        role2 managament = new role2();
        managament.companyDetail();
        managament.roleNAme1();
        managament.roleNAme2();
    }
}