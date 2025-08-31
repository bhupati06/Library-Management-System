package org.example;

import org.example.login.LoginService;

import java.sql.SQLException;

public class LibraryManagementSystem {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        System.out.println("***** Welcome To The Collage Library! *****");
        System.out.println("Please do login first for accessing menu ");

        LoginService loginService = new LoginService();
        loginService.doLogin();
    }
}
