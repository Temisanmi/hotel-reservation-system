package JavaFx.Codes;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HotelReservationSystem extends Application {
    private final ObservableList<String>
            reservations = FXCollections.observableArrayList();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Ifesanmi Hilton");

        Label titleLabel = new Label("Welcome to Ifesanmi Hilton!");
            titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: ffffff");
        Label mottoLabel = new Label("Your no.1 comfort destination!");
            mottoLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: ffffff");

        Button bookRoomButton = new Button("Book a Room");
        Button viewReservationsButton = new Button("View Reservations");
        Button cancelReservationButton = new Button("Cancel Reservation");
        Button checkAvailabilityButton = new Button("Check Room Availability");
        Button billingButton = new Button("Generate Bill");

        bookRoomButton.setOnAction(e -> bookRoom());
        viewReservationsButton.setOnAction(e -> viewReservations());
        cancelReservationButton.setOnAction(e -> cancelReservation());
        checkAvailabilityButton.setOnAction(e -> checkAvailability());
        billingButton.setOnAction(e -> generateBill());;

        VBox layout = new VBox(10);
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
                titleLabel,
                mottoLabel,
                bookRoomButton,
                viewReservationsButton,
                cancelReservationButton,
                checkAvailabilityButton,
                billingButton
        );

        Scene scene = new Scene(layout, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
        layout.setStyle("-fx-background-color: #2c2f33");
    }

    private void bookRoom() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Book a Room");
        dialog.setHeaderText("Enter your name to book a room:");
        dialog.setContentText("Name:");
        dialog.showAndWait().ifPresent(name -> {

            int MAX_ROOMS = 10;
            if (reservations.size() >= MAX_ROOMS) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("No Rooms Available");
                alert.setHeaderText(null);
                alert.setContentText("Sorry, no rooms are available for booking.");
                alert.showAndWait();
                return;
            }

            if (!name.trim().isEmpty()) {
                reservations.add(name + " - Room Reserved");
            }
        });
    }

    private void viewReservations() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("View Reservations");
        alert.setHeaderText("Current Reservations");
        alert.setContentText(
                reservations.isEmpty() ? "No reservations yet!" :
                        String.join("\n", reservations));
        alert.showAndWait();
    }

    private void cancelReservation() {
        ChoiceDialog<String> dialog = new ChoiceDialog<>(null, reservations);
        dialog.setTitle("Cancel Reservation");
        dialog.setHeaderText("Select a reservation to cancel:");
        dialog.setContentText("Reservation:");
        dialog.showAndWait().ifPresent(reservations::remove);
    }

    private void checkAvailability() {
        int totalRooms= 10;
        int bookedRooms= reservations.size();
        int roomsLeft= totalRooms - bookedRooms;

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Check Availability");
        alert.setHeaderText("Room Availability");
        alert.setContentText(
                "Total Rooms left = " +roomsLeft
        );
        alert.showAndWait();
    }

    private void generateBill() {
        int PRICE_PER_ROOM = 50000;
        int totalRoomsBooked = reservations.size();
        int totalPrice = PRICE_PER_ROOM * totalRoomsBooked;

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Generate Bill");
        alert.setHeaderText("Billing Information");
        alert.setContentText(
                "Price per room: ₦" + PRICE_PER_ROOM +
                "\nTotal rooms booked: " + totalRoomsBooked +
                "\nTotal Bill: ₦" + totalPrice
        );
        if (reservations.isEmpty()){
            alert.setContentText("No rooms booked yet");
        }
        alert.showAndWait();
    }
}