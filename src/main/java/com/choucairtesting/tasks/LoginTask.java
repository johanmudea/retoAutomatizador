package com.choucairtesting.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.EnterValue;

import static com.choucairtesting.userinterface.LoginPage.*;

public class LoginTask implements Task {


    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Clear.field(USERNAME_INPUT),
                Enter.theValue("admin").into(USERNAME_INPUT),
                Clear.field(PASSWORD_INPUT),
                Enter.theValue("serenity").into(PASSWORD_INPUT),
                Click.on(BUTTON_INPUT)
        );

    }
    public static LoginTask loginTask(){
        return new LoginTask();
    }
}
