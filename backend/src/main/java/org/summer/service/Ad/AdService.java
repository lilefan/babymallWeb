package org.summer.service.Ad;

import org.summer.entity.User;

import java.util.List;
import java.util.Map;

public interface AdService {
    public boolean addUser(User us);

    public boolean deleteUser(int uid);

    public boolean updateUser(User us);

    public List<User> getUsers();

    public Map<String,Object> getUserPage(int currentPage, int size);

    public boolean adminLogin(String adName, String adLoginName, String adPassword);

    //currentPage指的是当前页码，size指的是每页显示的记录数。

}
