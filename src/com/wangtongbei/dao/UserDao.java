package com.wangtongbei.dao;

import com.wangtongbei.bean.User;

import java.sql.SQLException;

/**
 * @author wangtongbei
 * @create 2025-09-04 8:35
 * @desc
 */
public interface UserDao {
    User findByUsernameAndPassword(String username, String password) throws SQLException;
}
