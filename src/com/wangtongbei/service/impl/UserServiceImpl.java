package com.wangtongbei.service.impl;

import com.wangtongbei.bean.User;
import com.wangtongbei.dao.UserDao;
import com.wangtongbei.dao.impl.UserDaoImpl;
import com.wangtongbei.service.UserService;

import java.sql.SQLException;

/**
 * @author wangtongbei
 * @create 2025-09-04 8:36
 * @desc
 */
public class UserServiceImpl implements UserService {
    UserDao userDao = new UserDaoImpl();
    @Override
    public User login(String username, String password) throws SQLException {
        return userDao.findByUsernameAndPassword(username, password);
    }
}
