package org.summer.service.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.summer.dao.UserMapper;
import org.summer.entity.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;



@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    @CacheEvict(value = {"users", "userPages"}, allEntries = true) // 添加用户时清空所有用户列表和分页缓存
    public boolean addUser(User user) {
        return userMapper.insert(user) > 0;
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "user", key = "#uid"), // 删除指定用户缓存
            @CacheEvict(value = {"users", "userPages"}, allEntries = true) // 清空用户列表和分页缓存
    })
    public boolean deleteUser(int uid) {
        return userMapper.delete(uid) > 0;
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "user", key = "#user.uid"), // 更新指定用户缓存
            @CacheEvict(value = {"users", "userPages"}, allEntries = true) // 清空用户列表和分页缓存
    })
    public boolean updateUser(User user) {
        return userMapper.update(user) > 0;
    }

    @Override
    @Cacheable(value = "users", key = "'all_users'") // 缓存所有用户查询
    public List<User> getUsers() {
        return userMapper.findALL();
    }

    @Override
    // 分页查询通常不缓存，因为参数组合太多，但这里简单实现
    @Cacheable(value = "userPages", key = "#currentPage + '_' + #size")
    public Map<String, Object> getUserPage(int currentPage, int size) {
        int start = (currentPage - 1) * size;
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("total", userMapper.findALL().size());
        resultMap.put("records", userMapper.findByPage(start, size));
        return resultMap;
    }

    @Override
    // 登录方法通常不缓存，因为涉及安全验证，需要实时查询
    public User login(String loginName, String password) {
        return userMapper.chechUser(loginName, password);
    }


    public User selectById(int uid) {
        return null;
    }

    @Override
    @CacheEvict(value = {"users", "userPages"}, allEntries = true) // 注册时清空相关缓存
    public boolean register(User user) {
        User existingUser = userMapper.checkUserExists(user.getLoginName());
        if (existingUser != null) {
            return false;
        }

        int maxId = 0;
        List<User> users = userMapper.findALL();
        for (User u : users) {
            if (u.getUid() > maxId) {
                maxId = u.getUid();
            }
        }
        user.setUid(maxId + 1);

        if (user.getUserName() == null || user.getUserName().trim().isEmpty()) {
            user.setUserName("用户" + (int)(Math.random() * 900000 + 100000));
        }

        return userMapper.insert(user) > 0;
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "user", key = "#uid"), // 更新地址时清除单个用户缓存
            @CacheEvict(value = {"users", "userPages"}, allEntries = true) // 清空用户列表和分页缓存
    })
    public boolean updateUserAddress(int uid, String userAddress) {
        return userMapper.updateUserAddress(uid, userAddress) > 0;
    }

    // 添加一个根据ID查询用户的方法，并添加缓存
    @Cacheable(value = "user", key = "#uid")
    public User getUserById(int uid) {
        return userMapper.selectById(uid); // 假设UserMapper中有selectById方法
    }
}