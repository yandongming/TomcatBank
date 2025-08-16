package com.bank.service;

import com.bank.dao.AccountDao;
import com.bank.exception.MoneyNotEnoughException;
import com.bank.exception.NoUserException;
import com.bank.exception.PasswordException;
import com.bank.exception.TransferException;
import com.bank.pojo.AccountUser;

public class LoginService {

    private AccountDao accountDao = new AccountDao();

    public AccountDao getAccountDao() {
        return accountDao;
    }

    public void setAccountDao(AccountDao accountDao) {
        this.accountDao = accountDao;
    }

    public void login(String user ,String password) throws NoUserException,PasswordException {

        AccountUser accountUser = accountDao.selectOne(user);

        if(accountUser == null){
            throw new NoUserException("用户不存在，请检查用户名");
        }else if(!accountUser.getPassword().equals(password)){
            throw new PasswordException("密码错误，请重试");
        }
    }
    public boolean check(String user ,String password) throws NoUserException,PasswordException {

        AccountUser accountUser = accountDao.selectOne(user);
        Boolean loop = true;
        if(accountUser == null){
            loop = false;
            throw new NoUserException("用户不存在，请检查用户名");
        }else if(!accountUser.getPassword().equals(password)){
            loop = false;
            throw new PasswordException("密码错误，请重试");
        }
        return loop;
    }
}
