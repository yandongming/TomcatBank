package com.bank.service;

import com.bank.exception.MoneyNotEnoughException;
import com.bank.exception.NoToUserException;
import com.bank.exception.NoUserException;
import com.bank.exception.TransferException;

public interface Transfer {
    void transfer(String fromAccount, String toAccount, Double money) throws MoneyNotEnoughException, NoUserException, TransferException, NoToUserException;
}
