package edu.sufe.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import edu.sufe.dao.UserDaoImpl;
import edu.sufe.bean.UserBean;

import java.util.ArrayList;
import java.util.List;

@RestController
@Tag(name="MYSQL测试接口",description = "用来测试数据库的接口")
public class MySQLController {

    @Autowired
    private UserDaoImpl userDaoImpl;

    /**接口：/all
     * 查询数据库中所有的用户名密码
     * @return 数据库密码
     */
    @RequestMapping(value = "/all",method = RequestMethod.GET)
    @Operation(summary = "查询数据库中所有的用户名密码")
    public String findAll(){
        List<UserBean> list = userDaoImpl.findAll();
        List<String> res=new ArrayList<>();
        for (UserBean user : list) {
            System.out.println(user.getUsername()+" "+user.getPassword());
            res.add(user.getUsername()+" "+user.getPassword());
        }

        return "查询所有用户名和密码\n"+res;
    }

    @RequestMapping(value = "add",method = RequestMethod.GET)
    public String add(UserBean user){//@ModelAttribute("user") User user
        user.setUsername("海龟");
        user.setPassword("21");
        System.out.println(user.getUsername()+"接收参数.....");
        boolean flag = userDaoImpl.addUser(user);
        System.out.println("......"+flag+".....");
        return "添加";
    }

    @RequestMapping(value = "/del",method = RequestMethod.GET)
    public String deleteByUser(String name){
        name = "海龟";
        boolean flag = userDaoImpl.deleteByUserName(name);
        System.out.println(flag);
        return "根据name删除";
    }

    @RequestMapping(value = "/update",method = RequestMethod.GET)
    public String update(String name,String password){
        //指定名字
        name = "wangxingzi";
        //要修改的age
        password = "13";
        System.out.println(userDaoImpl.updateByUserName(name,password));
        return "修改数据";
    }

}
