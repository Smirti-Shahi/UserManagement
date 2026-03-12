package com.smirti.MavenProject.dao;

import com.smirti.MavenProject.dao.interfaces.UserInterface;

import com.smirti.MavenProject.model.UserDetail;
import com.smirti.MavenProject.utilities.DBconfig;

import javax.xml.transform.Result;
import java.sql.*;
import java.util.ArrayList;

public class UserDAO implements UserInterface {

    private Connection connection;
    private boolean connectionError;

    public UserDAO() throws SQLException, ClassNotFoundException {
        try {
            this.connection = DBconfig.getDbConnection();
            this.connectionError = false;
        } catch (SQLException e) {
            this.connectionError = true;
            System.out.println("Connection failed: "+e.getMessage());
        }

    }


    @Override
    public ArrayList<UserDetail> getAllUsers() {
        if (this.connectionError) {
            return null;
        } else {
            ArrayList<UserDetail> users = new ArrayList<>();

            try {
                try (
                        Statement stmt = this.connection.createStatement();
                        ResultSet rs = stmt.executeQuery("select * from userInfo");
                ) {
                    while (rs.next()) {
                        users.add(new UserDetail(rs.getInt("id"), rs.getString("name"), rs.getString("address")));
                    }
                }
                return users;

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                return null;
            }

        }
    }



    @Override
    public boolean addUser(UserDetail user) {

        if(this.connectionError){
            return false;
        }else{
            try{
                boolean var3;
                 try(PreparedStatement ps = this.connection.prepareStatement("Insert into userInfo(name, address) values(?, ?)")){
//                     ps.setInt(1, user.getId());
                     ps.setString(1, user.getName());
                     ps.setString(2, user.getAddress());
                     var3 =ps.executeUpdate() >0;
                 }
                 return var3;
             } catch (Exception e) {
                System.out.println("error: "+e.getMessage());
                return false;
            }


        }
    }

    @Override
    public boolean updateUserInfo(int id, String name,String address) {
        if(this.connectionError){
            return false;
        }else{
            try{
                boolean var4;
                try(PreparedStatement ps = this.connection.prepareStatement("UPDATE userInfo SET name=?, address=? WHERE id =? ")){
                    ps.setString(1,name);
                    ps.setString(2,address);
                    ps.setInt(3,id);
                    return ps.executeUpdate()>0;



                }

            } catch (Exception e) {
                System.out.println("Error: " +e.getMessage());
                return false;
            }

        }
    }

    @Override
    public boolean deleteUserInfo(int id) {
        if(this.connectionError){
            return false;
        }else{
            try {
                boolean var3;
               try( PreparedStatement ps = this.connection.prepareStatement("DELETE FROM userInfo where id=?")){
                   ps.setInt(1,id);
                   var3= ps.executeUpdate()>0;

               }
               return var3;
            } catch (SQLException e) {
                System.out.println("error "+ e.getMessage());
                return false;

            }
        }
    }}
