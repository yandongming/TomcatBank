
package com.bank.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


//基于Lombok的注解来简化代码
//@Data注解会自动生成getter、setter、toString、equals和hashCode
//@NoArgsConstructor注解会自动生成无参构造方法
//@AllArgsConstructor注解会自动生成全参构造方法
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountUser {
    private Long id;
    private String user;
    private String password;
    private double balance;


    public AccountUser(String user, String password) {
        this.user = user;
        this.password = password;
    }


/*    public AccountUser() {
    }

    public AccountUser(Long id, String user, String password, double balance) {
        this.id = id;
        this.user = user;
        this.password = password;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "AccountUser{" +
                "id=" + id +
                ", user='" + user + '\'' +
                ", password='" + password + '\'' +
                ", balance=" + balance +
                '}';
    }*/
}
