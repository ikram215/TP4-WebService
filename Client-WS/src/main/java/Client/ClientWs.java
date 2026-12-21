package Client;

import proxy.BankAccount;
import proxy.EBankService;
import proxy.EBank;

import java.util.List;

public class ClientWs {
    public static void main(String[] args){
        EBankService middleware = new EBank().getEBankServicePort();
        System.out.println(middleware.convertEuroToDH(6500));
        BankAccount bankAccount = middleware.getAccount(1);
        System.out.println(bankAccount.getAccountId());
        System.out.println(bankAccount.getBalance());
        System.out.println(bankAccount.getCreatedAt());

        List<BankAccount> accounts = middleware.accountList();
        accounts.forEach(acc->{
            System.out.println("-------------------------");
            System.out.println(bankAccount.getAccountId());
            System.out.println(bankAccount.getBalance());
            System.out.println(bankAccount.getCreatedAt());
        });

    }
}
