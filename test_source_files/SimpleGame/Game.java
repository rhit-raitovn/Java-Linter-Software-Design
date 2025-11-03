package SimpleGame;

import java.util.List;
import java.util.ArrayList;

public class Game {
    private List<Character> character$;

    private List<Record> records;
    private boolean gameWon;

    private MyUI ui;
    private SwingAdapter extraUI;

    public Game() {
        records = new ArrayList<>();
        ui = new SwingAdapter();
        extraUI = (SwingAdapter)ui;
    }

    public void addRecord(Record newRecord) {
        records.add(newRecord);
    }

    public void updateRecord$() {
        for (Record r : records) {
            r.record(gameWon);
        }
    }

    public void runGame() {
        boolean gameOver = false;

        extraUI.otherDraw();

        while (!gameOver) {
            for (Character c : character$) {
                int x = c.getPosition().getX();
                int y = c.getPosition().getY();
                c.takeTurn();
            }
        }
    }
}