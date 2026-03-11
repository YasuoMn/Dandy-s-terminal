package dandyterminal;

import java.io.File;
import java.util.*;
import javax.sound.sampled.*;

public class DandyTerminal {

    public static void main(String[] args) {
            int lives = 0;
            int resolute = 3;

            Random rng = new Random();
            String fileName = args[0];
            Map<Integer, Toon> dictionarTooni = new HashMap<>();

        try (Scanner scanner = new Scanner(new File(fileName))) {
            if (!scanner.hasNextInt()) {
                System.out.println("The file does not contain a valid number of characters.");
                return;
            }

            int nrTooni = scanner.nextInt();
            scanner.nextLine();

            for (int i = 0; i < nrTooni; i++) {
                if (!scanner.hasNextLine()) break;

                String linie = scanner.nextLine();
                Toon toon = ToonFactory.createFromLine(linie);
                if (toon == null) {
                    System.out.println("Line " + (i+1) + " has insufficient or invalid data.");
                    continue;
                }
                dictionarTooni.put(i, toon);
            }

            for (Map.Entry<Integer, Toon> entry : dictionarTooni.entrySet()) {
                Toon t = entry.getValue();
                ToonInfo info = t.getInfo();
                System.out.println("ID " + entry.getKey() + ": " + t.getNume() + " (HP: " + info.getHp() + "; SK: " + info.getSkill() +  "; SP: " + info.getSpeed() + "; ST: " + info.getStamina() + "; STh: " + info.getStealth() + "; EX: " + info.getExtraction() + ")");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        Clip selectionClip = AudioUtils.playAudio("Sounds/Select.wav");

        System.out.println("Which toon do you want to take on the expedition?");
        Scanner terminal = new Scanner(System.in);
        int idCaracter = terminal.nextInt();
        terminal.close();
        if (!dictionarTooni.containsKey(idCaracter)) {
            System.out.println("Unknown ID! Program terminated!");
            AudioUtils.stopAudio(selectionClip);
            System.exit(-1);
        }

        AudioUtils.stopAudio(selectionClip);
        Clip gameplayClip = AudioUtils.playAudio("Sounds/Gameplay.wav");

        Toon active = dictionarTooni.get(idCaracter);
        TerminalUtils.clearScreen();
        int hpInitial = active.getInfo().getHp();
        System.out.println("Character " + active.getNume() + " is active! Preparing for adventure!");

        SoundPlayer soundPlayer = SoundPlayer.getInstance();
        TurnContext ctx = new TurnContext(hpInitial);
        ctx.turn = 0;
        ctx.dandyToken = 0;
        ctx.resolute = resolute;
        ctx.lives = lives;
        ctx.soundPlayer = soundPlayer;
        ctx.gameplayClip = gameplayClip;
        Map<Integer, Encounter> handlers = new HashMap<>();
        handlers.put(0, EncounterHandlers::handleSkillTest);
        handlers.put(1, EncounterHandlers::handleFastTwisted);
        handlers.put(2, EncounterHandlers::handlePersistentTwisted);
        handlers.put(3, EncounterHandlers::handleHide);
        handlers.put(4, EncounterHandlers::handleMachine);
        handlers.put(5, EncounterHandlers::handleMainTwisted);
        handlers.put(6, EncounterHandlers::handlePuzzle);
        handlers.put(7, EncounterHandlers::handleGenerator);
        handlers.put(8, EncounterHandlers::handleCalamity);
        handlers.put(9, EncounterHandlers::handleObstacle);
        handlers.put(10, EncounterHandlers::handleShop);
        while (active.getInfo().isAlive()) {
            System.out.println();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            ToonInfo aInfo = active.getInfo();
            System.out.println("Turn " + ctx.turn);
            System.out.println("HP: " + aInfo.getHp() + "| Skill: " + aInfo.getSkill() + "| Speed: " + aInfo.getSpeed() + "| Stamina: " + aInfo.getStamina() + "| Stealth: " + aInfo.getStealth() + "| Extraction: " + aInfo.getExtraction() + "| Lives: " + ctx.lives + "| Resolute: " + ctx.resolute + "| Dandy tokens: " + ctx.dandyToken);
            if (ctx.turn >= 300) {
                    AudioUtils.stopAudio(gameplayClip);
                    soundPlayer.playSound("Sounds/Win.wav");
                    TerminalHelpers.pause(4000);
                System.out.println("Character " + active.getNume() + " has escaped from Dandy's World!");
                break;
            }

            ctx.turn += 1;
            int chance = rng.nextInt(11);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            Encounter e = handlers.getOrDefault(chance, (a,c,r) -> System.out.println("Nothing notable happened this turn."));
            e.run(active, ctx, rng);

            
            if (!active.getInfo().isAlive()) {
                System.out.println(active.getNume() + " has perished!");
                TerminalHelpers.pause(1000);
                int survive = rng.nextInt(100); 
                if (survive < ctx.resolute * 10) {
                    System.out.println(active.getNume() + "'s resolute prevented death!");
                    TerminalHelpers.pause(1000);
                    active.getInfo().setHp(1);
                } else {
                    AudioUtils.stopAudio(ctx.gameplayClip);
                    AudioUtils.playAudio("Sounds/GameOver.wav");
                    TerminalHelpers.pause(10000);
                    break;
                }
            }

            
            if (ctx.dandyToken >= 3) {
                System.out.println("Dandy has his eye on " + active.getNume() + "...");
                TerminalHelpers.pause(1000);
                
                AudioUtils.stopAudio(ctx.gameplayClip);
                Clip dandyClip = AudioUtils.playAudio("Sounds/Dandy.wav");
                int droll = rng.nextInt(10); 
                if (droll == 0) {
                    System.out.println("Dandy strikes! " + active.getNume() + " was targeted.");
                    TerminalHelpers.pause(1000);
                    int surviveD = rng.nextInt(100);
                    if (surviveD < ctx.resolute * 10) {
                        System.out.println(active.getNume() + "'s resolute kept them alive against Dandy!");
                        TerminalHelpers.pause(1000);
                        active.getInfo().setHp(1);
                        ctx.dandyToken = 0;
                        AudioUtils.stopAudio(dandyClip);
                        ctx.gameplayClip = AudioUtils.playAudio("Sounds/Gameplay.wav");
                    } else {
                        
                        AudioUtils.stopAudio(dandyClip);
                        AudioUtils.playAudio("Sounds/GameOver.wav");
                        break;
                    }
                } else {
                    System.out.println(active.getNume() + " narrowly escaped Dandy's notice!");
                    TerminalHelpers.pause(1000);
                    ctx.dandyToken = 0;
                    AudioUtils.stopAudio(dandyClip);
                    ctx.gameplayClip = AudioUtils.playAudio("Sounds/Gameplay.wav");
                }
            }

            
            int tokenGive = rng.nextInt(100); 
            if (tokenGive < 5) { 
                ctx.dandyToken += 1;
                System.out.println("Dandy's watching");
                TerminalHelpers.pause(1000);
            }
            int tokenRemove = rng.nextInt(100);
            if (tokenRemove < 2 && ctx.dandyToken > 0) { 
                ctx.dandyToken = Math.max(0, ctx.dandyToken - 1);
                System.out.println("Dandy turned a blind eye");
                TerminalHelpers.pause(1000);
            }

            
            int statUp = rng.nextInt(100);
            if (statUp < 1) {
                int which = rng.nextInt(5); 
                ToonInfo info = active.getInfo();
                switch (which) {
                    case 0:
                        info.setSkill(Math.min(5, info.getSkill() + 1));
                        System.out.println(active.getNume() + " feels more skilled.");
                        break;
                    case 1:
                        info.setSpeed(Math.min(5, info.getSpeed() + 1));
                        System.out.println(active.getNume() + " feels quicker.");
                        break;
                    case 2:
                        info.setStamina(Math.min(5, info.getStamina() + 1));
                        System.out.println(active.getNume() + " feels tougher.");
                        break;
                    case 3:
                        info.setStealth(Math.min(5, info.getStealth() + 1));
                        System.out.println(active.getNume() + " learned to be stealthier.");
                        break;
                    default:
                        info.setExtraction(Math.min(5, info.getExtraction() + 1));
                        System.out.println(active.getNume() + " improved extraction skills.");
                        break;
                }
                TerminalHelpers.pause(1000);
            }

            
            int statDown = rng.nextInt(100);
            if (statDown < 1) {
                int which = rng.nextInt(5);
                ToonInfo info = active.getInfo();
                switch (which) {
                    case 0:
                        info.setSkill(Math.max(1, info.getSkill() - 1));
                        System.out.println(active.getNume() + " feels less skilled.");
                        break;
                    case 1:
                        info.setSpeed(Math.max(1, info.getSpeed() - 1));
                        System.out.println(active.getNume() + " feels slower.");
                        break;
                    case 2:
                        info.setStamina(Math.max(1, info.getStamina() - 1));
                        System.out.println(active.getNume() + " feels drained.");
                        break;
                    case 3:
                        info.setStealth(Math.max(1, info.getStealth() - 1));
                        System.out.println(active.getNume() + " is less stealthy.");
                        break;
                    default:
                        info.setExtraction(Math.max(1, info.getExtraction() - 1));
                        System.out.println(active.getNume() + " feels clumsier at extraction.");
                        break;
                }
                TerminalHelpers.pause(1000);
            }

            try {
                Thread.sleep(2000);
            } catch (InterruptedException a) {
                a.printStackTrace();
            }
            System.out.flush();
            TerminalUtils.clearScreen();

        }

    }

}
