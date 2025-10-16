package com.choucairtesting.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.actors.OnStage;
import org.openqa.selenium.Keys;

import static com.choucairtesting.userinterface.MeetingsInsideMenuPage.*;
import static java.lang.System.currentTimeMillis;

public class CreateNewMeetingTask implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        String meetingValidationName = "Meeting_name_"+ currentTimeMillis();
        String unitBusinessName = OnStage.theActorInTheSpotlight().recall("unitBusinessName");


        actor.attemptsTo(

                Click.on(ADD_NEW_MEETING_BUTTON),

                Clear.field(ADD_MEETING_NAME),
                Enter.theValue(meetingValidationName).into(ADD_MEETING_NAME),
                //Click.on(ADD_MEETING_TYPE_DROP),
                Enter.theValue(String.valueOf(currentTimeMillis())).into(ADD_MEETING_NUMBER),

                Scroll.to(LOCATION_SELECTOR),
                Click.on(LOCATION_SELECTOR),
                Click.on(ON_SITE_LOCATION_SELECTOR),

                Scroll.to(UNIT_SELECTOR),
                Click.on(UNIT_SELECTOR),
                Click.on(UNIT_BUSINESS_VALIDATOR(unitBusinessName)),

                Scroll.to(ORGANIZED_BY_SELECTOR),
                Click.on(ORGANIZED_BY_SELECTOR),
                Click.on(NAME_ORGANIZED_BY_SELECTOR),

                Scroll.to(REPORTER_SELECTOR),
                Click.on(REPORTER_SELECTOR),
                Click.on(REPORTER_NAME_SELECTOR),

                Scroll.to(ATTENDED_LIST_SELECTOR),
                Click.on(ATTENDED_LIST_SELECTOR),
                Click.on(ATTENDE_LIST_NAME_SELECTOR),

                Click.on(START_DATE_SET_TO_NOW_BUTTON),
                Click.on(END_DATE_BUTTON),
                Click.on(NEXT_DATE_BUTTON),
                Click.on(DAY_DATE_OPTION),
                Hit.the(Keys.ENTER).into(DAY_DATE_OPTION),

                Scroll.to(SAVE_BUTTON_SELECTOR),
                Click.on(SAVE_BUTTON_SELECTOR)

                );

        actor.remember("meetingValidationName",meetingValidationName);

    }

    public static CreateNewMeetingTask createNewMeetingTask( ){
        return new CreateNewMeetingTask();
    }
}
