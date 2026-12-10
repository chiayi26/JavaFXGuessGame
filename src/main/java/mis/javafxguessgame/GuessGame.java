/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package mis.javafxguessgame;

public class GuessGame {

    private int answer;
    private int count;

    public GuessGame() {
        restart();
    }

    public String guess(int n) {
        count++;

        if (n > answer) {
            return "太大了";
        } else if (n < answer) {
            return "太小了";
        } else {
            return "答對了！";
        }
    }

    public int getCount() {
        return count;
    }

    public void restart() {
        answer = (int) (Math.random() * 100) + 1;
        count = 0;
    }
}
