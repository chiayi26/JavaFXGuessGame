package mis.javafxguessgame;

public class GuessGame {

    private int answer;
    private int count;
    private int low;
    private int high;
    private int bestCount;
    private boolean finished;

    public GuessGame() {
        bestCount = 0;
        restart();
    }

    public String guess(int n) {

        if (n < 1 || n > 100) {
            return "輸入錯誤";
        }

        if (finished) {
            return "遊戲已結束";
        }

        count++;

        if (n > answer) {
            high = Math.min(high, n - 1);
            return "太大了";

        } else if (n < answer) {
            low = Math.max(low, n + 1);
            return "太小了";

        } else {
            finished = true;
            low = answer;
            high = answer;

            if (bestCount == 0 || count < bestCount) {
                bestCount = count;
            }

            return "答對了！";
        }
    }

    public int getCount() {
        return count;
    }

    public int getLow() {
        return low;
    }

    public int getHigh() {
        return high;
    }

    public int getBestCount() {
        return bestCount;
    }

    public boolean isFinished() {
        return finished;
    }

    public void restart() {
        answer = (int) (Math.random() * 100) + 1;
        count = 0;
        low = 1;
        high = 100;
        finished = false;
    }
}