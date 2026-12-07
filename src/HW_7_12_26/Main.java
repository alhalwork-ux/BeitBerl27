package HW_7_12_26;

public class Main {
    public static void main(String[] args) {
        Program[] programs = {
                new Tool("Calculator", 5),
                new Tool("Notepad", 3),
                new Game("Tetris", 40, Game.Genre.PUZZLE),
                new Game("Sudoku", 25, Game.Genre.PUZZLE),
                new OnlineGame("Minecraft", 500, Game.Genre.ADVENTURE, 10),
                new OnlineGame("Fortnite", 3000, Game.Genre.ACTION, 100)
        };

        // 1. Install
        for (Program p : programs)
            p.install();

        // 2. Run
        for (Program p : programs)
            p.run();

        // 3. play only for games
        for (Program p : programs)
            if (p instanceof Game){
                Game g = (Game) p;
                g.play();
            }
    }
}
