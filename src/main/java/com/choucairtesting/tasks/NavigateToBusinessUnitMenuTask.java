package com.choucairtesting.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static com.choucairtesting.userinterface.HomePage.BUSINESS_UNIT_MENU_SELECTOR;
import static com.choucairtesting.userinterface.HomePage.MEETING_MENU_SELECTOR;

public class NavigateToBusinessUnitMenuTask implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(MEETING_MENU_SELECTOR),
                Click.on(BUSINESS_UNIT_MENU_SELECTOR)


        );

    }
    public static NavigateToBusinessUnitMenuTask navigateBusinessUnit(){
        return new NavigateToBusinessUnitMenuTask();
    }
}
