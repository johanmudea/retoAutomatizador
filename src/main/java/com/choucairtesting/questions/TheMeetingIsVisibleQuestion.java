package com.choucairtesting.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.choucairtesting.userinterface.MeetingsInsideMenuPage.MEETING_BY_NAME_VALIDATOR;

public class TheMeetingIsVisibleQuestion implements Question<Boolean> {

    private final String meetingName;

    public TheMeetingIsVisibleQuestion(String meetingName){
        this.meetingName= meetingName;
    }

    public static TheMeetingIsVisibleQuestion forMeetingName(String meetingName){
        return new TheMeetingIsVisibleQuestion(meetingName);
    }





    @Override
    public Boolean answeredBy(Actor actor) {
        return MEETING_BY_NAME_VALIDATOR(meetingName).resolveFor(actor).isVisible();
    }
}
