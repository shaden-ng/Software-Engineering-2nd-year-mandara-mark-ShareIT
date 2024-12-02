package be.kdg.se2.shareit.controller;

import org.junit.jupiter.api.Test;
import org.junit.platform.suite.api.*;

import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("be.kdg.se2.shareit.controller")
//@SelectClasspathResource("be.kdg.se2.shareit.controller") // if feature file not class path
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "summary")
//@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "be.kdg.se2.shareit.controller") // if step definition not in same package
class RunCucumberTest {

    @Test
    void contextLoads() {

    }
}
