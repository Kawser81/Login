package com.postgresql.login.service;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    public void getUserByUsername(String username) {

        System.out.println("getUserByUsername");
    }

    public void getUserByEmail(String email){
        System.out.println("getUserByEmail");
    }

    private void testFunction(){
        System.out.println("testFunction");
    }
}

