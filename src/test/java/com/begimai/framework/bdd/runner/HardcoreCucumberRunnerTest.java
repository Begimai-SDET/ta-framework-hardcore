package com.begimai.framework.bdd.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "com.begimai.framework.bdd.steps",
                "com.begimai.framework.bdd.hooks"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber-report.json"
        },
        monochrome = true
)
public class HardcoreCucumberRunnerTest extends AbstractTestNGCucumberTests {
}

