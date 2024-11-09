package com.phoenix.service.impl;

import com.phoenix.mapper.UserMapper;
import com.phoenix.service.UserService;
import com.phoenix.util.ConfPassword;
import com.phoenix.util.SaltRandom;
import com.phoenix.util.XMLUtil;
import com.phoenix.entity.Users;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Objects;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserMapper userMapper;

    //注册
    @Override
    public Boolean register(Users user, String sw) {
        //后端校验
        //确保 姓名，密码，电话，邮箱，地址已输入
        if (StringUtils.isEmpty(user.getPassword()) || StringUtils.isEmpty(user.getUserName()) || StringUtils.isEmpty(user.getUserPhone()) || StringUtils.isEmpty(user.getUserNick())) {
            return false;
        }
        //防止用户名重复
        //Empty != NULL
        //Controller层已进行相同校验，此处用于防止终止SQL造成出错
        //若为用户修改则不进行校验
        if (!sw.equals("adminEdit")) {
            if (userMapper.getUserByUsername(user.getUserName()) != null) {
                return false;
            }
        }
        //判断是否加盐，如没有则进行加盐
        if (user.getSalt() == null || user.getSalt().equals("")) {
            SaltRandom saltRandom = new SaltRandom();
            ConfPassword confPassword = new ConfPassword();
            XMLUtil xmlUtil = new XMLUtil();
            String salt = saltRandom.getRandomSalt();
            //设置加盐
            user.setSalt(salt);
            String password = confPassword.getPassword(user.getPassword(), user.getSalt(), xmlUtil.getText());
            //设置密码
            user.setPassword(password);
        }
        //数据预处理
        //设置用户权限,判断请求来源（注册则默认为用户）
        if (sw.equals("register")) {
            user.setRole("user");
        }
        if (sw.equals("adminEdit")) {
            try {
                Boolean bo = userMapper.editUser(user);
                if (bo) {
                    return true;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return false;
        }
        //设置启停状态
        user.setUserStatus("enable");
        try {
            Boolean booleann = userMapper.addUser(user);
            if (booleann) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    //登录
    @Override
    public Boolean login(String username, String password) {
        Users user = userMapper.getUserByUsername(username);
        //判断账户启停情况
        if (StringUtils.isEmpty(user) || user.getUserStatus().equals("disable")) {
            return false;
        }
        ConfPassword confPassword = new ConfPassword();
        //获取配置文件中的迭代次数
        XMLUtil xmlUtil = new XMLUtil();
        String realpassword = confPassword.getPassword(password, user.getSalt(), xmlUtil.getText());
        if (realpassword.equals(user.getPassword())) {
            return true;
        }
        return false;
    }

    @Override
    public Users selectUserByUsername(String username) {
        return userMapper.getUserByUsername(username);
    }

    @Override
    public Users selectUserByID(String userID) {
        return userMapper.getUserByID(userID);
    }

    //用户修改自己信息
    @Override
    public Boolean updateUser(Users user) {
        //后端校验
        //确保 姓名，密码，电话，邮箱，地址已输入
        if (StringUtils.isEmpty(user.getPassword()) || StringUtils.isEmpty(user.getUserName()) || StringUtils.isEmpty(user.getUserPhone()) || StringUtils.isEmpty(user.getUserNick())) {
            return false;
        }
        //防止用户名重复
        //Empty != NULL
        Users userCheck = userMapper.getUserByUsername(user.getUserName());
        if (userCheck != null && !Objects.equals(userCheck.getUserID(), user.getUserID())) {
            return false;
        }
        //判断是否加盐，如没有则进行加盐
        if (user.getSalt() == null || user.getSalt().equals("")) {
            SaltRandom saltRandom = new SaltRandom();
            ConfPassword confPassword = new ConfPassword();
            XMLUtil xmlUtil = new XMLUtil();
            String salt = saltRandom.getRandomSalt();
            //设置加盐
            user.setSalt(salt);
            String password = confPassword.getPassword(user.getPassword(), user.getSalt(), xmlUtil.getText());
            //设置密码
            user.setPassword(password);
        }
        try {
            Boolean bo = userMapper.updateUser(user);
            if (bo) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
