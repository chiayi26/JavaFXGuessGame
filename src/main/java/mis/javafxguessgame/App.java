package mis.javafxguessgame;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class App extends Application {

    private final GuessGame game = new GuessGame();

    private TextField txtNumber;
    private Button btnGuess;
    private Label lblCount;
    private Label lblBest;
    private Label lblRange;
    private Label lblResult;
    private Label lblDescription;
    private Label lblSymbol;
    private Label lblTotal;
    private Label lblFooter;

    private Region rangeFill;
    private Pane rangeTrack;
    private TableView<String[]> history;

    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();
        root.setId("rootPane");

        // ===== 上方標題 =====
        Label logo = new Label("◎");
        logo.setId("logo");

        Label title = new Label("猜數字挑戰");
        title.setId("title");

        Label subtitle = new Label("N U M B E R   Q U E S T");
        subtitle.setId("subtitle");

        VBox titleBox = new VBox(4, title, subtitle);

        Region headerSpace = new Region();
        HBox.setHgrow(headerSpace, Priority.ALWAYS);

        Label headerHint = new Label("運用邏輯，找出神秘數字");
        headerHint.setId("headerHint");

        Label headerRange = new Label("1 — 100");
        headerRange.setId("headerRange");

        VBox headerRight = new VBox(5, headerHint, headerRange);
        headerRight.setAlignment(Pos.CENTER_RIGHT);

        HBox header = new HBox(
                18, logo, titleBox, headerSpace, headerRight
        );

        header.setAlignment(Pos.CENTER_LEFT);
        header.setId("header");
        root.setTop(header);

        // ===== 左側操作區 =====
        Label playTag = new Label("01 / PLAY");
        playTag.getStyleClass().add("eyebrow");

        Label playTitle = new Label("開始挑戰");
        playTitle.getStyleClass().add("section-title");

        Label playHint = new Label("輸入一個整數，找出隱藏的答案。");
        playHint.getStyleClass().add("muted");

        txtNumber = new TextField();
        txtNumber.setPromptText("請輸入 1～100");
        txtNumber.setId("numberInput");

        btnGuess = new Button("確認猜測  →");
        btnGuess.setId("guessButton");
        btnGuess.setMaxWidth(Double.MAX_VALUE);

        Button btnRestart = new Button("↻  重新開始");
        btnRestart.setId("restartButton");
        btnRestart.setMaxWidth(Double.MAX_VALUE);

        lblCount = new Label("0");
        lblCount.getStyleClass().add("stat-value");

        lblBest = new Label("—");
        lblBest.getStyleClass().add("stat-value");

        VBox countBox = createStatBox("猜測次數", lblCount);
        VBox bestBox = createStatBox("最佳紀錄", lblBest);

        HBox stats = new HBox(12, countBox, bestBox);

        HBox.setHgrow(countBox, Priority.ALWAYS);
        HBox.setHgrow(bestBox, Priority.ALWAYS);

        Label keyboardHint = new Label("小提示：也可以按 Enter 送出答案。");
        keyboardHint.getStyleClass().add("muted");
        keyboardHint.setWrapText(true);

        Region leftSpace = new Region();
        VBox.setVgrow(leftSpace, Priority.ALWAYS);

        VBox leftCard = new VBox(
                12,
                playTag,
                playTitle,
                playHint,
                txtNumber,
                btnGuess,
                btnRestart,
                new Separator(),
                stats,
                leftSpace,
                keyboardHint
        );

        leftCard.getStyleClass().add("card");

        // ===== 右側：數字範圍 =====
        Label rangeTitle = new Label("目前可能範圍");
        rangeTitle.getStyleClass().add("section-title");

        lblRange = new Label("1 – 100");
        lblRange.setId("rangeValue");

        Region rangeSpace = new Region();
        HBox.setHgrow(rangeSpace, Priority.ALWAYS);

        HBox rangeHeader = new HBox(
                rangeTitle, rangeSpace, lblRange
        );

        rangeHeader.setAlignment(Pos.CENTER_LEFT);

        rangeTrack = new Pane();
        rangeTrack.setId("rangeTrack");
        rangeTrack.setPrefHeight(10);
        rangeTrack.setMinHeight(10);
        rangeTrack.setMaxHeight(10);

        rangeFill = new Region();
        rangeFill.setId("rangeFill");

        rangeTrack.getChildren().add(rangeFill);

        rangeTrack.widthProperty().addListener(
                (obs, oldValue, newValue) -> updateRange()
        );

        HBox scale = new HBox();
        scale.setAlignment(Pos.CENTER);

        String[] ticks = {"1", "25", "50", "75", "100"};

        for (int i = 0; i < ticks.length; i++) {

            Label tick = new Label(ticks[i]);
            tick.getStyleClass().add("muted");
            scale.getChildren().add(tick);

            if (i < ticks.length - 1) {
                Region space = new Region();
                HBox.setHgrow(space, Priority.ALWAYS);
                scale.getChildren().add(space);
            }
        }

        VBox rangeCard = new VBox(
                8, rangeHeader, rangeTrack, scale
        );

        rangeCard.getStyleClass().addAll("card", "compact-card");

        // ===== 右側：遊戲結果 =====
        Label resultTag = new Label("02 / GAME STATUS");
        resultTag.getStyleClass().add("eyebrow");

        lblSymbol = new Label("?");
        lblSymbol.setId("statusSymbol");

        lblResult = new Label("準備好挑戰了嗎？");
        lblResult.setId("resultTitle");

        lblDescription = new Label("輸入你的第一個數字，開始遊戲。");
        lblDescription.getStyleClass().add("muted");
        lblDescription.setWrapText(true);

        VBox resultText = new VBox(5, lblResult, lblDescription);

        HBox resultRow = new HBox(15, lblSymbol, resultText);
        resultRow.setAlignment(Pos.CENTER_LEFT);

        VBox resultCard = new VBox(10, resultTag, resultRow);
        resultCard.getStyleClass().addAll("card", "compact-card");

        // ===== 右側：猜測紀錄 =====
        Label historyTitle = new Label("03 / 猜測紀錄");
        historyTitle.getStyleClass().add("section-title");

        lblTotal = new Label("共 0 筆");
        lblTotal.getStyleClass().add("muted");

        Region historySpace = new Region();
        HBox.setHgrow(historySpace, Priority.ALWAYS);

        HBox historyHeader = new HBox(
                historyTitle, historySpace, lblTotal
        );

        historyHeader.setAlignment(Pos.CENTER_LEFT);

        history = new TableView<>();
        history.setId("historyTable");

        TableColumn<String[], String> colCount
                = createColumn("次數", 0);

        TableColumn<String[], String> colNumber
                = createColumn("猜測數字", 1);

        TableColumn<String[], String> colResult
                = createColumn("判斷結果", 2);

        colResult.setCellFactory(column -> new TableCell<>() {

            @Override
            protected void updateItem(String item, boolean empty) {

                super.updateItem(item, empty);
                setStyle("");

                if (empty || item == null) {
                    setText(null);
                    return;
                }

                setText(item);

                if (item.contains("答對")) {
                    setStyle("-fx-text-fill: #288357;"
                            + "-fx-font-weight: bold;");

                } else if (item.contains("太大")) {
                    setStyle("-fx-text-fill: #b77a29;"
                            + "-fx-font-weight: bold;");

                } else {
                    setStyle("-fx-text-fill: #287991;"
                            + "-fx-font-weight: bold;");
                }
            }
        });

        history.getColumns().add(colCount);
        history.getColumns().add(colNumber);
        history.getColumns().add(colResult);

        history.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        history.setPlaceholder(new Label("尚未有猜測紀錄"));
        history.setMinHeight(80);

        VBox.setVgrow(history, Priority.ALWAYS);

        VBox historyCard = new VBox(10, historyHeader, history);
        historyCard.getStyleClass().addAll("card", "compact-card");

        // ===== GridPane 橫向排版 =====
        GridPane main = new GridPane();

        main.setPadding(new Insets(20, 25, 20, 25));
        main.setHgap(18);
        main.setVgap(12);

        ColumnConstraints leftColumn = new ColumnConstraints();
        leftColumn.setPercentWidth(39);

        ColumnConstraints rightColumn = new ColumnConstraints();
        rightColumn.setPercentWidth(61);

        main.getColumnConstraints().addAll(
                leftColumn, rightColumn
        );

        RowConstraints row1 = new RowConstraints();
        row1.setMinHeight(98);

        RowConstraints row2 = new RowConstraints();
        row2.setMinHeight(108);

        RowConstraints row3 = new RowConstraints();
        row3.setVgrow(Priority.ALWAYS);

        main.getRowConstraints().addAll(row1, row2, row3);

        main.add(leftCard, 0, 0, 1, 3);
        main.add(rangeCard, 1, 0);
        main.add(resultCard, 1, 1);
        main.add(historyCard, 1, 2);

        root.setCenter(main);

        // ===== 底部狀態列 =====
        Label footerText = new Label(
                "NUMBER QUEST  ·  JavaFX 小作業"
        );

        lblFooter = new Label("● 遊戲進行中");
        lblFooter.setId("footerStatus");

        Region footerSpace = new Region();
        HBox.setHgrow(footerSpace, Priority.ALWAYS);

        HBox footer = new HBox(
                footerText, footerSpace, lblFooter
        );

        footer.setAlignment(Pos.CENTER_LEFT);
        footer.setId("footer");

        root.setBottom(footer);

        // ===== 按鈕事件 =====
        btnGuess.setOnAction(e -> submitGuess());
        txtNumber.setOnAction(e -> submitGuess());
        btnRestart.setOnAction(e -> restartGame());

        // ===== 視窗設定 =====
        Scene scene = new Scene(root, 960, 600);

        scene.getStylesheets().add(
                getClass().getResource("/style.css")
                        .toExternalForm()
        );

        stage.setTitle("Number Quest — 猜數字挑戰");
        stage.setScene(scene);
        stage.setResizable(true);
        stage.setMinWidth(850);
        stage.setMinHeight(600);
        stage.show();

        updateRange();
        txtNumber.requestFocus();
    }

    // 建立統計卡片
    private VBox createStatBox(String title, Label value) {

        Label name = new Label(title);
        name.getStyleClass().add("muted");

        Label unit = new Label("次");
        unit.getStyleClass().add("muted");

        HBox valueRow = new HBox(5, value, unit);
        valueRow.setAlignment(Pos.BASELINE_LEFT);

        VBox box = new VBox(5, name, valueRow);
        box.getStyleClass().add("stat-box");
        box.setMaxWidth(Double.MAX_VALUE);

        return box;
    }

    // 建立表格欄位
    private TableColumn<String[], String> createColumn(
            String title, int index) {

        TableColumn<String[], String> column
                = new TableColumn<>(title);

        column.setCellValueFactory(data
                -> new SimpleStringProperty(data.getValue()[index])
        );

        column.setSortable(false);
        column.setReorderable(false);

        return column;
    }

    // 更新數字範圍
    private void updateRange() {

        int low = game.getLow();
        int high = game.getHigh();

        lblRange.setText(low + " – " + high);

        double width = rangeTrack.getWidth();

        double start = width * (low - 1) / 100.0;
        double size = width * (high - low + 1) / 100.0;

        rangeFill.resizeRelocate(start, 0, size, 10);
    }

    // 更新提示文字與顏色
    private void showResult(
            String title, String description,
            String symbol, String color) {

        lblResult.setText(title);
        lblDescription.setText(description);
        lblSymbol.setText(symbol);

        lblResult.setStyle("-fx-text-fill: " + color + ";");
        lblSymbol.setStyle("-fx-text-fill: " + color + ";");
    }

    // 確認猜測
    private void submitGuess() {

        if (game.isFinished()) {
            return;
        }

        try {

            int n = Integer.parseInt(
                    txtNumber.getText().trim()
            );

            if (n < 1 || n > 100) {

                showResult(
                        "輸入錯誤",
                        "請輸入 1～100 的整數。",
                        "!", "#b94d46"
                );

                return;
            }

            String result = game.guess(n);
            String historyResult;

            if (result.equals("太大了")) {

                showResult(
                        "太大了！",
                        "試著猜一個更小的數字。",
                        "↓", "#b77a29"
                );

                historyResult = "↓ 太大了";

            } else if (result.equals("太小了")) {

                showResult(
                        "太小了！",
                        "試著猜一個更大的數字。",
                        "↑", "#287991"
                );

                historyResult = "↑ 太小了";

            } else {

                showResult(
                        "恭喜你，猜對了！",
                        "神秘數字是 " + n
                        + "，共猜了 " + game.getCount() + " 次。",
                        "★", "#288357"
                );

                historyResult = "✓ 答對了";

                btnGuess.setDisable(true);
                txtNumber.setDisable(true);

                lblFooter.setText("● 挑戰成功");
                lblFooter.setStyle("-fx-text-fill: #288357;");
            }

            lblCount.setText(
                    String.valueOf(game.getCount())
            );

            if (game.getBestCount() > 0) {
                lblBest.setText(
                        String.valueOf(game.getBestCount())
                );
            }

            history.getItems().add(0, new String[]{
                "#" + game.getCount(),
                String.valueOf(n),
                historyResult
            });

            lblTotal.setText(
                    "共 " + game.getCount() + " 筆"
            );

            updateRange();

            txtNumber.clear();

            if (!game.isFinished()) {
                txtNumber.requestFocus();
            }

        } catch (NumberFormatException ex) {

            showResult(
                    "輸入錯誤",
                    "請輸入有效的整數，不可輸入文字或小數。",
                    "!", "#b94d46"
            );
        }
    }

    // 重新開始遊戲
    private void restartGame() {

        game.restart();

        txtNumber.clear();
        txtNumber.setDisable(false);
        btnGuess.setDisable(false);

        lblCount.setText("0");
        lblTotal.setText("共 0 筆");

        history.getItems().clear();

        showResult(
                "準備好挑戰了嗎？",
                "新遊戲已開始，請輸入你的答案。",
                "?", "#183b56"
        );

        lblFooter.setText("● 遊戲進行中");
        lblFooter.setStyle("");

        updateRange();
        txtNumber.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
