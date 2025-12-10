package com.tutorialsninja.demo.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "src/test/resources/features", //content path
        glue = "com/tutorialsninja/demo/steps",   //source path
        plugin = {"html:target/cucumber-reports/cucumber.html",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},//For reporting
        tags = "@regression"


)
public class RegressionRunCukeTest extends AbstractTestNGCucumberTests {


}