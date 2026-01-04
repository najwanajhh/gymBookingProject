import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.*;

public class Dashboard extends Application {

    private YearMonth currentMonth;
    private GridPane calendarGrid;
    private Label monthLabel;

    private final Map<LocalDate, List<String>> bookings = new HashMap<>();

    /* ===== THEME COLORS ===== */ //same with team members
    private final String bg = "#111827";
    private final String navDark = "#0B0B0B";
    private final String ncard = "#171717ff";
    private final String card = "#1F2937";
    private final String green = "#22C55E";
    private final String newgreen = "#9BE22D";
    private final String red = "#EF4444";
    private final String white = "#F9FAFB";
    private final String muted = "#9CA3AF";

    @Override
    public void start(Stage stage) {

        seedBookings();

        // ===== topnav ===== 
        Label logo = new Label("GymBook");
        logo.setFont(Font.font("Segoe UI", 18));
        logo.setTextFill(Color.web(green));

        HBox navItems = new HBox(25,
                navButton("Home"),
                navButton("Trainers"),
                navButton("Equipment"),
                navButton("My Bookings")
        );
        navItems.setAlignment(Pos.CENTER);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle(
                "-fx-background-color:" + green + ";" +
                "-fx-text-fill:" + bg + ";" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:20;" +
                "-fx-padding:6 18;"
        );
        logoutBtn.setOnAction(e -> alert("Logged out"));

        Circle profileCircle = new Circle(16, Color.web(card));
        Label profileIcon = new Label("👤");

        StackPane profileStack = new StackPane(profileCircle, profileIcon);

        HBox rightSide = new HBox(10, logoutBtn);
        rightSide.setAlignment(Pos.CENTER_RIGHT);

        HBox topNav = new HBox(20, logo, navItems, spacer, rightSide);
        topNav.setPadding(new Insets(15, 40, 15, 40));
        topNav.setAlignment(Pos.CENTER_LEFT);
        topNav.setStyle("-fx-background-color:" + navDark + ";");

        // ===== dashboard info part =====
        VBox dashboard = new VBox(25);
        dashboard.setPadding(new Insets(30));
        dashboard.setStyle("-fx-background-color:" + bg + ";");

        Label welcome = new Label("Welcome Najwa 👋");
        welcome.setFont(Font.font(24));
        welcome.setTextFill(Color.web(white));

        Label description = new Label(
            "Manage your gym bookings, track upcoming sessions, " +
            "and stay updated with trainer availability—all in one place."
        );
        description.setWrapText(true);
        description.setTextFill(Color.web(white));
        // description.setFont(Font.font("Segoe UI", 14));
        description.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16)); 

        VBox descriptionBox = new VBox(description);
        descriptionBox.setPadding(new Insets(15));
        descriptionBox.setStyle(
            "-fx-background-color:" + card + ";" +
            "-fx-background-radius:10;"
        );

        Label date = new Label("4 January, Sunday");
        date.setTextFill(Color.web(muted));

        HBox alertBanner = gymAlert(
                "Gym is closed today (Maintenance). Bookings are temporarily disabled.",
                "CLOSED"
        );

        HBox summaryRow = new HBox(20);

        VBox trainerCard = summaryCard("🏋 Trainer Booking", "1 Active", "Approved");
        VBox equipmentCard = summaryCard("🛠 Equipment Booked", "2 Items", "Pending");

        HBox.setHgrow(trainerCard, Priority.ALWAYS);
        HBox.setHgrow(equipmentCard, Priority.ALWAYS);
        trainerCard.setMaxWidth(Double.MAX_VALUE);
        equipmentCard.setMaxWidth(Double.MAX_VALUE);


        summaryRow.setAlignment(Pos.CENTER_LEFT);
        summaryRow.getChildren().addAll(trainerCard, equipmentCard);

       VBox upcomingCard = new VBox(10);
        upcomingCard.setPadding(new Insets(20));
        upcomingCard.setStyle(
                "-fx-background-color:" + ncard + ";" +
                "-fx-background-radius:15;" +
                "-fx-border-color:" + green + ";" +
                "-fx-border-width:1.5;" +
                "-fx-border-radius:15;"
        );

        Label title = new Label("Upcoming Schedule");
        title.setTextFill(Color.web(white));
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));

        upcomingCard.getChildren().add(title);

        bookings.entrySet().stream()
                .filter(e -> !e.getKey().isBefore(LocalDate.now())) // future only
                .sorted(Map.Entry.comparingByKey())
                .limit(3)
                .forEach(e -> {
                    for (String b : e.getValue()) {
                        Label item = new Label("• " + b + " – " + e.getKey());
                        item.setTextFill(Color.web(muted));
                        upcomingCard.getChildren().add(item);
                    }
                });

        HBox actions = new HBox(15);
        actions.getChildren().addAll(
                actionButton("➕ Book Trainer"),
                actionButton("➕ Book Equipment")
        );

        actions.setAlignment(Pos.CENTER);


        dashboard.getChildren().addAll(
                welcome, date, description,  alertBanner, summaryRow, upcomingCard, actions 
        );

        // ===== profile part =====
        VBox profilePanel = new VBox(25);
        profilePanel.setPadding(new Insets(25));
        profilePanel.setPrefWidth(320);
        profilePanel.setStyle("-fx-background-color:" + card + ";");

        Label uname = new Label("@najwanajihah");
        uname.setTextFill(Color.web(white));

        Circle avatar = new Circle(40, Color.web(muted)); // background circle

        // Label profileIcon = new Label("👤");
        profileIcon.setFont(Font.font(32));               // bigger font to fit inside the circle
        profileIcon.setTextFill(Color.web(white));       // white so it's visible inside muted background

        StackPane avatarWithIcon = new StackPane(avatar, profileIcon);
        avatarWithIcon.setAlignment(Pos.CENTER);


        // Circle avatar = new Circle(40, Color.web(muted));

        Label name = new Label("Nur Najwa");
        name.setTextFill(Color.web(white));

        Label mail = new Label("najwa@gmail.com");
        mail.setTextFill(Color.web(muted));

        Label role = new Label("Student");
        role.setTextFill(Color.web(green));
        VBox.setMargin(mail, new Insets(-15, 0, -5, 0));

        VBox profileHeader = new VBox(10, uname, avatarWithIcon, name, mail, role);
        profileHeader.setAlignment(Pos.CENTER);

        // ===== details profile =====
        HBox infoRow = new HBox(10);
        infoRow.setAlignment(Pos.CENTER);

        infoRow.getChildren().addAll(
                infoBox("ID", "2510049"),
                infoBox("Kulliyah", "KICT"),
                infoBox("Contact", "0123465799")
        );


        // ===== Calendari n profile ===== 
        VBox calendarBox = new VBox(10);
        calendarBox.setAlignment(Pos.CENTER);

        HBox calendarHeader = new HBox(10);
        calendarHeader.setAlignment(Pos.CENTER);

        Button prev = new Button("<");
        Button next = new Button(">");

        monthLabel = new Label();
        monthLabel.setTextFill(Color.web(white));

        calendarHeader.getChildren().addAll(prev, monthLabel, next);

        calendarGrid = new GridPane();
        calendarGrid.setHgap(8);
        calendarGrid.setVgap(8);
        calendarGrid.setAlignment(Pos.CENTER);

        calendarBox.getChildren().addAll(calendarHeader, calendarGrid);

        currentMonth = YearMonth.now();
        drawCalendar();

        prev.setOnAction(e -> { currentMonth = currentMonth.minusMonths(1); drawCalendar(); });
        next.setOnAction(e -> { currentMonth = currentMonth.plusMonths(1); drawCalendar(); });

        Button editProfile = new Button("Edit Profile");
        editProfile.setMaxWidth(Double.MAX_VALUE);
        editProfile.setStyle("""
            -fx-background-color: #22C55E;
            -fx-font-weight: bold;
            -fx-background-radius: 10;
        """);

        profilePanel.getChildren().addAll(profileHeader, infoRow, calendarBox, editProfile);

        // ===== root as dashboard punya layout =====
        BorderPane root = new BorderPane();
        root.setTop(topNav);
        root.setCenter(dashboard);
        root.setRight(profilePanel);
        root.setStyle("-fx-background-color:" + bg + ";");

        Scene scene = new Scene(root, 1200, 750);
        stage.setTitle("Gym Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    // ===== method to make calender function =====
    private void drawCalendar() {
        calendarGrid.getChildren().clear();

        monthLabel.setText(
                currentMonth.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH)
                        + " " + currentMonth.getYear()
        );

        String[] days = {"S","M","T","W","T","F","S"};
        for (int i = 0; i < 7; i++) {
            Label d = new Label(days[i]);
            d.setTextFill(Color.web(muted));
            calendarGrid.add(d, i, 0);
        }

        int col = currentMonth.atDay(1).getDayOfWeek().getValue() % 7;
        int row = 1;

        for (int day = 1; day <= currentMonth.lengthOfMonth(); day++) {
            LocalDate date = currentMonth.atDay(day);

            Button btn = new Button(String.valueOf(day));
            btn.setPrefSize(32, 32);
            btn.setStyle("-fx-background-color:" + card + "; -fx-text-fill:" + white + ";");

            if (date.equals(LocalDate.now())) {
                btn.setStyle("-fx-background-color:" + green + "; -fx-text-fill:" + bg + ";");
            }

            if (bookings.containsKey(date)) btn.setText(day + " •");

            btn.setOnAction(e -> showBookings(date));
            calendarGrid.add(btn, col, row);

            if (++col > 6) { col = 0; row++; }
        }
    }

    // ==== ui helpers ==== 
    private Button navButton(String text) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color:transparent; -fx-text-fill:" + muted + ";");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-text-fill:" + green + "; -fx-background-color: transparent;" ));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-text-fill:" + muted + "; -fx-background-color: transparent;"));
        return btn;
    }

    // private VBox summaryCard(String title, String value, String status) {
    //     VBox box = new VBox(8);
    //     box.setPadding(new Insets(20));
    //     box.setStyle("-fx-background-color:" + card + "; -fx-background-radius:15;");
    //     Label t = new Label(title);
    //     t.setTextFill(Color.web(white));
    //     Label v = new Label(value);
    //     v.setTextFill(Color.web(white));

    //     Label s = new Label(status);
    //     s.setTextFill(status.equals("Approved") ? Color.web(newgreen) : Color.web(red));

    //     box.getChildren().addAll(t, v, s);
    //     return box;
    // }

    private VBox summaryCard(String title, String value, String status) {
        VBox box = new VBox(10); // slightly more spacing
        box.setPadding(new Insets(25)); // bigger padding for elegance
        box.setPrefWidth(320); // match Upcoming Schedule width
        box.setStyle(
            "-fx-background-color:" + ncard + ";" +
            "-fx-background-radius:15;" +
            "-fx-border-color:" + green + ";" +
            "-fx-border-width:1.5;" +
            "-fx-border-radius:15;"
        );

        Label t = new Label(title);
        t.setTextFill(Color.web(white));
        t.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16)); // bigger title font

        Label v = new Label(value);
        v.setTextFill(Color.web(white));
        v.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20)); // bigger value font

        Label s = new Label(status);
        s.setTextFill(status.equals("Approved") ? Color.web(green) : Color.web(red));
        s.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));

        box.getChildren().addAll(t, v, s);
        return box;
    }


    private Button actionButton(String text) {
        Button btn = new Button(text);
        btn.setPrefHeight(45);
        btn.setPrefWidth(200);

        btn.setStyle(
                "-fx-background-color:" + green + ";" +
                "-fx-text-fill:" + bg + ";" +
                "-fx-font-size:14;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:25;" +
                "-fx-cursor: hand;"
        );

        // hover effect
        btn.setOnMouseEntered(e ->
                btn.setStyle(
                        "-fx-background-color:#7ddc1f;" +
                        "-fx-text-fill:" + bg + ";" +
                        "-fx-font-size:14;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:25;"
                )
        );

        btn.setOnMouseExited(e ->
                btn.setStyle(
                        "-fx-background-color:" + green + ";" +
                        "-fx-text-fill:" + bg + ";" +
                        "-fx-font-size:14;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:25;"
                )
        );

        return btn;
    }


    // === method utk Alert notification based on case ===
    private HBox gymAlert(String message, String type) {

        String bgColor;
        String icon;

        switch (type) {
            case "CLOSED" -> {
                bgColor = red + "CC";          // strong red
                icon = "🚫";
            }
            case "WARNING" -> {
                bgColor = "#FACC15CC";         // soft yellow 
                icon = "⚠";
            }
            default -> {
                bgColor = newgreen + "99";        // soft green
                icon = "ℹ";
            }
        }

        Label text = new Label(icon + " " + message);
        text.setTextFill(Color.web(white));
        text.setFont(Font.font(13));

        HBox box = new HBox(text);
        box.setPadding(new Insets(12));
        box.setAlignment(Pos.CENTER_LEFT);
        box.setStyle(
                "-fx-background-color:" + bgColor + ";" +
                "-fx-background-radius:10;"
        );

        return box;
    }
    private VBox infoBox(String title, String value) {
        VBox box = new VBox(4);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(10));
        box.setStyle("""
            -fx-background-color: #f3f4f624;
            -fx-background-radius: 10;
        """);

        Label t = new Label(title);
        t.setTextFill(Color.GRAY);
        t.setFont(Font.font(11));

        Label v = new Label(value);
        v.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD,14) );
        v.setTextFill(Color.BLACK);

        box.getChildren().addAll(t, v);
        return box;
    }



    private void showBookings(LocalDate date) {
        alert(bookings.getOrDefault(date, List.of("No bookings")).toString());
    }

    // private void seedBookings() {
    //     bookings.put(LocalDate.now(), List.of("Trainer: Ali – 3:00 PM"));
    // }

    private void seedBookings() {
        bookings.put(LocalDate.now(), List.of(
                "Trainer: Adam Lee – 3:00 PM"
        ));

        bookings.put(LocalDate.now().plusDays(2), List.of(
                "Equipment: Treadmill – 6:00 PM"
        ));

        bookings.put(LocalDate.now().plusDays(5), List.of(
                "Trainer: Nur Sara – 5:00 PM"
        ));
    }


    private void alert(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg);
        a.setHeaderText(null);
        a.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
