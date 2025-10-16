package com.choucairtesting.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static com.choucairtesting.userinterface.HomePage.MEETINGS_INSIDE_MENU_SELECTOR;


public class NavigateToMeetingsMenuTask implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(MEETINGS_INSIDE_MENU_SELECTOR)


        );
    }

    public static NavigateToMeetingsMenuTask navigateToMeetingsMenu(){
        return new NavigateToMeetingsMenuTask();
    }
}