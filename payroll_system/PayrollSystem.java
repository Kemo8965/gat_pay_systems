public class PayrollSystem {
    public static void main(String[] args) {
        System.out.println("====== Welcome to GatPay Systems ===========");
        Employee emp1 = new Employee("gp-0001","Kondwani","Tembo","234988/11/1",87405.89);
        Employee emp2 = new Employee("gp-0002","Emily","Mulenga","786123/71/1",25987.65);

        NAPSAEmployee [] employees = new NAPSAEmployee[10];

        employees[0] = new NAPSAEmployee("NAP-0001", "gp-0001", "Kondwani", "Mwale", 123900.89, 0, true, "780989/11/1");
        employees[1] = new NAPSAEmployee("NAP-0002", "gp-0002", "Karen", "Mwape", 323900.89, 0, true, "780989/11/1");
        employees[2] = new NAPSAEmployee("NAP-0003", "gp-0003", "Mwaka", "Banda", 6900.89, 0, true, "780229/11/1");
        employees[3] = new NAPSAEmployee("NAP-0004", "gp-0004", "Gerrad", "Kombe", 8900.89, 0, true, "540989/11/1");
        
        TaxCalculator newTaxCalc = new TaxCalculator();

       

        
    }
}
