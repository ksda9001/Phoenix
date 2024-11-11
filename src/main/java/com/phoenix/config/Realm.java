package com.phoenix.config;

import com.phoenix.entity.Users;
import com.phoenix.service.UserService;
import com.phoenix.util.ConfPassword;
import com.phoenix.util.XMLUtil;
import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashSet;
import java.util.Set;

public class Realm extends AuthorizingRealm {
    @Autowired
    UserService userService;

    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principalCollection) {
        SimpleAuthorizationInfo info = new SimpleAuthorizationInfo();
        //获取登录用户名
        String username = (String) principalCollection.getPrimaryPrincipal();
        Users userEntity = userService.selectUserByUsername(username);
        //查询用户的角色
        String role = userEntity.getRole();
        Set<String> r = new HashSet<>();
        if (role != null) {
            String[] roles = role.split("\\+");
            for (int i = 0; i < roles.length; i++) {
                r.add(roles[i].toString());
            }
            //放入该用户权限信息
            info.setRoles(r);
        }
        return info;
    }

    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authenticationToken) throws AuthenticationException {
        UsernamePasswordToken usernamePasswordToken = (UsernamePasswordToken) authenticationToken;
        String username = usernamePasswordToken.getUsername();
        String password = String.valueOf(usernamePasswordToken.getPassword());
        //判断是否存在用户
        Users userEntity = userService.selectUserByUsername(username);
        if (userEntity == null) {
            return null;
        }
        String pass = userEntity.getPassword();
        //传入密码与数据库校验
        ConfPassword confPassword = new ConfPassword();
        XMLUtil xmlUtil = new XMLUtil();
        //此处进行了二次密码检验
        if (confPassword.getPassword(password, userEntity.getSalt(), xmlUtil.getText()).equals(pass)) {
            return new SimpleAuthenticationInfo(username, password, getName());
        }
        return null;
    }
}
