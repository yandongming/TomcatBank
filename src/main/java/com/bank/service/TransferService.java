package com.bank.service;

import com.bank.dao.AccountDao;
import com.bank.exception.MoneyNotEnoughException;
import com.bank.exception.NoToUserException;
import com.bank.exception.NoUserException;
import com.bank.exception.TransferException;
import com.bank.pojo.AccountUser;

public class TransferService implements Transfer{
    private AccountDao accountDao = new AccountDao();

    public AccountDao getAccountDao() {
        return accountDao;
    }

    public void setAccountDao(AccountDao accountDao) {
        this.accountDao = accountDao;
    }

    @Override
    public void transfer(String fromAccount, String toAccount, Double money) throws MoneyNotEnoughException, NoUserException, TransferException,NoToUserException {

        AccountUser fromAccountUser = accountDao.selectOne(fromAccount);

        if(fromAccountUser == null) {
            throw new NoUserException("转出账户不存在，转账失败");
        }

        if(fromAccountUser.getBalance() < money) {
            throw new MoneyNotEnoughException("余额不足，转账失败");
        }

        AccountUser toAccountUser = accountDao.selectOne(toAccount);
        if(toAccountUser == null){
            throw new NoToUserException("收款人不存在，转账失败");
        }

        fromAccountUser.setBalance(fromAccountUser.getBalance() - money);
        toAccountUser.setBalance(toAccountUser.getBalance() + money);

        int count = accountDao.updateBalance(fromAccountUser);
        count += accountDao.updateBalance(toAccountUser);

        if(count != 2) {
            throw new TransferException("转账失败, 请稍后再试");
        }
    }
}
