package Abstract;
abstract class ATM
{
    abstract void withdraw(double amt);
    abstract void checkbalance();
}
public class BankATM extends ATM {
    private double bal=10000;
    void withdraw(double amt)
    {
        if(amt<=bal)
        {
            bal-=amt;
            System.out.println("withdraw="+amt);
        }
        else {
            System.out.println("Insufficient bal");
        }

    }
    void checkbalance()
    {

        System.out.println("Ramaining balance"+bal);
    }

    public static void main(String[] args) {
        BankATM b=new BankATM();
        b.withdraw(2000);
        b.checkbalance();


    }
}
