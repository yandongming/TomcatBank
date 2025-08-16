package com.bank.service;

import com.bank.dao.AccountDao;
import com.bank.exception.*;
import com.bank.pojo.AccountUser;

public class EnrollService {
    private AccountDao accountDao = new AccountDao();

    public AccountDao getAccountDao() {
        return accountDao;
    }

    public void setAccountDao(AccountDao accountDao) {
        this.accountDao = accountDao;
    }

    public void enroll(String user ,String password,String repassword) throws NoSamePassword,EnrollUserException,HaveUserException{

        if(!password.equals(repassword)){
            throw new NoSamePassword("两次密码不一致，请重新输入");
        }

        AccountUser accountUser1 = accountDao.selectOne(user);
        if(accountUser1 != null){
            throw new HaveUserException("用户名已存在，请更换用户名");
        }

        AccountUser accountUser = new AccountUser(user,password);

        int insert = accountDao.insert(accountUser);
        if(insert != 1){
            throw new EnrollUserException("注册失败，请稍后再试");
        }
    }
}
