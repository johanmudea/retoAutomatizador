package com.choucairtesting.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HomePage {

    public static final Target MENU_HEADER_SELECTOR = Target.the("MENU_HEADER_SELECTOR")
            .located(By.xpath("//*[@id=\"s-sidebar-toggler\"]/i"));

    public static final Target MEETING_MENU_SELECTOR = Target.the("MEETING_MENU_SELECTOR")
            .located(By.xpath("//*[@id=\"nav_menu1_3\"]/li[1]/a/span"));

    public static final Target MEETINGS_INSIDE_MENU_SELECTOR = Target.the("MEETINGS_INSIDE_MENU_SELECTOR")
            .located(By.xpath("//*[@id=\"nav_menu1_3_1\"]/li[1]/a/span"));

    public static final Target BUSINESS_UNIT_MENU_SELECTOR = Target.the("BUSINESS_UNIT_MENU_SELECTOR")
            .located(By.xpath("//*[@id=\"nav_menu1_3_1\"]/li[2]/a/span"));

}
