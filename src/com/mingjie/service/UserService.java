package com.mingjie.service;

import com.mingjie.dao.UserDao;
import com.mingjie.domain.Address;
import com.mingjie.domain.User;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * @Author:Liweijian
 * @Description:
 */
public class UserService {

    //注册
    public boolean register(User user) {

        UserDao dao = new UserDao();
        int row = 0;
        try {
           row = dao.register(user);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return row > 0 ? true:false;
    }

    //激活邮件
    public void active(String activeCode) {
        UserDao dao = new UserDao();
        try {
            dao.active(activeCode);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //校验用户是否存在
    public boolean checkUsername(String username) {
        UserDao dao = new UserDao();
        Long row = 0L;
        try {
            row = dao.checkUsername(username);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return row > 0?true:false;
    }

    //用户登录
    public User login(String username, String password) {

        UserDao dao = new UserDao();
        User user = null;

        try {
            user = dao.login(username,password);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }

    // 添加收货地址
    public boolean addAddress(Address address) {
        UserDao dao = new UserDao();
        try {
            dao.addAddress(address);
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 根据用户id查询收货地址
    public List<Address> findAddressesByUid(String uid) {
        UserDao dao = new UserDao();
        try {
            return dao.findAddressesByUid(uid);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // 根据地址id查询收货地址
    public Address findAddressByAid(String aid) {
        UserDao dao = new UserDao();
        try {
            return dao.findAddressByAid(aid);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // 更新收货地址
    public boolean updateAddress(Address address) {
        UserDao dao = new UserDao();
        try {
            dao.updateAddress(address);
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 删除收货地址
    public boolean deleteAddress(String aid) {
        UserDao dao = new UserDao();
        try {
            dao.deleteAddress(aid);
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 设置默认收货地址
    public boolean setDefaultAddress(String aid, String uid) {
        UserDao dao = new UserDao();
        try {
            dao.setDefaultAddress(aid, uid);
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
