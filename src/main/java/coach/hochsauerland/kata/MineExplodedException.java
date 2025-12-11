package coach.hochsauerland.kata;

class MineExplodedException extends RuntimeException {

    public MineExplodedException() {
        super("Mine found!");
    }
}
