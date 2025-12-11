package coach.hochsauerland.kata;

class BoardDebuggingUtils {

    private BoardDebuggingUtils() {

    }

    /**
     * Output for debugging testcases
     */
    public static String asString(Type[][] cells) {
        final var sb = new StringBuilder();

        sb.append("-".repeat(cells.length)).append('\n');

        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                switch (cells[i][j]) {
                    case SAFE -> sb.append(' ');
                    case MINE -> sb.append('M');
                    case LANDSCAPE -> sb.append('L');
                }
            }
            sb.append('\n');
        }

        sb.append("-".repeat(cells.length)).append('\n');

        return sb.toString();
    }

}
