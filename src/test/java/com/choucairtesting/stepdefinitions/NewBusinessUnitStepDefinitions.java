package com.choucairtesting.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;

import static com.choucairtesting.tasks.CreateNewBusinessUnitTask.createNewBusinessUnit;
import static com.choucairtesting.tasks.NavigateToBusinessUnitMenuTask.navigateBusinessUnit;
import static com.choucairtesting.userinterface.BusinessUnitPage.UNIT_BUSINESS_NAME_VALIDATOR;
import static com.choucairtesting.userinterface.MeetingsInsideMenuPage.MEETING_BY_NAME_VALIDATOR;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class NewBusinessUnitStepDefinitions {

    @When("i navigate to business unit")
    public void iNavigateToBusinessUnit() {

        OnStage.theActorInTheSpotlight().attemptsTo(
                navigateBusinessUnit()
                //createNewBusinessUnit()

        );

    }
    @When("create a new apply changes business unit")
    public void createANewApplyChangesBusinessUnit() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                createNewBusinessUnit()

        );


    }
    @Then("i see created business unit confirmation")
    public void iSeeCreatedBusinessUnitConfirmation() {

        String unitBusinessName = OnStage.theActorInTheSpotlight().recall("unitBusinessName");
        System.out.println(unitBusinessName);

        OnStage.theActorInTheSpotlight().attemptsTo(
                Scroll.to(UNIT_BUSINESS_NAME_VALIDATOR(unitBusinessName))
        );


        OnStage.theActorInTheSpotlight().should(

                seeThat(
                        actor->UNIT_BUSINESS_NAME_VALIDATOR(unitBusinessName).resolveFor(actor).getText(),
                        equalTo(unitBusinessName)

                        ));


/*
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(UNIT_BUSINESS_NAME_VALIDATOR(unitBusinessName)).isDisplayed()
        );
*/

    }
}
