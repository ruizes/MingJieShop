package com.mingjie.dao;

import com.mingjie.domain.Address;
import com.mingjie.domain.User;
import com.mingjie.utils.DataSourceUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.SQLException;
import java.util.List;

/**
 * @Author:Liweijian
 * @Description:
 */
public class UserDao {
    public int register(User user) throws SQLException {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());

        String sql = "insert into user values (?,?,?,?,?,?,?,?,?,?)";
        int row = (int)runner.update(sql, user.getUid().replaceAll("-",""), user.getUsername(), user.getPassword(),
                user.getName(), user.getEmail(), user.getTelephone(), user.getBirthday(), user.getSex(),
                user.getState(), user.getCode());

        return row;
    }

    public void active(String activeCode) throws SQLException {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());

        String sql = "update user set state=1 where code=?";
        runner.update(sql,activeCode);
    }

    public Long checkUsername(String username) throws SQLException {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());

        String sql = "select count(*) from user where username=?";
        Long row = (Long) runner.query(sql, new ScalarHandler(), username);

        return row;
    }

    public User login(String username, String password) throws SQLException {

        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());

        String sql = "select * from user where username=? and password=?";
        User user = runner.query(sql, new BeanHandler<User>(User.class), username, password);
        return user;
    }

    // 添加收货地址
    public void addAddress(Address address) throws SQLException {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "insert into address(aid, uid, name, telephone, address, isDefault) values (?, ?, ?, ?, ?, ?)";
        runner.update(sql, address.getAid(), address.getUid(), address.getName(), 
                address.getTelephone(), address.getAddress(), address.getIsDefault());
    }

    // 根据用户id查询收货地址
    public List<Address> findAddressesByUid(String uid) throws SQLException {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "select * from address where uid=? order by isDefault desc, aid desc";
        return runner.query(sql, new BeanListHandler<>(Address.class), uid);
    }

    // 根据地址id查询收货地址
    public Address findAddressByAid(String aid) throws SQLException {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "select * from address where aid=?";
        return runner.query(sql, new BeanHandler<>(Address.class), aid);
    }

    // 更新收货地址
    public void updateAddress(Address address) throws SQLException {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "update address set name=?, telephone=?, address=?, isDefault=? where aid=?";
        runner.update(sql, address.getName(), address.getTelephone(), 
                address.getAddress(), address.getIsDefault(), address.getAid());
    }

    // 删除收货地址
    public void deleteAddress(String aid) throws SQLException {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "delete from address where aid=?";
        runner.update(sql, aid);
    }

    // 设置默认收货地址
    public void setDefaultAddress(String aid, String uid) throws SQLException {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        // 先将所有地址设为非默认
        String sql1 = "update address set isDefault=0 where uid=?";
        runner.update(sql1, uid);
        // 再将指定地址设为默认
        String sql2 = "update address set isDefault=1 where aid=?";
        runner.update(sql2, aid);
    }
}
