package org.summer.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.summer.entity.User;

import java.util.List;

@Mapper
public interface UserMapper {
    public int insert(User user);//增
    public int delete(int uid);//删
    public int update(User user);//改
    public List<User> findALL();//查询所有
    public List<User> findByPage(int start, int size);//分页查询
    //登录方法
    public User chechUser(String loginName, String password);
    //检查用户是否存在
    public User checkUserExists(String loginName);
    
    // 更新用户地址方法
    public int updateUserAddress(@Param("uid") int uid, @Param("userAddress") String userAddress);

    User selectById(int uid);


}
