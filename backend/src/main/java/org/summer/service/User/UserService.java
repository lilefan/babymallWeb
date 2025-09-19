package org.summer.service.User;

import org.summer.entity.User;

import java.util.List;
import java.util.Map;

public interface UserService {
    public boolean addUser(User user);
    public boolean deleteUser(int uid);
    public boolean updateUser(User user);
    public List<User> getUsers();
    public Map<String,Object> getUserPage(int currentPage, int size);//currentPage:当前页码  size:每页显示的记录数
    public User login(String loginName,String password);
    public boolean register(User user);
    public boolean updateUserAddress(int uid, String userAddress);
    User getUserById(int uid);
}

