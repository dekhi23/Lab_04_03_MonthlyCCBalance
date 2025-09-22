public class Main
{
    public static void main(String[] args)
    {
        int intialBalance = 5000; //Starting credit card balance
        double interestRate = .017; // 17% interest rate
        double balanceAfterMonth1 = 0;
        double interestPlusBalance = 0;
        double interstPlusBalance2 = 0;
        double balanceAfterMonth2 = 0;

        balanceAfterMonth1 = intialBalance + intialBalance * interestRate;
        interestPlusBalance = balanceAfterMonth1 + intialBalance;
        balanceAfterMonth2 = interestPlusBalance + interestRate;
        interstPlusBalance2 = balanceAfterMonth2 + interestPlusBalance;

        System.out.println("The interest month 1 is: " + balanceAfterMonth1);
        System.out.println("The interest plus intial balance: " + interestPlusBalance);
        System.out.println("The interest after month 2 is: " + balanceAfterMonth2);
        System.out.println("The interest plus intial balance after the second month is: " + interstPlusBalance2);
    }
}

