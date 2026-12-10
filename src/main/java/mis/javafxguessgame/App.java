package mis.javafxguessgame;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {

        GuessGame game = new GuessGame();

        Label title = new Label("猜數字遊戲");
        title.setId("title");

        Label message = new Label("請猜一個 1～100 的數字");

        TextField txtNumber = new TextField();
        txtNumber.setPromptText("請輸入數字");

        Button btnGuess = new Button("猜");
        Button btnRestart = new Button("重新開始");

        Label result = new Label("遊戲開始！");
        result.setId("result");

        Label count = new Label("猜測次數：0");

        // 畫面排版
        GridPane pane = new GridPane();
        pane.setAlignment(Pos.CENTER);
        pane.setPadding(new Insets(25));
        pane.setHgap(15);
        pane.setVgap(20);

        pane.add(title, 0, 0, 2, 1);
        pane.add(message, 0, 1, 2, 1);
        pane.add(txtNumber, 0, 2, 2, 1);
        pane.add(btnGuess, 0, 3);
        pane.add(btnRestart, 1, 3);
        pane.add(result, 0, 4, 2, 1);
        pane.add(count, 0, 5, 2, 1);

        // 猜數字按鈕
        btnGuess.setOnAction(e -> {
            try {
                int n = Integer.parseInt(
                        txtNumber.getText().trim());

                if (n < 1 || n > 100) {
                    result.setText("請輸入 1～100 的數字！");
                    return;
                }

                String hint = game.guess(n);

                result.setText(hint);
                count.setText("猜測次數：" + game.getCount());

                if (hint.equals("答對了！")) {
                    result.setText("答對了！共猜了 "
                            + game.getCount() + " 次！");
                    btnGuess.setDisable(true);
                }

                txtNumber.clear();

            } catch (NumberFormatException ex) {
                result.setText("請輸入整數！");
            }
        });

        // 重新開始按鈕
        btnRestart.setOnAction(e -> {
            game.restart();
            txtNumber.clear();
            result.setText("遊戲重新開始！");
            count.setText("猜測次數：0");
            btnGuess.setDisable(false);
        });

        Scene scene = new Scene(pane, 420, 360);
        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm());

        stage.setTitle("猜數字遊戲");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
