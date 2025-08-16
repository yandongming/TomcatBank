package com.bank.dao;

import com.bank.pojo.AccountUser;
import com.bank.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class AccountDao implements Jdbc{

    private SqlSession sqlSession = SqlSessionUtil.getSqlSessionFactory();

    public SqlSession getSqlSession() {
        return sqlSession;
    }

    public void setSqlSession(SqlSession sqlSession) {
        this.sqlSession = sqlSession;
    }

    @Override
    public int insert(AccountUser accountUser) {
            int insert = sqlSession.insert("account.insertUser", accountUser);
            return insert;
    }

    @Override
    public int delete(AccountUser accountUser) {
        int delete = sqlSession.delete("account.deleteUser", accountUser);
        return delete;
    }

    @Override
    public int updateBalance(AccountUser accountUser) {

        int update = sqlSession.update("account.updateBalance", accountUser);
        return update;

    }

    @Override
    public int updatePassword(AccountUser accountUser) {
        SqlSession sqlSession = SqlSessionUtil.getSqlSessionFactory();
        int update = sqlSession.update("account.updatePassword", accountUser);
        return update;
    }

    @Override
    public AccountUser selectOne(String user) {

        AccountUser accountUser = sqlSession.selectOne("account.selectOneUser", user);
        return accountUser;

    }

    @Override
    public List<AccountUser> selectAll() {

        List<AccountUser> selectAllUser = sqlSession.selectList("account.selectAllUser");
        return selectAllUser;

    }
}
