package cloud.cholewa.light.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

//The values are wire contract: the callers send them as the source parameter (the dashboard, safety-service,
//sauna-service) and the state and the log of the runs keep them as text
class CommandSourceTest {

    @Test
    void should_keep_the_names_of_the_sources() {
        assertThat(Arrays.stream(CommandSource.values()).map(CommandSource::value))
            .containsExactly("dashboard", "rule", "empty-house", "safety", "sauna");
    }

    //sauna-service colours the lights of the sauna (HAS-604)
    @Test
    void should_read_the_source_of_sauna_service() {
        assertThat(CommandSource.ofParameter("sauna")).contains(CommandSource.SAUNA);
    }

    @ParameterizedTest
    @ValueSource(strings = {"rule", "empty-house", "sauna"})
    void should_take_the_rules_the_empty_house_and_sauna_service_for_automatic(final String source) {
        assertThat(CommandSource.automatic(source)).isTrue();
    }

    //safety-service at a fire alarm is held like a person's change (HAS-465)
    @ParameterizedTest
    @ValueSource(strings = {"dashboard", "safety", "external", "shelly", "loopback"})
    void should_take_every_other_source_for_a_person(final String source) {
        assertThat(CommandSource.automatic(source)).isFalse();
    }

    @Test
    void should_take_no_source_for_no_automatic_one() {
        assertThat(CommandSource.automatic(null)).isFalse();
    }
}
