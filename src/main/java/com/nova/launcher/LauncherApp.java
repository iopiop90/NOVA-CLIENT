package com.nova.launcher;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.*;
import java.nio.file.*;
import java.util.Properties;

public class LauncherApp extends Application {
    private static final String VERSION = "1.21.11";
    private static final Path CONFIG_DIR = Path.of(
            System.getenv().getOrDefault("APPDATA", System.getProperty("user.home")),
            ".nova-client"
    );
    private static final Path CONFIG_FILE = CONFIG_DIR.resolve("launcher.properties");

    private final Properties settings = new Properties();
    private BorderPane root;
    private Label status;
    private String accent = "#8b5cf6";
    private boolean lightTheme = false;
    private int ramGb = 3;

    @Override
    public void start(Stage stage) {
        loadSettings();

        root = new BorderPane();
        root.getStyleClass().add("app-root");

        root.setTop(createTopBar(stage));
        root.setLeft(createSidebar());
        showHome();

        Scene scene = new Scene(root, 1000, 650);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        stage.setTitle("NOVA CLIENT");
        stage.setMinWidth(850);
        stage.setMinHeight(560);
        stage.setScene(scene);
        stage.show();
    }

    private HBox createTopBar(Stage stage) {
        Label brand = new Label("✦  NOVA CLIENT");
        brand.getStyleClass().add("brand");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label version = new Label("FABRIC  •  " + VERSION);
        version.getStyleClass().add("version-pill");

        Button minimize = new Button("—");
        minimize.getStyleClass().add("window-button");
        minimize.setOnAction(e -> stage.setIconified(true));

        Button close = new Button("×");
        close.getStyleClass().add("window-button");
        close.setOnAction(e -> stage.close());

        HBox bar = new HBox(14, brand, spacer, version, minimize, close);
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setPadding(new Insets(18, 22, 18, 24));
        bar.getStyleClass().add("top-bar");
        return bar;
    }

    private VBox createSidebar() {
        Button home = navButton("⌂", "Главная", this::showHome);
        Button customize = navButton("◈", "Кастомизация", this::showCustomization);
        Button settingsButton = navButton("⚙", "Настройки", this::showSettings);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Label build = new Label("NOVA • BUILD 0.1.0");
        build.getStyleClass().add("sidebar-footer");

        VBox side = new VBox(10, home, customize, settingsButton, spacer, build);
        side.setPadding(new Insets(22, 14, 18, 14));
        side.setPrefWidth(205);
        side.getStyleClass().add("sidebar");
        return side;
    }

    private Button navButton(String icon, String name, Runnable action) {
        Button button = new Button(icon + "     " + name);
        button.getStyleClass().add("nav-button");
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setOnAction(e -> action.run());
        return button;
    }

    private VBox page(String eyebrow, String heading, String description) {
        Label small = new Label(eyebrow.toUpperCase());
        small.getStyleClass().add("eyebrow");

        Label title = new Label(heading);
        title.getStyleClass().add("page-title");

        Label desc = new Label(description);
        desc.getStyleClass().add("page-description");
        desc.setWrapText(true);

        VBox header = new VBox(7, small, title, desc);
        VBox content = new VBox(22, header);
        content.setPadding(new Insets(34, 38, 34, 38));
        content.getStyleClass().add("page");
        return content;
    }

    private void showHome() {
        VBox content = page("Главная / Обзор", "Добро пожаловать в NOVA",
                "Твой Minecraft — твои правила. Настрой клиент и приготовься к игре.");

        VBox hero = new VBox(14);
        hero.getStyleClass().add("hero-card");
        hero.setPadding(new Insets(28));

        Label heroTag = new Label("NOVA CLIENT  •  FABRIC EDITION");
        heroTag.getStyleClass().add("eyebrow");

        Label heroTitle = new Label("Время играть.");
        heroTitle.getStyleClass().add("hero-title");

        Label heroText = new Label("Minecraft " + VERSION + "  ·  Fabric Loader");
        heroText.getStyleClass().add("hero-subtitle");

        Button launch = new Button("▶    ЗАПУСТИТЬ КЛИЕНТ");
        launch.getStyleClass().add("launch-button");
        launch.setOnAction(e -> {
            status.setText("Модуль запуска ещё не подключён. Следующий этап — установка Fabric и авторизация.");
        });

        hero.getChildren().addAll(heroTag, heroTitle, heroText, launch);

        HBox cards = new HBox(14,
                infoCard("ВЕРСИЯ", VERSION, "Minecraft Java Edition"),
                infoCard("ЗАГРУЗЧИК", "Fabric", "Модульная система"),
                infoCard("ПАМЯТЬ", ramGb + " GB", "Выделено игре")
        );
        HBox.setHgrow(cards.getChildren().get(0), Priority.ALWAYS);
        HBox.setHgrow(cards.getChildren().get(1), Priority.ALWAYS);
        HBox.setHgrow(cards.getChildren().get(2), Priority.ALWAYS);

        status = new Label("Статус: лаунчер готов к настройке");
        status.getStyleClass().add("status-line");

        content.getChildren().addAll(hero, cards, status);
        root.setCenter(content);
    }

    private VBox infoCard(String label, String value, String hint) {
        Label top = new Label(label);
        top.getStyleClass().add("card-label");
        Label main = new Label(value);
        main.getStyleClass().add("card-value");
        Label bottom = new Label(hint);
        bottom.getStyleClass().add("card-hint");
        VBox card = new VBox(8, top, main, bottom);
        card.getStyleClass().add("info-card");
        card.setPadding(new Insets(18));
        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }

    private void showCustomization() {
        VBox content = page("Внешний вид", "Кастомизация",
                "Настрой оформление NOVA. Изменения сохраняются на этом компьютере.");

        VBox panel = new VBox(18);
        panel.getStyleClass().add("settings-card");
        panel.setPadding(new Insets(24));

        Label colorTitle = new Label("Акцентный цвет");
        colorTitle.getStyleClass().add("section-title");

        ToggleGroup colors = new ToggleGroup();
        HBox swatches = new HBox(12);
        String[][] options = {
                {"Фиолетовый", "#8b5cf6"},
                {"Голубой", "#38bdf8"},
                {"Зелёный", "#34d399"},
                {"Красный", "#fb7185"}
        };
        for (String[] option : options) {
            ToggleButton b = new ToggleButton(option[0]);
            b.setToggleGroup(colors);
            b.getStyleClass().add("choice-button");
            if (option[1].equals(accent)) b.setSelected(true);
            b.setOnAction(e -> {
                accent = option[1];
                saveSettings();
                applyTheme();
            });
            swatches.getChildren().add(b);
        }

        CheckBox light = new CheckBox("Светлая тема");
        light.setSelected(lightTheme);
        light.setOnAction(e -> {
            lightTheme = light.isSelected();
            saveSettings();
            applyTheme();
        });

        Label note = new Label("В следующих версиях добавим загрузку собственного фона, прозрачность и выбор шрифта.");
        note.getStyleClass().add("muted-note");
        note.setWrapText(true);

        panel.getChildren().addAll(colorTitle, swatches, new Separator(), light, note);
        content.getChildren().add(panel);
        root.setCenter(content);
    }

    private void showSettings() {
        VBox content = page("Параметры игры", "Настройки",
                "Здесь будут храниться параметры запуска Minecraft.");

        VBox panel = new VBox(16);
        panel.getStyleClass().add("settings-card");
        panel.setPadding(new Insets(24));

        Label ramTitle = new Label("Оперативная память");
        ramTitle.getStyleClass().add("section-title");

        Label ramValue = new Label(ramGb + " GB");
        ramValue.getStyleClass().add("card-value");

        Slider ram = new Slider(2, 6, ramGb);
        ram.setMajorTickUnit(1);
        ram.setMinorTickCount(0);
        ram.setSnapToTicks(true);
        ram.setShowTickMarks(true);
        ram.setShowTickLabels(true);
        ram.valueProperty().addListener((obs, oldV, newV) -> {
            ramGb = newV.intValue();
            ramValue.setText(ramGb + " GB");
            saveSettings();
        });

        CheckBox fullscreen = new CheckBox("Полноэкранный режим");
        fullscreen.setSelected(Boolean.parseBoolean(settings.getProperty("fullscreen", "false")));
        fullscreen.setOnAction(e -> {
            settings.setProperty("fullscreen", Boolean.toString(fullscreen.isSelected()));
            saveSettings();
        });

        Label resolution = new Label("Разрешение окна: Автоматически (пока)");
        resolution.getStyleClass().add("muted-note");

        Label warning = new Label("Подсказка: не выделяй всю память системе игры. Оставляй запас Windows и фоновой программам.");
        warning.getStyleClass().add("warning-note");
        warning.setWrapText(true);

        panel.getChildren().addAll(ramTitle, ramValue, ram, new Separator(), fullscreen, resolution, warning);
        content.getChildren().add(panel);
        root.setCenter(content);
    }

    private void applyTheme() {
        root.getStyleClass().removeAll("light-theme", "dark-theme");
        root.getStyleClass().add(lightTheme ? "light-theme" : "dark-theme");
        root.setStyle("-fx-accent: " + accent + ";");
    }

    private void loadSettings() {
        try {
            if (Files.exists(CONFIG_FILE)) {
                try (InputStream in = Files.newInputStream(CONFIG_FILE)) {
                    settings.load(in);
                }
            }
            accent = settings.getProperty("accent", accent);
            lightTheme = Boolean.parseBoolean(settings.getProperty("lightTheme", "false"));
            ramGb = Integer.parseInt(settings.getProperty("ramGb", "3"));
            ramGb = Math.max(2, Math.min(6, ramGb));
        } catch (Exception ignored) {
            // Defaults are used if the settings file is missing or invalid.
        }
    }

    private void saveSettings() {
        settings.setProperty("accent", accent);
        settings.setProperty("lightTheme", Boolean.toString(lightTheme));
        settings.setProperty("ramGb", Integer.toString(ramGb));
        try {
            Files.createDirectories(CONFIG_DIR);
            try (OutputStream out = Files.newOutputStream(CONFIG_FILE)) {
                settings.store(out, "NOVA Client launcher settings");
            }
        } catch (IOException ex) {
            if (status != null) status.setText("Не удалось сохранить настройки: " + ex.getMessage());
        }
    }

    @Override
    public void stop() {
        saveSettings();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
