package com.bank.service;


import com.bank.dao.AccountDao;
import com.bank.exception.ModifyException;
import com.bank.exception.PasswordException;
import com.bank.exception.SelectNoUserException;
import com.bank.pojo.AccountUser;

public class ModifyService {

    private AccountDao accountDao = new AccountDao();

    public AccountDao getAccountDao() {
        return accountDao;
    }

    public void setAccountDao(AccountDao accountDao) {
        this.accountDao = accountDao;
    }

    public void modify(String user, String oldPassword, String newPassword) throws SelectNoUserException,ModifyException,PasswordException {

        AccountUser accountUser = accountDao.selectOne(user);

        if (accountUser == null) {
            throw new SelectNoUserException("用户不存在");
        }

        if(!accountUser.getPassword().equals(oldPassword)) {
            throw new PasswordException("旧密码错误，请重试");
        }

        accountUser.setPassword(newPassword);
        int i = accountDao.updatePassword(accountUser);

        if(i != 1) {
            throw new ModifyException("密码修改失败，请稍后再试");
        }

    }
}
