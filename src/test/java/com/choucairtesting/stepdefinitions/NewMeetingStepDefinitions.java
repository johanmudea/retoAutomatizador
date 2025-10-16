package com.choucairtesting.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static com.choucairtesting.questions.TheMeetingIsVisibleQuestion.forMeetingName;
import static com.choucairtesting.tasks.CreateNewBusinessUnitTask.createNewBusinessUnit;
import static com.choucairtesting.tasks.CreateNewMeetingTask.createNewMeetingTask;
import static com.choucairtesting.tasks.LoginTask.loginTask;
import static com.choucairtesting.tasks.NavigateToBusinessUnitMenuTask.navigateBusinessUnit;
import static com.choucairtesting.tasks.NavigateToMeetingsMenuTask.navigateToMeetingsMenu;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class NewMeetingStepDefinitions {

    @Before
    public void initialConfigurationDektop() {
        OnStage.setTheStage(new OnlineCast());
    }


    @Given("i enter to demo serenity page")
    public void iEnterToDemoSerenityPage() {
        OnStage.theActorCalled("Customer").wasAbleTo(
                Open.url("https://demo.serenity.is/"),
                loginTask()

        );

    }
    @When("i create a bussines unit")
    public void iCreateABussinesUnit() {

        OnStage.theActorInTheSpotlight().attemptsTo(
                navigateBusinessUnit(),
                createNewBusinessUnit()

        );



    }
    @When("create a new meeting to the new bussines unit")
    public void createANewMeetingToTheNewBussinesUnit() {

        String unitBusinessName = OnStage.theActorInTheSpotlight().recall("unitBusinessName");
        System.out.println(unitBusinessName);

        OnStage.theActorInTheSpotlight().attemptsTo(
                navigateToMeetingsMenu(),
                createNewMeetingTask()

        );

    }
    @Then("i see created meeting")
    public void iSeeCreatedMeeting() {

        String meetingValidationName = OnStage.theActorInTheSpotlight().recall("meetingValidationName");
        System.out.println(meetingValidationName);

        OnStage.theActorInTheSpotlight().should(
                seeThat(forMeetingName(meetingValidationName)));




/*        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(MEETING_BY_NAME_VALIDATOR(meetingValidationName)).isDisplayed()////
        );*/
    }
}
