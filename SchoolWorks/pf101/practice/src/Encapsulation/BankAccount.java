package Encapsulation;

public class BankAccount
{
  public double getBalance(){return this.balance;}

  public void withdraw(double amount)
  {
    if(amount<=0||amount>this.balance)return;
    this.balance-=amount;
  }

  public void deposit(double amount)
  {
    if(amount<=0)return;
    this.balance+=amount;
  }

  private double balance;
}
