package com.bank.service;

import com.bank.dao.AccountDao;
import com.bank.exception.DeleteException;
import com.bank.exception.ModifyException;
import com.bank.exception.PasswordException;
import com.bank.exception.SelectNoUserException;
import com.bank.pojo.AccountUser;

public class DeleteService {

    private AccountDao accountDao = new AccountDao();

    public AccountDao getAccountDao() {
        return accountDao;
    }

    public void setAccountDao(AccountDao accountDao) {
        this.accountDao = accountDao;
    }

    public void delete(String user, String Password) throws SelectNoUserException, DeleteException, PasswordException {

        AccountUser accountUser = accountDao.selectOne(user);

        if (accountUser == null) {
            throw new SelectNoUserException("用户不存在");
        }

        if(!accountUser.getPassword().equals(Password)) {
            throw new PasswordException("密码错误，请重试");
        }

        int i = accountDao.delete(accountUser);

        if(i != 1) {
            throw new DeleteException("账户注销失败，请稍后再试");
        }

    }

}
