package cs.toronto.edu.csc207;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public abstract class Account{
    protected double balance; //here we only declare the field
    public Account(double balance){

    }
    public void deposit(double amount){

    }
    public abstract boolean withdraw(double amount);
}

interface InterestBearing{
    void addInterest();
}

class ChequingAccount extends Account{
    private double overdraftLimit;
    public ChequingAccount(double balance){
        super(balance);
    }
    public boolean withdraw(double amount){
        // ...
    }
}

class SavingsAccount extends Account implements InterestBearing{
    private double rate;
    public SavingsAccount(double balance){ //here the field is used,
        //so it is used as a constructor which we do have to implement.
        // +SavingsAccount(balance:double)
        super(balance);
    }
    public boolean withdraw(double amount){
        //...
    }
    public void addInterest(){

    }

}
