package lab3;

public class SpeakerSingleton {

    private static SpeakerSingleton instance;

    private int volume;
    private boolean isMuted;

    private SpeakerSingleton() {
        this.volume = 1;
        this.isMuted = false;
    }

    public static SpeakerSingleton getInstance() {
        if (instance == null) {
            instance = new SpeakerSingleton();
        }
        return instance;
    }

    public void increaseVolume() {
        if (this.volume < 10)
            this.volume++;
    }

    public void decreaseVolume() {
        if (this.volume > 0)
            this.volume--;
    }

    public void mute() {
        this.isMuted = true;
    }

    public void unmute() {
        this.isMuted = false;
    }

    public void broadcast(String message) {
        for (int i = 0; i < volume; i++) {
            System.out.println("ATTENTION: " + message);
        }
    }

}
