package dandyterminal;

import java.util.Random;

public final class EncounterHandlers {
    private EncounterHandlers() {}

    public static void handleSkillTest(Toon active, TurnContext ctx, Random rng) {
        System.out.println(active.getNume() + "'s skill is put to the test.");
        int chance = rng.nextInt(11);
        int atribute = 2 * active.getInfo().getSkill();
        TerminalHelpers.pause(1000);
        if (atribute < chance) {
            System.out.println(active.getNume() + " made noise and was surrounded and attacked by twisteds!");
            active.getInfo().addHp(-15);
            ctx.soundPlayer.playSound("Sounds/BadSound.wav");
        } else {
            System.out.println(active.getNume() + " was skillful and avoided imminent danger!");
            TerminalHelpers.healClamp(active, 5, ctx.hpInitial);
            ctx.soundPlayer.playSound("Sounds/GoodSound.wav");
        }
    }

    public static void handleFastTwisted(Toon active, TurnContext ctx, Random rng) {
        System.out.println("A very fast twisted is chasing " + active.getNume() + "...");
        int chance = rng.nextInt(11);
        int atribute = 2 * active.getInfo().getSpeed();
        TerminalHelpers.pause(1000);
        if (atribute < chance) {
            System.out.println(active.getNume() + " was caught!");
            active.getInfo().addHp(-15);
            ctx.soundPlayer.playSound("Sounds/BadSound.wav");
        } else {
            System.out.println(active.getNume() + " outran the twisted!");
            TerminalHelpers.healClamp(active, 5, ctx.hpInitial);
            ctx.soundPlayer.playSound("Sounds/GoodSound.wav");
        }
    }

    public static void handlePersistentTwisted(Toon active, TurnContext ctx, Random rng) {
        System.out.println("A twisted is chasing " + active.getNume() + " and doesn't seem to give up...");
        int chance = rng.nextInt(11);
        int atribute = 2 * active.getInfo().getStamina();
        TerminalHelpers.pause(1000);
        if (atribute < chance) {
            System.out.println(active.getNume() + " got tired and was caught by the twisted!");
            active.getInfo().addHp(-15);
            ctx.soundPlayer.playSound("Sounds/BadSound.wav");
        } else {
            System.out.println(active.getNume() + " tired out the twisted and escaped!");
            TerminalHelpers.healClamp(active, 5, ctx.hpInitial);
            ctx.soundPlayer.playSound("Sounds/GoodSound.wav");
        }
    }

    public static void handleHide(Toon active, TurnContext ctx, Random rng) {
        System.out.println(active.getNume() + " must hide from a group of twisteds...");
        int chance = rng.nextInt(11);
        int atribute = 2 * active.getInfo().getStealth();
        TerminalHelpers.pause(1000);
        if (atribute < chance) {
            System.out.println("The monsters saw " + active.getNume() + " and attacked!");
            active.getInfo().addHp(-15);
            ctx.soundPlayer.playSound("Sounds/BadSound.wav");
        } else {
            System.out.println(active.getNume() + " avoided unwanted attention!");
            TerminalHelpers.healClamp(active, 5, ctx.hpInitial);
            ctx.soundPlayer.playSound("Sounds/GoodSound.wav");
        }
    }

    public static void handleMachine(Toon active, TurnContext ctx, Random rng) {
        System.out.println(active.getNume() + " needs to complete a machine...");
        int chance = rng.nextInt(11);
        int atribute = 2 * active.getInfo().getExtraction();
        TerminalHelpers.pause(1000);
        if (atribute < chance) {
            System.out.println("The machine exploded in front of " + active.getNume() + "!");
            active.getInfo().addHp(-15);
            ctx.soundPlayer.playSound("Sounds/BadSound.wav");
        } else {
            System.out.println("The machine was completed successfully!");
            TerminalHelpers.healClamp(active, 5, ctx.hpInitial);
            ctx.soundPlayer.playSound("Sounds/GoodSound.wav");
        }
    }

    public static void handleMainTwisted(Toon active, TurnContext ctx, Random rng) {
        System.out.println("A Main twisted is aproaching " + active.getNume() + " ...");
        int chance = rng.nextInt(11);
        int atribute = 2 * active.getInfo().getStealth();
        TerminalHelpers.pause(1000);
        if (atribute < chance) {
            System.out.println("The twisted was able to find " + active.getNume() + " !");
            active.getInfo().addHp(-15);
            ctx.soundPlayer.playSound("Sounds/BadSound.wav");
        } else {
            System.out.println(active.getNume() + " did not draw the main's attention!");
            TerminalHelpers.healClamp(active, 5, ctx.hpInitial);
            ctx.soundPlayer.playSound("Sounds/GoodSound.wav");
        }
    }

    public static void handlePuzzle(Toon active, TurnContext ctx, Random rng) {
        System.out.println("Solving a puzzle is required in order to advance...");
        int chance = rng.nextInt(11);
        int atribute = 2 * active.getInfo().getSkill();
        TerminalHelpers.pause(1000);
        if (atribute < chance) {
            System.out.println(active.getNume() + " failed the puzzle and needs to turn back");
            ctx.turn -= 3;
            ctx.soundPlayer.playSound("Sounds/BadSound.wav");
        } else {
            System.out.println(active.getNume() + " solved the puzzle!");
            TerminalHelpers.healClamp(active, 5, ctx.hpInitial);
            if (ctx.dandyToken > 0) {
                ctx.dandyToken -= 1;
                System.out.println("Dandy is backing off...");
            }
            ctx.soundPlayer.playSound("Sounds/GoodSound.wav");
        }
    }

    public static void handleGenerator(Toon active, TurnContext ctx, Random rng) {
        System.out.println(active.getNume() + " needs to repair a generator to bring the light back...");
        int chance = rng.nextInt(11);
        int atribute = 2 * active.getInfo().getExtraction();
        TerminalHelpers.pause(1000);
        if (atribute < chance) {
            System.out.println(active.getNume() + " fried the generator and the lights are out!");
            int sub = rng.nextInt(3);
            switch (sub) {
                case 0:
                    System.out.println("Dandy is curious...");
                    if (ctx.dandyToken < 3) {
                        ctx.dandyToken += 1;
                    } else {
                        System.out.println("Danger is coming for sure...");
                    }
                    TerminalHelpers.pause(1000);
                    break;
                case 1:
                    System.out.println(active.getNume() + " learned how to blend in the dark...");
                    active.getInfo().setStealth(Math.min(5, active.getInfo().getStealth() + 1));
                    ctx.soundPlayer.playSound("Sounds/GoodSound.wav");
                    TerminalHelpers.pause(1000);
                    break;
                default:
                    System.out.println(active.getNume() + " is afraid of the dark!");
                    ctx.resolute = Math.max(2, ctx.resolute - 1);
                    ctx.soundPlayer.playSound("Sounds/BadSound.wav");
                    TerminalHelpers.pause(1000);
            }
        } else {
            System.out.println(active.getNume() + " activated the generator!");
            active.getInfo().addHp(20);
            TerminalHelpers.healClamp(active, 0, ctx.hpInitial);
            ctx.soundPlayer.playSound("Sounds/GoodSound.wav");
        }
    }

    public static void handleCalamity(Toon active, TurnContext ctx, Random rng) {
        System.out.println("The ground is shaking!");
        int chance = rng.nextInt(11);
        int atribute = 2 * active.getInfo().getStamina();
        TerminalHelpers.pause(1000);
        if (atribute < chance) {
            System.out.println(active.getNume() + " was caught in the calamity!");
            active.getInfo().addHp(-30);
            ctx.soundPlayer.playSound("Sounds/BadSound.wav");
        } else {
            System.out.println(active.getNume() + " reached the safe spot!");
            TerminalHelpers.healClamp(active, 5, ctx.hpInitial);
            ctx.resolute = Math.min(7, ctx.resolute + 2);
            ctx.soundPlayer.playSound("Sounds/GoodSound.wav");
        }
    }

    public static void handleObstacle(Toon active, TurnContext ctx, Random rng) {
        System.out.println("An obstacle course is starting!");
        int chance = rng.nextInt(11);
        int atribute = 2 * active.getInfo().getSpeed();
        TerminalHelpers.pause(1000);
        if (atribute < chance) {
            System.out.println(active.getNume() + " lost the race! The punishment was severe!");
            active.getInfo().addHp(-20);
            ctx.soundPlayer.playSound("Sounds/BadSound.wav");
        } else {
            System.out.println(active.getNume() + " won the race!");
            TerminalHelpers.healClamp(active, 5, ctx.hpInitial);
            ctx.resolute = Math.min(7, ctx.resolute + 2);
            ctx.soundPlayer.playSound("Sounds/GoodSound.wav");
        }
    }

    public static void handleShop(Toon active, TurnContext ctx, Random rng) {
        System.out.println("Dandy's shop is open! What will " + active.getNume() + " do?");
        int chance = rng.nextInt(5);
        TerminalHelpers.pause(1000);
        switch (chance) {
            case 0:
                System.out.println(active.getNume() + " did not buy anything and made Dandy angry...");
                if (ctx.dandyToken < 3) {
                    ctx.dandyToken += 1;
                }
                ctx.soundPlayer.playSound("Sounds/BadSound.wav");
                break;
            case 1:
                System.out.println(active.getNume() + " bought a medkit!");
                active.getInfo().setHp(ctx.hpInitial);
                ctx.soundPlayer.playSound("Sounds/GoodSound.wav");
                break;
            case 2:
                System.out.println("Dandy gave " + active.getNume() + " a smile!");
                if (ctx.dandyToken > 0) ctx.dandyToken -= 1;
                ctx.soundPlayer.playSound("Sounds/GoodSound.wav");
                break;
            default:
                System.out.println("Dandy was in a hurry and left...");
        }
    }
}
