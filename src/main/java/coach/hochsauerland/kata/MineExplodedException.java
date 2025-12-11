package coach.hochsauerland.kata;

public class MineExplodedException extends RuntimeException {

    public MineExplodedException() {
        super("Mine found!");
    }
}
