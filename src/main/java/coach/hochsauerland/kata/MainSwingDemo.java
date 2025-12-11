package coach.hochsauerland.kata;

public class MainSwingDemo {
    public static void main(String[] args) {
        Type[][] cells = {
                {Type.SAFE, Type.MINE, Type.SAFE, Type.LANDSCAPE, Type.SAFE},
                {Type.SAFE, Type.SAFE, Type.MINE, Type.SAFE, Type.LANDSCAPE},
                {Type.LANDSCAPE, Type.SAFE, Type.SAFE, Type.MINE, Type.SAFE},
                {Type.SAFE, Type.LANDSCAPE, Type.SAFE, Type.SAFE, Type.MINE},
                {Type.MINE, Type.SAFE, Type.LANDSCAPE, Type.SAFE, Type.SAFE}
        };

        BoardCanvas.show(new PlayerBoard(cells));
    }
}

