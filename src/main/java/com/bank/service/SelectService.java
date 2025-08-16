package com.bank.service;

import com.bank.dao.AccountDao;
import com.bank.exception.PasswordException;
import com.bank.exception.SelectNoUserException;
import com.bank.pojo.AccountUser;

public class SelectService  {

    private AccountDao accountDao = new AccountDao();

    public Double selectUser(String user) throws SelectNoUserException{

        AccountUser accountUser = accountDao.selectOne(user);

        if (accountUser == null) {
            throw new SelectNoUserException("用户不存在");
        }

        return accountUser.getBalance();
    }
}
