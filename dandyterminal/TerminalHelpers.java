package dandyterminal;

public final class TerminalHelpers {
    private TerminalHelpers() {}

    public static void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void healClamp(Toon t, int amount, int maxHp) {
        t.getInfo().addHp(amount);
        if (t.getInfo().getHp() > maxHp) t.getInfo().setHp(maxHp);
    }
}
