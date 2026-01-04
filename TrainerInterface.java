package com.assignmentproject2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.shape.Circle;

public class TrainerInterface extends Application {

    /* ===== THEME COLORS ===== */
    String bg = "#111827";
    String navDark = "#0B0B0B";
    String card = "#1F2937";
    String green = "#22C55E";
    String red = "#EF4444";
    String white = "#F9FAFB";
    String muted = "#9CA3AF";

    @Override
    public void start(Stage stage) {

        /*--TOP NAVIGATION BAR--*/
        Label brand = new Label("GymBook");
        brand.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        brand.setTextFill(Color.web(green));

        Label navHome = new Label("Home");
        navHome.setTextFill(Color.web(muted));

        Label navTrainers = new Label("Trainers");
        navTrainers.setTextFill(Color.web(muted));

        Label navEquip = new Label("Equipment");
        navEquip.setTextFill(Color.web(muted));

        Label navMyBookings = new Label("My Bookings");
        navMyBookings.setTextFill(Color.web(muted));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle(
                "-fx-background-color:" + green + ";" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:20;" +
                        "-fx-text-fill:" + white + ";"
        );

        // Profile circle placeholder with icon
        Circle profileCircle = new Circle(18);
        profileCircle.setFill(Color.web("#6B7280"));
        profileCircle.setStroke(Color.web(green));
        profileCircle.setStrokeWidth(2);

        Label profileIcon = new Label("👤");
        profileIcon.setTextFill(Color.web(white));
        profileIcon.setFont(Font.font(16));

        StackPane profileStack = new StackPane(profileCircle, profileIcon);
        profileStack.setAlignment(Pos.CENTER);

        HBox rightSide = new HBox(10, logoutBtn, profileStack);
        rightSide.setAlignment(Pos.CENTER_RIGHT);

        HBox navBar = new HBox(20, brand, navHome, navTrainers, navEquip, navMyBookings, spacer, rightSide);
        navBar.setPadding(new Insets(15, 40, 15, 40));
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.setStyle("-fx-background-color:" + navDark + ";");

        /* ---------- HEADER ---------- */
        Label titleOurTrainers = new Label("Our Trainers");
        titleOurTrainers.setStyle("-fx-font-size: 48px; -fx-font-weight: 900; -fx-text-fill:" + white + ";");

        HBox titleBox = new HBox(titleOurTrainers);

        Label description = new Label("Expert fitness professionals ready to help you achieve your goals.");
        description.setStyle("-fx-font-size: 16px; -fx-text-fill: " + muted + ";");

        VBox header = new VBox(5, titleBox, description);
        header.setPadding(new Insets(40, 40, 10, 40));

        /* ---------- EQUIPMENT CTA ---------- */
        HBox equipmentCTA = new HBox(15);
        equipmentCTA.setAlignment(Pos.CENTER_LEFT);
        equipmentCTA.setPadding(new Insets(20, 40, 20, 40));
        equipmentCTA.setStyle(
                "-fx-background-color: " + card + ";" +
                        "-fx-border-color: #1f1f1f;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-radius: 10;"
        );

        /* ---------- TRAINER GRID ---------- */
        FlowPane trainerGrid = new FlowPane(25, 25);
        trainerGrid.setPadding(new Insets(20, 40, 40, 40));
        trainerGrid.setStyle("-fx-background-color: transparent;");

        trainerGrid.getChildren().addAll(
                new TrainerCard(new Trainer("Coach Adam Lee", "Strength Training", 8, true), green, red, white, muted, card),
                new TrainerCard(new Trainer("Coach Nur Sara", "Yoga Fitness", 6, true), green, red, white, muted, card),
                new TrainerCard(new Trainer("Coach Lee Siew", "HIIT & Cardio", 10, false), green, red, white, muted, card)
        );

        ScrollPane scrollPane = new ScrollPane(trainerGrid);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: " + bg + "; -fx-background-color: " + bg + "; -fx-border-color: transparent;");

        VBox root = new VBox(navBar, header, equipmentCTA, scrollPane);
        root.setStyle("-fx-background-color: " + bg + ";");

        Scene scene = new Scene(root, 1100, 750);
        stage.setTitle("GymBook - Trainers");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

/* ================= MODELS ================= */

class Trainer {
    private String name;
    private String specialization;
    private int experience;
    private boolean available;

    public Trainer(String name, String specialization, int experience, boolean available) {
        this.name = name;
        this.specialization = specialization;
        this.experience = experience;
        this.available = available;
    }

    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public int getExperience() { return experience; }
    public boolean isAvailable() { return available; }
}

class Booking {
    private Trainer trainer;
    private LocalDate date;
    private String time;

    public Booking(Trainer trainer, LocalDate date, String time) {
        this.trainer = trainer;
        this.date = date;
        this.time = time;
    }
}

class BookingManager {
    private static final List<Booking> bookings = new ArrayList<>();
    public static void addBooking(Booking booking) { bookings.add(booking); }
}

/* ================= TRAINER CARD ================= */

class TrainerCard extends VBox {

    public TrainerCard(Trainer trainer, String green, String red, String white, String muted, String card) {

        setSpacing(12);
        setPrefWidth(300);
        setStyle("-fx-background-color: " + card + "; -fx-background-radius: 15;");

        StackPane imgArea = new StackPane();
        imgArea.setPrefHeight(180);
        imgArea.setStyle("-fx-background-color: #262626; -fx-background-radius: 15 15 0 0;");

        VBox content = new VBox(10);
        content.setPadding(new Insets(20));

        Label name = new Label(trainer.getName());
        name.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: " + white + ";");

        Label specialization = new Label(trainer.getSpecialization());
        specialization.setStyle("-fx-text-fill: " + green + "; -fx-font-weight: bold;");

        Label experience = new Label("🕒 " + trainer.getExperience() + " years experience");
        experience.setStyle("-fx-text-fill: " + muted + ";");

        Label availability = new Label(
                trainer.isAvailable() ? "Available for booking" : "Currently unavailable"
        );
        availability.setStyle("-fx-font-weight: bold; -fx-text-fill: " +
                (trainer.isAvailable() ? green : red) + ";"
        );

        DatePicker datePicker = new DatePicker();
        datePicker.setMaxWidth(Double.MAX_VALUE);
        datePicker.setPromptText("Select date");
        datePicker.setDisable(!trainer.isAvailable());
        datePicker.getEditor().setStyle("-fx-background-color: #262626; -fx-text-fill: " + white + ";");

        ComboBox<String> timeBox = new ComboBox<>();
        timeBox.setMaxWidth(Double.MAX_VALUE);
        timeBox.getItems().addAll("08:00 AM", "10:00 AM", "12:00 PM", "02:00 PM", "04:00 PM", "06:00 PM");
        timeBox.setPromptText("Select time");
        timeBox.setDisable(!trainer.isAvailable());

        Button bookBtn = new Button("Book Session");
        bookBtn.setMaxWidth(Double.MAX_VALUE);
        bookBtn.setDisable(!trainer.isAvailable());
        bookBtn.setStyle(
                "-fx-background-color: " + green + ";" +
                        "-fx-text-fill: black;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 12;" +
                        "-fx-background-radius: 8;"
        );

        bookBtn.setOnAction(e -> {
            if (datePicker.getValue() == null || timeBox.getValue() == null) {
                showAlert("Please select date and time.");
                return;
            }

            BookingManager.addBooking(new Booking(trainer, datePicker.getValue(), timeBox.getValue()));

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setHeaderText("Booking Successful");
            confirm.setContentText("Your training session has been booked successfully.\n\nDo you want to book gym equipment too?");

            ButtonType yesBtn = new ButtonType("Yes, book equipment");
            ButtonType noBtn = new ButtonType("No, maybe later", ButtonBar.ButtonData.CANCEL_CLOSE);

            confirm.getButtonTypes().setAll(yesBtn, noBtn);

            confirm.showAndWait().ifPresent(response -> {
                if (response == yesBtn) {
                    Alert equipmentAlert = new Alert(Alert.AlertType.INFORMATION);
                    equipmentAlert.setHeaderText("Equipment Booking");
                    equipmentAlert.setContentText(
                            "You will now be redirected to the Equipment page.\n\n" +
                                    "This page allows you to book gym equipment."
                    );
                    equipmentAlert.showAndWait();
                }
            });

            datePicker.setValue(null);
            timeBox.setValue(null);
        });

        content.getChildren().addAll(name, specialization, experience, availability, datePicker, timeBox, bookBtn);
        getChildren().addAll(imgArea, content);
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
