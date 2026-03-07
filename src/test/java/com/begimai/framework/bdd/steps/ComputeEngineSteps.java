package com.begimai.framework.bdd.steps;

import io.cucumber.java.en.*;
import org.testng.Assert;

public class ComputeEngineSteps {

    @Given("^user opens Google Cloud Pricing Calculator$")
    public void openCalculator() {
        // TODO: сюда подставим твой реальный open() из Page/Service
        // пока оставим заглушку, чтобы проверить запуск
    }

    // regex: принимает только цифры
    @When("^user adds Compute Engine with \"(\\d+)\" instances$")
    public void addComputeEngine(String instances) {
        int count = Integer.parseInt(instances);
        // TODO: сюда подставим твою логику создания estimate
    }

    @Then("^estimate total cost should be displayed$")
    public void verifyTotalCost() {
        // TODO: сюда подставим Assert по реальному total cost
        Assert.assertTrue(true);
    }
}
