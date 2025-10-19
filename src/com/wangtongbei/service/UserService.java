package com.wangtongbei.service;

import com.wangtongbei.bean.User;

import java.sql.SQLException;

/**
 * @author wangtongbei
 * @create 2025-09-04 8:36
 * @desc
 */
public interface UserService {
    User login(String username, String password) throws SQLException;
}
