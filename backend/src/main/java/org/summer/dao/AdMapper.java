package org.summer.dao;


import org.apache.ibatis.annotations.Mapper;
import org.summer.entity.User;

import java.util.List;
@Mapper
public interface AdMapper {
//管理员可对用户的信息进行增删改查，管理员可查看所有用户的订单
    public int insert(User user);
    public int delete(int id);
    public int update(User user);
    public List<User> findAll();
    public List<User> findByPage(int start, int size);//分页查询
    public int checkAdminLogin(String adName, String adLoginName, String adPassword);

    User selectById(int uid);
}
