package dandyterminal;

public class ToonFactory {
    public static Toon createFromLine(String line) {
        if (line == null || line.isEmpty()) return null;
        String[] parts = line.split(" ");
        if (parts.length < 7) return null;
        try {
            String nume = parts[0];
            int hp = Integer.parseInt(parts[1]);
            int skill = Integer.parseInt(parts[2]);
            int speed = Integer.parseInt(parts[3]);
            int stamina = Integer.parseInt(parts[4]);
            int stealth = Integer.parseInt(parts[5]);
            int extraction = Integer.parseInt(parts[6]);

            ToonInfo info = new ToonInfo(hp, skill, speed, stamina, stealth, extraction);
            return new Toon(nume, info);
        } catch (Exception e) {
            return null;
        }
    }
}
