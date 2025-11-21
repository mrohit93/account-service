package com.example.accountservice.dto;

import com.example.accountservice.entity.Account;

import org.springframework.http.ResponseEntity;

import com.example.accountservice.card.Card;
import com.example.accountservicel.loan.Loan;

public class CustomerDetailsResponse {

    private Account account;
    private Card card;
    private ResponseEntity<Loan> loan;

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public ResponseEntity<Loan> getLoan() {
        return loan;
    }

    public void setLoan(ResponseEntity<Loan> loanccount) {
        this.loan = loanccount;
    }
}
