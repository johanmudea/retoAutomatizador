package com.choucairtesting.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BusinessUnitPage {

    public static final Target ADD_NEW_BUSINESS_UNIT_SELECTOR = Target.the("ADD_NEW_BUSINESS_UNIT_SELECTOR")
            .located(By.xpath("//i[@class=\"fa fa-plus-circle text-green\"]"));

    public static final Target NAME_FIELD_SELECTOR = Target.the("NAME_FIELD_SELECTOR")
            .located(By.id("Serenity_Pro_Meeting_BusinessUnitDialog3_Name"));

    public static final Target PARENT_UNIT_SELECTOR = Target.the("PARENT_UNIT_SELECTOR")
            .located(By.id("select2-chosen-1"));

    public static final Target INPUT_PARENT_UNIT_SELECTOR = Target.the("INPUT_PARENT_UNIT_SELECTOR")
            .located(By.xpath("(//*[@class='select2-result-label' ])[1]"));



    public static final Target SAVE_BUTTON_SELECTOR = Target.the("SAVE_BUTTON_SELECTOR")
            .located(By.xpath("//*[@id=\"Serenity_Pro_Meeting_BusinessUnitDialog3_Toolbar\"]/div/div[1]/span/i"));

    public static Target UNIT_BUSINESS_NAME_VALIDATOR(String name){
        return Target.the("business unit con nombre "+name)
                .located(By.xpath("//a[@class='s-EditLink s-Pro-Meeting-BusinessUnitLink' and text()='"+name+"']"));
    }



}
