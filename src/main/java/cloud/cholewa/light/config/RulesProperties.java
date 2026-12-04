package cloud.cholewa.light.config;

import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.time.DurationMax;
import org.hibernate.validator.constraints.time.DurationMin;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.convert.DurationUnit;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;
import java.time.temporal.ChronoUnit;

/**
 * The rules engine (HAS-262).
 *
 * @param retryFailedAfter how long a command of the rules that failed in the driver holds its light against the
 *                         pass of every minute (HAS-583); a fresh motion releases it at once. A bare number is
 *                         minutes. A dead device must not be commanded every minute, a timed-out one must not
 *                         be left alone until somebody switches it
 */
@Validated
@ConfigurationProperties(prefix = "light.rules")
public record RulesProperties(
    @NotNull @DurationMin(minutes = 1) @DurationMax(minutes = 60) @DurationUnit(ChronoUnit.MINUTES)
    Duration retryFailedAfter
) {
}
