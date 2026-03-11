package dandyterminal;

import java.util.Random;

public interface Encounter {
    void run(Toon active, TurnContext ctx, Random rng);
}
