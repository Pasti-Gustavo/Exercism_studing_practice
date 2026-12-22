public class SalaryCalculator {
    double multiplierSalary;
    int multiplierBonus;
    public double salaryMultiplier(int daysSkipped) {
       return multiplierSalary = daysSkipped >= 5?0.85:1.0;
    }

    public int bonusMultiplier(int productsSold) {
        return multiplierBonus = productsSold >= 20? 13:10;
    }

    public double bonusForProductsSold(int productsSold) {
        return productsSold * bonusMultiplier(productsSold);
    }

    public double finalSalary(int daysSkipped, int productsSold) {
        double salary = salaryMultiplier(daysSkipped) * 1000 + bonusForProductsSold(productsSold);
        return salary <= 2000.0? salary:2000.0; 
    } 
}
