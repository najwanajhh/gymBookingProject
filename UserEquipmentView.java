import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class UserEquipmentView {

    private static final String[] TIME_SLOTS = {
            "08:00 - 10:00",
            "10:00 - 12:00",
            "12:00 - 14:00",
            "14:00 - 16:00",
            "16:00 - 18:00",
            "18:00 - 20:00"
    };

    public Scene getScene(Stage stage) {

        /* ================= TITLE ================= */

        Label title = new Label("Browse Equipment");
        title.setStyle("-fx-text-fill:white;-fx-font-size:30;-fx-font-weight:bold;");

        Label subtitle = new Label("Book gym equipment by available time slots");
        subtitle.setStyle("-fx-text-fill:#b3b3b3;-fx-font-size:15;");

        VBox titleBox = new VBox(6, title, subtitle);
        titleBox.setAlignment(Pos.CENTER_LEFT);

        /* ================= CARDS ================= */

        FlowPane cards = new FlowPane(30, 30);
        cards.setPrefWrapLength(1000);
        cards.setAlignment(Pos.TOP_CENTER);

        cards.getChildren().add(createEquipmentCard("Treadmill", "Cardio", stage));
        cards.getChildren().add(createEquipmentCard("Dumbbell Set", "Strength", stage));
        cards.getChildren().add(createEquipmentCard("Exercise Bike", "Cardio", stage));
        cards.getChildren().add(createEquipmentCard("Rowing Machine", "Cardio", stage));
        cards.getChildren().add(createEquipmentCard("Leg Press Machine", "Strength", stage));
        cards.getChildren().add(createMaintenanceCard("Lat Pulldown", "Strength"));

        VBox content = new VBox(35, titleBox, cards);
        content.setPadding(new Insets(40));

        BorderPane root = new BorderPane();
        root.setTop(Header.create(stage, "Equipment")); // ✅ SAME HEADER AS OTHER PAGES
        root.setCenter(content);
        root.setStyle("-fx-background-color:#0f0f0f;");

        return new Scene(root, 1200, 720);
    }

    /* ================= EQUIPMENT CARD ================= */

    private VBox createEquipmentCard(String name, String type, Stage stage) {

        Set<String> bookedSlots = new HashSet<>();

        Label nameLabel = cardTitle(name);
        Label typeLabel = cardSub(type);

        Label statusLabel = new Label("Available");
        updateStatus(statusLabel, false);

        Button bookBtn = bookButton();

        bookBtn.setOnAction(e ->
                openBookingDialog(stage, bookedSlots, statusLabel, bookBtn)
        );

        return buildCard(nameLabel, typeLabel, statusLabel, bookBtn);
    }

    private VBox createMaintenanceCard(String name, String type) {

        Label nameLabel = cardTitle(name);
        Label typeLabel = cardSub(type);

        Label statusLabel = new Label("Under Maintenance");
        updateMaintenanceStatus(statusLabel);

        return buildCard(nameLabel, typeLabel, statusLabel, null);
    }

    /* ================= BOOKING DIALOG ================= */

    private void openBookingDialog(Stage stage,
                                   Set<String> bookedSlots,
                                   Label statusLabel,
                                   Button bookBtn) {

        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Book Equipment");

        DatePicker datePicker = new DatePicker(LocalDate.now());
        ComboBox<String> slotBox = new ComboBox<>();

        for (String slot : TIME_SLOTS)
            if (!bookedSlots.contains(slot)) slotBox.getItems().add(slot);

        VBox dialogContent = new VBox(12,
                new Label("Select Date"), datePicker,
                new Label("Select Time Slot"), slotBox);
        dialogContent.setPadding(new Insets(20));

        dialog.getDialogPane().setContent(dialogContent);

        ButtonType confirm =
                new ButtonType("Confirm Booking", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes()
                .addAll(confirm, ButtonType.CANCEL);

        dialog.setResultConverter(btn -> {
            if (btn == confirm && slotBox.getValue() != null) {

                bookedSlots.add(slotBox.getValue());

                if (bookedSlots.size() == TIME_SLOTS.length) {
                    statusLabel.setText("Booked");
                    updateStatus(statusLabel, true);
                    bookBtn.setDisable(true);
                }

                showSuccessPopup(stage, datePicker.getValue(), slotBox.getValue());
            }
            return null;
        });

        dialog.showAndWait();
    }

    /* ================= SWEETALERT POPUP ================= */

    private void showSuccessPopup(Stage stage, LocalDate date, String time) {

        Stage popup = new Stage();
        popup.initOwner(stage);
        popup.initStyle(StageStyle.UNDECORATED);

        Label icon = new Label("✓");
        icon.setStyle("-fx-font-size:48;-fx-text-fill:#2ecc71;");

        Label title = new Label("Booking Successful!");
        title.setStyle("-fx-font-size:22;-fx-font-weight:bold;-fx-text-fill:#111;");

        Label details = new Label(
                "Date: " + date +
                "\nTime: " + time +
                "\n\nDo you want to book a trainer?"
        );
        details.setAlignment(Pos.CENTER);
        details.setStyle("-fx-text-fill:#555;-fx-font-size:14;");

        Button yesBtn = new Button("Yes, book trainer");
        yesBtn.setStyle("-fx-background-color:#9BE22D;-fx-text-fill:black;-fx-font-weight:bold;-fx-background-radius:20;-fx-padding:8 18;");

        Button noBtn = new Button("No, maybe later");
        noBtn.setStyle("-fx-background-color:transparent;-fx-border-color:#ccc;-fx-border-radius:20;-fx-padding:8 18;-fx-text-fill:#555;");

        yesBtn.setOnAction(e -> {
            popup.close();
            stage.setScene(new TrainerView().getScene(stage));
        });

        noBtn.setOnAction(e -> popup.close());

        HBox buttons = new HBox(15, yesBtn, noBtn);
        buttons.setAlignment(Pos.CENTER);

        VBox card = new VBox(15, icon, title, details, buttons);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));
        card.setStyle("-fx-background-color:white;-fx-background-radius:18;");

        StackPane overlay = new StackPane(card);
        overlay.setStyle("-fx-background-color:rgba(0,0,0,0.35);");

        popup.setScene(new Scene(overlay, 420, 320));
        popup.show();
    }

    /* ================= UI HELPERS ================= */

    private VBox buildCard(Label name, Label type, Label status, Button bookBtn) {

        VBox card = new VBox(14);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(26));
        card.setPrefWidth(260);

        card.getChildren().addAll(name, type, status);
        if (bookBtn != null) card.getChildren().add(bookBtn);

        card.setStyle("-fx-background-color:#1a1a1a;-fx-background-radius:20;-fx-border-color:#9BE22D;-fx-border-radius:20;");

        ScaleTransition in = new ScaleTransition(Duration.millis(180), card);
        in.setToX(1.05); in.setToY(1.05);
        ScaleTransition out = new ScaleTransition(Duration.millis(180), card);
        out.setToX(1); out.setToY(1);

        card.setOnMouseEntered(e -> in.playFromStart());
        card.setOnMouseExited(e -> out.playFromStart());

        return card;
    }

    private void updateStatus(Label label, boolean fullyBooked) {
        label.setStyle((fullyBooked ? "-fx-background-color:#e74c3c;" : "-fx-background-color:#2ecc71;")
                + "-fx-text-fill:white;-fx-padding:6 16;-fx-background-radius:16;");
    }

    private void updateMaintenanceStatus(Label label) {
        label.setStyle("-fx-text-fill:white;-fx-background-color:#f1c40f;-fx-padding:6 16;-fx-background-radius:16;");
    }

    private Label cardTitle(String text) {
        Label l = new Label(text);
        l.setStyle("-fx-text-fill:white;-fx-font-size:20;-fx-font-weight:bold;");
        return l;
    }

    private Label cardSub(String text) {
        Label l = new Label(text);
        l.setStyle("-fx-text-fill:#b3b3b3;-fx-font-size:14;");
        return l;
    }

    private Button bookButton() {
        Button b = new Button("Book");
        b.setStyle("-fx-background-color:#9BE22D;-fx-text-fill:black;-fx-font-weight:bold;-fx-background-radius:20;-fx-padding:8 26;");
        return b;
    }
}















