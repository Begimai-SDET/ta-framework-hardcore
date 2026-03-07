package com.begimai.framework.bdd.hooks;

import com.begimai.framework.core.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setUp() {
        DriverManager.initDriver("chrome");
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
