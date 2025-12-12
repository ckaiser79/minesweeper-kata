package coach.hochsauerland.kata.domain;

public record LandscapeCell() implements Cell {

    public static final LandscapeCell INSTANCE = new LandscapeCell();

}
