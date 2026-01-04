package gymbookingsystem;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.HashMap;

public class GymBookLoginPage extends Application {

    // ===== USER STORAGE =====
    private final HashMap<String, String> users = new HashMap<>();

    // ===== THEME COLORS =====
    private final String bg = "#111827";
    private final String navDark = "#0B0B0B";
    private final String card = "#1F2937";
    private final String green = "#22C55E";
    private final String red = "#EF4444";
    private final String white = "#F9FAFB";
    private final String muted = "#9CA3AF";

    @Override
    public void start(Stage stage) {

        // Default users
        users.put("admin", "1234");
        users.put("user1", "pass1");

        /* ================= NAVBAR ================= */
        Label logo = new Label("GymBook");
        logo.setFont(Font.font("Segoe UI", 18));
        logo.setTextFill(Color.web(green));

        HBox navItems = new HBox(25,
                navItem("Home", muted),
                navItem("Trainers", muted),
                navItem("Equipment", muted),
                navItem("My Bookings", muted)
        );
        navItems.setAlignment(Pos.CENTER);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox navbar = new HBox(30, logo, navItems, spacer);
        navbar.setPadding(new Insets(14, 24, 14, 24));
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setStyle(
                "-fx-background-color:" + navDark + ";" +
                "-fx-border-color:#1F2937;" +
                "-fx-border-width:0 0 1 0;"
        );

        /* ================= HERO SECTION ================= */
        Label title = new Label("Book Your Workout Session");
        title.setFont(Font.font(34));
        title.setTextFill(Color.web(white));
        title.setStyle("-fx-font-weight:bold;");

        Label desc = new Label(
                "Reserve trainers and equipment at your campus gym.\n" +
                "Easy scheduling, no waiting."
        );
        desc.setTextFill(Color.web(muted));

        VBox hero = new VBox(15, title, desc);
        hero.setAlignment(Pos.CENTER_LEFT);

        /* ================= LOGIN / SIGN UP CARD ================= */
        Label formTitle = new Label("Login");
        formTitle.setFont(Font.font(18));
        formTitle.setTextFill(Color.web(white));
        formTitle.setStyle("-fx-font-weight:bold;");

        TextField username = new TextField();
        username.setPromptText("Username");

        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        Button loginBtn = new Button("Login");
        loginBtn.setPrefWidth(260);
        loginBtn.setStyle(
                "-fx-background-color:" + green + ";" +
                "-fx-text-fill:black;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;"
        );

        Button signupBtn = new Button("Sign Up");
        signupBtn.setPrefWidth(260);
        signupBtn.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-border-color:" + green + ";" +
                "-fx-text-fill:" + green + ";" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;" +
                "-fx-border-radius:8;"
        );

        Label msg = new Label();

        // LOGIN
        loginBtn.setOnAction(e -> {
            String u = username.getText();
            String p = password.getText();

            if (users.containsKey(u) && users.get(u).equals(p)) {
                msg.setText("Login successful. Welcome " + u + "!");
                msg.setTextFill(Color.web(green));
            } else {
                msg.setText("Invalid username or password");
                msg.setTextFill(Color.web(red));
            }
        });

        // SIGN UP
        signupBtn.setOnAction(e -> {
            String u = username.getText();
            String p = password.getText();

            if (u.isEmpty() || p.isEmpty()) {
                msg.setText("Please fill in all fields");
                msg.setTextFill(Color.web(red));
            } else if (users.containsKey(u)) {
                msg.setText("Username already exists");
                msg.setTextFill(Color.web(red));
            } else {
                users.put(u, p);
                msg.setText("Sign up successful! You can now login.");
                msg.setTextFill(Color.web(green));
                username.clear();
                password.clear();
            }
        });

        VBox formBox = new VBox(14,
                formTitle,
                username,
                password,
                loginBtn,
                signupBtn,
                msg
        );
        formBox.setAlignment(Pos.CENTER);
        formBox.setPadding(new Insets(28));
        formBox.setMaxWidth(320);
        formBox.setStyle(
                "-fx-background-color:" + card + ";" +
                "-fx-border-color:" + green + ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;"
        );

        /* ================= CONTENT ================= */
        HBox content = new HBox(90, hero, formBox);
        content.setAlignment(Pos.CENTER_LEFT);
        content.setPadding(new Insets(70));
        content.setStyle("-fx-background-color:" + bg + ";");

        /* ================= ROOT ================= */
        BorderPane root = new BorderPane();
        root.setTop(navbar);
        root.setCenter(content);
        root.setStyle("-fx-background-color:" + bg + ";");

        Scene scene = new Scene(root, 1200, 700);
        stage.setTitle("GymBook – Login");
        stage.setScene(scene);
        stage.show();
    }

    /* ================= NAV ITEM METHOD ================= */
    private Label navItem(String text, String color) {
        Label item = new Label(text);
        item.setFont(Font.font("Segoe UI", 13));
        item.setTextFill(Color.web(color));

        item.setOnMouseEntered(e ->
                item.setTextFill(Color.web(white))
        );

        item.setOnMouseExited(e ->
                item.setTextFill(Color.web(color))
        );

        return item;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
