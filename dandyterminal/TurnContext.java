package dandyterminal;

import javax.sound.sampled.Clip;

public class TurnContext {
    public int turn;
    public int dandyToken;
    public int resolute;
    public int lives;
    public int hpInitial;
    public SoundPlayer soundPlayer;
    public Clip gameplayClip;

    public TurnContext(int hpInitial) {
        this.hpInitial = hpInitial;
    }
}
