package com.Humano.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/DatosBasicos.feature",
        glue = "com.Humano",
        plugin = {"pretty"},
        tags = ""
)
public class DatosBasicosRunner {
}
