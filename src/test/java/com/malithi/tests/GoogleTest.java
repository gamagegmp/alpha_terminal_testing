package com.malithi.tests;

import com.malithi.base.BaseTest;
import com.malithi.driver.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleTest extends BaseTest {

    @Test
    public void openGoogle() {

        DriverFactory.getDriver().get("https://www.google.com");

        String title = DriverFactory.getDriver().getTitle();

        Assert.assertTrue(title.contains("Google"));

    }
}
