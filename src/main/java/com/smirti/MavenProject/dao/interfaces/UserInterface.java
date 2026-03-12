package com.smirti.MavenProject.dao.interfaces;
import com.smirti.MavenProject.model.UserDetail;
import java.util.ArrayList;


public interface UserInterface {

    public ArrayList<UserDetail> getAllUsers();


    public boolean addUser(UserDetail user);

    public boolean updateUserInfo(int id, String name, String address);

    public boolean deleteUserInfo(int id);
}
