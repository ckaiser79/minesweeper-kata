package coach.hochsauerland.kata;

class BoardDebuggingUtils {

    /**
     * Output for debugging testcases
     */
    public static String asString(Type[][] cells) {
        StringBuilder sb = new StringBuilder();

        for (int y = 0; y < cells.length; y++) {
            sb.append('-');
        }
        sb.append('\n');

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

        for (int y = 0; y < cells.length; y++) {
            sb.append('-');
        }
        sb.append('\n');

        return sb.toString();
    }

}
