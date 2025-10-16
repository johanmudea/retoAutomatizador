package com.choucairtesting.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MeetingsInsideMenuPage {

    public static final Target ADD_NEW_MEETING_BUTTON = Target.the("ADD_NEW_MEETING_BUTTON")
            .located(By.xpath("//*[@id=\"GridDiv\"]/div[2]/div[2]/div[1]/span"));

    public static final Target ADD_MEETING_NAME = Target.the("ADD_MEETING_NAME")
            .located(By.id("Serenity_Pro_Meeting_MeetingDialog10_MeetingName"));



    public static final Target ADD_MEETING_TYPE_DROP = Target.the("ADD_MEETING_TYPE_DROP")
            .located(By.id("select2-chosen-6"));
    public static final Target ADD_MEETING_TYPE_OPTION = Target.the("ADD_MEETING_TYPE_OPTION")
            .located(By.id(""));

    public static final Target ADD_MEETING_NUMBER = Target.the("ADD_MEETING_NUMBER")
            .located(By.id("Serenity_Pro_Meeting_MeetingDialog10_MeetingNumber"));


    public static final Target START_DATE_SET_TO_NOW_BUTTON = Target.the("START_DATE_SET_TO_NOW_BUTTON")
            .located(By.xpath("//*[@id=\"Serenity_Pro_Meeting_MeetingDialog10_PropertyGrid\"]/div/div/div[4]/i/b"));

    public static final Target END_DATE_BUTTON = Target.the("END_DATE_BUTTON")
            .located(By.xpath("//*[@id=\"Serenity_Pro_Meeting_MeetingDialog10_PropertyGrid\"]/div/div/div[5]/button"));
    public static final Target NEXT_DATE_BUTTON = Target.the("NEXT_DATE_BUTTON")
            .located(By.xpath("//*[@id=\"s-Page\"]/div[3]/div[1]/span[2]"));
    public static final Target DAY_DATE_OPTION = Target.the("DAY_DATE_OPTION")
            .located(By.xpath("(//*[@class = 'flatpickr-day'][25])[2]"));


    public static final Target LOCATION_SELECTOR = Target.the("LOCATION_SELECTOR")
            .located(By.id("select2-chosen-7"));
    public static final Target ON_SITE_LOCATION_SELECTOR = Target.the("LOCATION_SELECTOR")
            .located(By.xpath("//*[@class=\"select2-result-label\" and contains(text(),'On Site')]"));

    public static final Target UNIT_SELECTOR = Target.the("UNIT_SELECTOR")
            .located(By.id("select2-chosen-8"));
    public static final Target UNIT_BUSINESS_SELECTOR = Target.the("UNIT_BUSINESS_SELECTOR")
            .located(By.xpath("//*[@class=\"select2-result-label\" and contains(text(),'Administration')]"));

    public static final Target ORGANIZED_BY_SELECTOR = Target.the("ORGANIZED_BY_SELECTOR")
            .located(By.id("select2-chosen-9"));
    public static final Target NAME_ORGANIZED_BY_SELECTOR = Target.the("NAME_ORGANIZED_BY_SELECTOR")
            .located(By.xpath("//*[@class=\"select2-result-label\" and contains(text(),'Adam Edwards')]"));

    public static final Target REPORTER_SELECTOR = Target.the("REPORTER_SELECTOR")
            .located(By.id("select2-chosen-10"));
    public static final Target REPORTER_NAME_SELECTOR = Target.the("REPORTER_NAME_SELECTOR")
            .located(By.xpath("//*[@class=\"select2-result-label\" and contains(text(),'Adam Edwards')]"));


    public static final Target ATTENDED_LIST_SELECTOR = Target.the("ATTENDED_LIST_SELECTOR")
            .located(By.id("select2-chosen-12"));
    public static final Target ATTENDE_LIST_NAME_SELECTOR = Target.the("ATTENDE_LIST_NAME_SELECTOR")
            .located(By.xpath("//*[@class=\"select2-result-label\" and contains(text(),'Adam Edwards')]"));






    public static final Target SAVE_BUTTON_SELECTOR = Target.the("SAVE_BUTTON_SELECTOR")
            .located(By.xpath("//*[@id=\"Serenity_Pro_Meeting_MeetingDialog10_Toolbar\"]/div/div[1]"));


    public static Target UNIT_BUSINESS_VALIDATOR(String text){
        return Target.the("meeting con nombre"+text)
                .located(By.xpath("//*[@class=\"select2-result-label\" and contains(text(),'"+text+"')]"));
    }

    public static Target MEETING_BY_NAME_VALIDATOR(String name){
        return Target.the("meeting con nombre"+name)
                .located(By.xpath("//a[@class='s-EditLink s-Pro-Meeting-MeetingLink' and text()='"+name+"']"));
    }



}


