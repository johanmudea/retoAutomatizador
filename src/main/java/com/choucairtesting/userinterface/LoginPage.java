package com.choucairtesting.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final Target USERNAME_INPUT = Target.the("Username input")
            .located(By.id("LoginPanel0_Username"));

    public static final Target PASSWORD_INPUT = Target.the("Password input")
            .located(By.id("LoginPanel0_Password"));

    public static final Target BUTTON_INPUT = Target.the("button input")
            .located(By.id("LoginPanel0_LoginButton"));
}
