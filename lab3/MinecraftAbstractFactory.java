package lab3;

interface Player {

    void hit();

    void sleep();

}

class Minecraft8Player implements Player {
    public void hit() {
        System.out.println("HIT FUNCTION FOR MINECRAFT 1.8");
    }

    @Override
    public void sleep() {
        System.out.println("SLEEP DURATION IS 15 SECONDS");
    }

}

class Minecraft20Player implements Player {
    public void hit() {
        System.out.println("HIT FUNCTION FOR MINECRAFT 20");
    }

    @Override
    public void sleep() {
        System.out.println("SLEEP DURATION IS 10 SECONDS");
    }

}

interface Creeper {

    void attackPlayer();

    void detonate();

}

class Minecraft8Creeper implements Creeper {

    @Override
    public void attackPlayer() {
        System.out.println("SPEED IS 20 BLOCKS PER SECOND");
    }

    @Override
    public void detonate() {
        System.out.println("1-2-3 BOOM");
    }

}

class Minecraft20Creeper implements Creeper {

    @Override
    public void attackPlayer() {
        System.out.println("SPEED IS 10 BLOCKS PER SECOND");
    }

    @Override
    public void detonate() {
        System.out.println("1-2-5-4-5 BOOM");
    }

}

interface MinecraftAbstractFactory {

    Player createPlayer();

    Creeper createCreeper();

}

class Minecraft8Factory implements MinecraftAbstractFactory {

    @Override
    public Player createPlayer() {
        return new Minecraft8Player();
    }

    @Override
    public Creeper createCreeper() {
        return new Minecraft8Creeper();
    }

}

class Minecraft20Factory implements MinecraftAbstractFactory {

    @Override
    public Player createPlayer() {
        return new Minecraft20Player();
    }

    @Override
    public Creeper createCreeper() {
        return new Minecraft20Creeper();
    }

}

class MinecraftWorld {

    private final Player player;

    private final Creeper creeper;

    public MinecraftWorld(MinecraftAbstractFactory factory) {
        this.player = factory.createPlayer();
        this.creeper = factory.createCreeper();
    }

    public void simulateCombat() {
        creeper.attackPlayer();
        player.hit();
        creeper.detonate();
    }

    public void skipNight() {
        player.sleep();
    }

}