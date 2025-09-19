package com.yupi.example.provider;


import com.yupi.example.common.model.User;
import com.yupi.example.common.service.UserService;

/**
 * @author cw
 * @description 用户服务实现类
 * @create 2025-09-15 15:55
 **/
public class UserServiceImpl implements UserService {
/**
 * Method to retrieve a User object
 * @param user The User object to be retrieved
 * @return The same User object that was passed as parameter
 */
    public User getUser(User user) {
    // Print the username to console
        System.out.println("用户名： "+user.getName());
    // Return the user object
        return user;
    }
}
