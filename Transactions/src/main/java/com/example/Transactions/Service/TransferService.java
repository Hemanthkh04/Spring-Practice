package com.example.Transactions.Service;

import com.example.Transactions.Model.Account;
import com.example.Transactions.Repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class TransferService {
    private final AccountRepository accountRepository;

    public TransferService(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    //@Transactional
    public void transferMoney(long idSender,
                              long idReceiver,
                              BigDecimal amount) {
        Account sender = accountRepository.findAccountById(idSender);
        Account receiver = accountRepository.findAccountById(idReceiver);

        BigDecimal senderNewAmount = sender.getAmount().subtract(amount);
        BigDecimal receiverAmount = receiver.getAmount().add(amount);

        accountRepository.changeAmount(idSender,senderNewAmount);
        accountRepository.changeAmount(idReceiver,receiverAmount);

        //throw new RuntimeException("Oh no! Something went wrong!");
    }

    public List<Account> getAllAccounts(){
        return accountRepository.findAllAccount();
    }
}
