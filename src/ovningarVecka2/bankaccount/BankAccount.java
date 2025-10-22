package ovningarVecka2.bankaccount;

public class BankAccount {
    private int saldo; // attribut

    //konstruktor
    public BankAccount(int saldo) {
        this.saldo = saldo;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

}
