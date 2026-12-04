package cloud.cholewa.light.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.ConfigDataApplicationContextInitializer;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.StandardEnvironment;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

//application.yaml as the profiles read it (HAS-583)
class RulesPropertiesTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
        .withInitializer(context -> context.getEnvironment().getPropertySources()
            .remove(StandardEnvironment.SYSTEM_ENVIRONMENT_PROPERTY_SOURCE_NAME))
        .withInitializer(new ConfigDataApplicationContextInitializer())
        .withUserConfiguration(Properties.class);

    @Test
    void should_retry_a_failed_command_after_five_minutes() {
        contextRunner
            .withPropertyValues("spring.profiles.active=home")
            .run(context -> assertThat(context.getBean(RulesProperties.class).retryFailedAfter())
                .isEqualTo(Duration.ofMinutes(5)));
    }

    //without the unit a bare number would bind as milliseconds: a dead device commanded at every pass
    @Test
    void should_read_a_bare_number_as_minutes() {
        contextRunner
            .withPropertyValues("spring.profiles.active=home", "light.rules.retry-failed-after=2")
            .run(context -> assertThat(context.getBean(RulesProperties.class).retryFailedAfter())
                .isEqualTo(Duration.ofMinutes(2)));
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "light.rules.retry-failed-after=0",
        "light.rules.retry-failed-after=PT59S",
        "light.rules.retry-failed-after=PT61M",
        "light.rules.retry-failed-after="
    })
    void should_not_start_with_a_value_out_of_its_range(final String value) {
        contextRunner
            .withPropertyValues("spring.profiles.active=home", value)
            .run(context -> assertThat(context).hasFailed());
    }

    @Configuration
    @EnableConfigurationProperties(RulesProperties.class)
    static class Properties {
    }
}
