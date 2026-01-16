
public class TaxCalculator {
    private String t1 = "Tax Free", t2 = "Lower Tax Bracket", t3 ="Middle Tax Bracket", t4 ="UpperTaxBracket"; 
    double totalRevenue, taxCollected, totalPAYE = 0.00, taxFreeAmount =0.00, lowerTaxAmount =0.00, middleTaxAmount =0.00, upperTaxAmount =0.00;
    
    public void calculatePAYE(double taxableIncome){
        if (taxableIncome < 4500) {
           
            taxFreeAmount = taxableIncome;
            totalPAYE = taxFreeAmount;
        }
        else if(4501 < taxableIncome  && taxableIncome< 6900 ){
           
            lowerTaxAmount = ((taxableIncome - 4500) * 0.25);
            totalPAYE = lowerTaxAmount + taxFreeAmount;

         }
        else if(6901 < taxableIncome && taxableIncome < 11600){
           
             middleTaxAmount = ((taxableIncome - taxFreeAmount - lowerTaxAmount) * 0.30);
             totalPAYE = middleTaxAmount +lowerTaxAmount +taxFreeAmount;
        }
        else if (11601 < taxableIncome) {
           
             upperTaxAmount = ((taxableIncome - taxFreeAmount - lowerTaxAmount -middleTaxAmount - 2010) * 0.375);
             totalPAYE = middleTaxAmount +lowerTaxAmount +taxFreeAmount + upperTaxAmount + 2010;
        }
        else{
            System.out.println("Invalid Tax Bracket");
        }
    }


    public void getTaxBracket(double taxableIncome){
        if (taxableIncome < 4500) {
            System.out.println(t1);
           
        }
        else if(4501 < taxableIncome  && taxableIncome< 6900 ){
            System.out.println(t2);
           

         }
        else if(6901 < taxableIncome && taxableIncome < 11600){
            System.out.println(t3);
             
        }
        else if (11601 < taxableIncome) {
            System.out.println(t4);
             
        }
        else{
            System.out.println("Invalid Tax Bracket");
        }
    }


         public void calculateTotalTaxFromArray(double [] employees){
           totalRevenue = 0.00;
            taxCollected = 0.00;

            for (double employee : employees) {
             calculatePAYE(employee);
             totalRevenue += totalPAYE;
             
           }
           System.out.println("Total Tax Collected: ZMW " + totalRevenue);
       }
}
