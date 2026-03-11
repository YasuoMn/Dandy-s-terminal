package dandyterminal;

public class ToonInfo {
    private int hp, skill, speed, stamina, stealth, extraction;
    private boolean isAlive;

    public ToonInfo(int hp, int skill, int speed, int stamina, int stealth, int extraction) {
        this.hp = hp;
        this.skill = Math.max(1, Math.min(5, skill));
        this.speed = Math.max(1, Math.min(5, speed));
        this.stamina = Math.max(1, Math.min(5, stamina));
        this.stealth = Math.max(1, Math.min(5, stealth));
        this.extraction = Math.max(1, Math.min(5, extraction));
        this.isAlive = true;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
        if (this.hp <= 0) {
            this.isAlive = false;
        }
    }

    public void addHp(int delta) {
        setHp(this.hp + delta);
    }

    public int getSkill() {
        return skill;
    }

    public void setSkill(int skill) {
        this.skill = Math.max(1, Math.min(5, skill));
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = Math.max(1, Math.min(5, speed));
    }

    public int getStamina() {
        return stamina;
    }

    public void setStamina(int stamina) {
        this.stamina = Math.max(1, Math.min(5, stamina));
    }

    public int getStealth() {
        return stealth;
    }

    public void setStealth(int stealth) {
        this.stealth = Math.max(1, Math.min(5, stealth));
    }

    public int getExtraction() {
        return extraction;
    }

    public void setExtraction(int extraction) {
        this.extraction = Math.max(1, Math.min(5, extraction));
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setAlive(boolean alive) {
        this.isAlive = alive;
    }
}
