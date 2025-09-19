package org.summer.service.Ad;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.dynamic.datasource.annotation.Master;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.summer.dao.AdMapper;
import org.summer.entity.Ad;
import org.summer.entity.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Service //业务层
public class AdServiceImpl implements AdService {

    @Autowired //自动注入
    private AdMapper adMapper; //dao层接口

    @Override
//    @Master
    @DS("master")
    public boolean addUser(User us) {

        return adMapper.insert(us) > 0;
    }

    @Override
    @DS("master")
    public boolean deleteUser(int uid) {

        return adMapper.delete(uid) >0;
    }

    @Override
    @DS("master")
    public boolean updateUser(User us) {

        return adMapper.update(us) >0;
    }

    @Override
    @DS("slave")
    public List<User> getUsers() {

        return adMapper.findAll(); //调用dao层的方法
    }

    @Override
    @DS("slave")
    public Map<String, Object> getUserPage(int currentPage, int size) {

        //计算分页起始行的索引start
        int start = (currentPage-1)*size;
        //创建Map对象用于存储分页查询的结果
        Map<String,Object> resultMap = new HashMap<>();
        resultMap.put("total",adMapper.findAll().size());
        resultMap.put("rows",adMapper.findByPage(start,size));
        return resultMap;
    }

    @Override
    public boolean adminLogin(String adName, String adLoginName, String adPassword) {

        return adMapper.checkAdminLogin(adName, adLoginName, adPassword) > 0;
    }
}