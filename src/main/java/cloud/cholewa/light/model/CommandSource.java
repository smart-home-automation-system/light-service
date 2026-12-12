package cloud.cholewa.light.model;

import java.util.Arrays;
import java.util.Optional;
import java.util.Set;

/**
 * Who asked for a command, by the value of the {@code source} parameter: a person on the dashboard,
 * a rule of a room, the empty house, safety-service at a fire alarm (HAS-465) or sauna-service colouring
 * the lights of the sauna by its cabin (HAS-604). Written to the log of every command and to the state of
 * the light. {@code rule}, {@code empty-house} and {@code sauna} are automatic: their change starts no
 * manual hold and the empty house may act against it. Every other source - {@code safety} among them - is
 * held like a person's change (the manual hold of the room rule) and the empty house never acts against it.
 */
public enum CommandSource {
    DASHBOARD("dashboard"), RULE("rule"), EMPTY_HOUSE("empty-house"), SAFETY("safety"), SAUNA("sauna");

    private static final Set<String> AUTOMATIC = Set.of(RULE.value, EMPTY_HOUSE.value, SAUNA.value);

    private final String value;

    CommandSource(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    public static Optional<CommandSource> ofParameter(final String parameter) {
        return Arrays.stream(values()).filter(source -> source.value.equals(parameter)).findFirst();
    }

    /** Whether the source of a state - any word, a device's included - is an automatic one, not a person's. */
    public static boolean automatic(final String source) {
        return source != null && AUTOMATIC.contains(source);
    }
}
