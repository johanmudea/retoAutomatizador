package com.choucairtesting.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static com.choucairtesting.userinterface.BusinessUnitPage.*;
import static java.lang.System.currentTimeMillis;

public class CreateNewBusinessUnitTask implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        String unitBusinessName =  currentTimeMillis()+"_unitBusinessName";


        actor.attemptsTo(
                Click.on(ADD_NEW_BUSINESS_UNIT_SELECTOR),
                Clear.field(NAME_FIELD_SELECTOR),
                Enter.theValue(unitBusinessName).into(NAME_FIELD_SELECTOR),
                //Click.on(PARENT_UNIT_SELECTOR),
                //Click.on(INPUT_PARENT_UNIT_SELECTOR),
                Click.on(SAVE_BUTTON_SELECTOR)

        );
        actor.remember("unitBusinessName",unitBusinessName);


    }

    public static CreateNewBusinessUnitTask createNewBusinessUnit(){
        return new CreateNewBusinessUnitTask();
    }
}
