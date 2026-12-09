package _11_exception_handling;

public class Demo2 {
    public static void main(String[] args) {
        class BankAccount {
            int balance;

            void deposit(int amount) {
                balance = balance + amount;
            }
        }
        BankAccount bankAccount = null;
        bankAccount.deposit(1000);//NPE
    }
}
