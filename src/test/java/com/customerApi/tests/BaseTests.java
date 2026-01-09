package com.customerApi.tests;

import org.testng.annotations.BeforeClass;

import utilities.TokenManager;

public class BaseTests {
    protected String token;
    @BeforeClass
    public void getToken() {
        token = TokenManager.fetchToken();
        System.out.println("Token: " + token);
    }
}


