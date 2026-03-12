package com.smirti.MavenProject.utilities;
import com.smirti.MavenProject.dao.UserDAO;
import com.smirti.MavenProject.model.UserDetail;
import com.smirti.MavenProject.utilities.DBconfig;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class UserReconds {

    static Scanner sc = new Scanner(System.in);

    public static void main(String ars[]) throws SQLException, ClassNotFoundException {

        DBconfig.initializedDatabase();
        UserDAO dao = new UserDAO();

        while(true){
            System.out.println("---User Menu---");
            System.out.println("1. View All Users");
            System.out.println("2, Add an User");
            System.out.println("3. Update User Name and Address");
            System.out.println("4. Delete User");
            System.out.println("5. Exist");
            System.out.println("choose:");

            String choice = sc.nextLine().trim();

            switch (choice){
                case "1":
                    ArrayList<UserDetail> users = dao.getAllUsers();
                    if(users==null){
                        System.out.println("Error retrieving users.");

                    } else if (users.isEmpty()) {
                        System.out.println("No users found");

                    }else{
                        for(UserDetail us : users)
                            System.out.println(us.getId()+". "+ us.getName()+", "+ us.getAddress());
                    }
                    break;

                case "2":
                    System.out.println("Name: ");
                    String name = sc.nextLine();
                    System.out.println("Address: ");
                    String address =sc.nextLine();
                    System.out.println(dao.addUser(new UserDetail(0,name,address)));
                    break;

                case "3":
                    System.out.println("User ID to update: ");
                    int updateId = Integer.parseInt( sc.nextLine().trim());
                    System.out.println("New Name: ");
                    String newName = sc.nextLine();
                    System.out.println("New Address: ");
                    String newAddress = sc.nextLine();
                    System.out.println(dao.updateUserInfo(updateId, newName, newAddress) ? "Updated." : "Update failed.");
                    break;
                case "4":
                    System.out.println("User Id to delete: ");
                    int deletId = Integer.parseInt(sc.nextLine().trim());
                    System.out.println(dao.deleteUserInfo(deletId) ? "Deleted." : "Deleted failed.");
                    break;

                case "5":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice");



            }
        }



    }
}
