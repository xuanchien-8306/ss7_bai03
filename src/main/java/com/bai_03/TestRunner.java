package com.bai_03;

import com.bai_03.service.TransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TestRunner implements CommandLineRunner {

    private final TransactionService transactionService;

    public TestRunner(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @Override
    public void run(String... args) {

        System.out.println(
                transactionService.withdraw(1000, "123456")
        );

        System.out.println(
                transactionService.transfer("userB", 500, "123456")
        );

        System.out.println(
                transactionService.getBalance()
        );
    }
}
