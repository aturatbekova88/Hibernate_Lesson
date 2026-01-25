package org.example;

import org.example.service.UserService;
import org.example.service.serviceImpl.UserServiceImpl;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        UserService userService = new UserServiceImpl();

//        userService.createUsersTable();

        userService.saveUser("Aibek", "Asanov", (byte) 25);
        userService.saveUser("Aigerim", "Kubatova", (byte)22);
        userService.saveUser("Nurlan", "Isakov", (byte)30);
        userService.saveUser("Dana", "Ermekova",(byte)28);

//        userService.getAllUsers().forEach(System.out::println);

//        userService.cleanUsersTable();
//        userService.dropUsersTable();
    }
}
