package com.bank.service;


import com.bank.dao.AccountDao;
import com.bank.exception.ModifyException;
import com.bank.exception.PasswordException;
import com.bank.exception.SelectNoUserException;
import com.bank.pojo.AccountUser;

public class SaveService {

    private AccountDao accountDao = new AccountDao();

    public AccountDao getAccountDao() {
        return accountDao;
    }

    public void setAccountDao(AccountDao accountDao) {
        this.accountDao = accountDao;
    }

    public void save(String user, String password, Double balance) throws SelectNoUserException,ModifyException,PasswordException {

        AccountUser accountUser = accountDao.selectOne(user);

        if (accountUser == null) {
            throw new SelectNoUserException("用户不存在");
        }

        if(!accountUser.getPassword().equals(password)) {
            throw new PasswordException("密码错误，请重试");
        }

        accountUser.setBalance(accountUser.getBalance()+balance);
        int i = accountDao.updateBalance(accountUser);

        if(i != 1) {
            throw new ModifyException("存入失败，请稍后再试");
        }

    }
}