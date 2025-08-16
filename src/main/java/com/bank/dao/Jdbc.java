package com.bank.dao;

import com.bank.pojo.AccountUser;

import java.util.List;

public interface Jdbc {
    int insert(AccountUser accountUser);
    int delete(AccountUser accountUser);
    int updateBalance(AccountUser accountUser);
    int updatePassword(AccountUser accountUser);
    AccountUser selectOne(String user);
    List<AccountUser> selectAll();
}
