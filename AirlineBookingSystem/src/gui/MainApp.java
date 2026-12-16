package gui;

import exception.InvalidSeatException;
import model.*;
import payment.*;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.*;

import java.util.ArrayList;
import java.util.List;

public class MainApp extends Application {

    // ─── Session State ───────────────────────────────────────────────────────
    private final List<Ticket>    bookingHistory = new ArrayList<>();
    private final StringBuilder   sessionLog     = new StringBuilder();
    private final List<Flight>    flights        = new ArrayList<>();

    // ─── UI Controls ─────────────────────────────────────────────────────────
    private TextField   tfName, tfId, tfAge, tfWallet, tfCard;
    private ComboBox<String> cbFlight, cbSeatType, cbPayment, cbFlightClass;
    private TextArea    taTicket, taHistory;
    private Label       lblStatus;
    private VBox        paymentDetailBox;
    private Label       lblPayDetail;
    private TextField   tfPayDetail;

    // ─────────────────────────────────────────────────────────────────────────
    @Override
    public void start(Stage primaryStage) {
        loadSampleFlights();

        primaryStage.setTitle("✈  Airline Booking And Management System  |  Iqra University OOP Lab");
        primaryStage.setResizable(true);

        // ── Root Layout ──────────────────────────────────────────────────────
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #1a1a2e;");

        // ── Header ───────────────────────────────────────────────────────────
        root.setTop(buildHeader());

        // ── Center: Booking Form + Ticket Panel ──────────────────────────────
        SplitPane centerSplit = new SplitPane();
        centerSplit.setDividerPositions(0.45);
        centerSplit.setStyle("-fx-background-color: #1a1a2e;");
        centerSplit.getItems().addAll(buildBookingForm(), buildTicketPanel());
        root.setCenter(centerSplit);

        // ── Bottom: Session History ───────────────────────────────────────────
        root.setBottom(buildHistoryPanel());

        Scene scene = new Scene(root, 1200, 780);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // ─── Header ──────────────────────────────────────────────────────────────
    private HBox buildHeader() {
        Label title = new Label("✈  AIRLINE BOOKING And Management SYSTEM");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setTextFill(Color.WHITE);

        Label subtitle = new Label("Iqra University  |  OOP Lab Session 07  |  JavaFX");
        subtitle.setFont(Font.font("Arial", 12));
        subtitle.setTextFill(Color.LIGHTBLUE);

        VBox texts = new VBox(4, title, subtitle);
        texts.setAlignment(Pos.CENTER_LEFT);

        HBox header = new HBox(texts);
        header.setPadding(new Insets(18, 24, 18, 24));
        header.setStyle("-fx-background-color: #16213e;");
        return header;
    }

    // ─── Booking Form ─────────────────────────────────────────────────────────
    private ScrollPane buildBookingForm() {
        // ── Section: Passenger Info ──────────────────────────────────────────
        Label secPassenger = sectionLabel("👤  Passenger Details");

        tfName = styledField("Full Name");
        tfId   = styledField("Passport / CNIC");
        tfAge  = styledField("Age");

        GridPane passengerGrid = makeGrid(
            "Full Name",        tfName,
            "Passport / CNIC",  tfId,
            "Age",              tfAge
        );

        // ── Section: Flight Selection ────────────────────────────────────────
        Label secFlight = sectionLabel("✈  Flight Selection");

        cbFlight      = styledCombo(flights.stream().map(Object::toString).toArray(String[]::new));
        cbFlightClass = styledCombo("Economy", "Business", "First Class");
        cbSeatType    = styledCombo("Window", "Middle", "Aisle");

        GridPane flightGrid = makeGrid(
            "Select Flight",   cbFlight,
            "Flight Class",    cbFlightClass,
            "Seat Preference", cbSeatType
        );

        // ── Section: Payment ─────────────────────────────────────────────────
        Label secPayment = sectionLabel("💳  Payment Method");

        cbPayment = styledCombo("Cash", "Online (JazzCash / EasyPaisa)", "Credit/Debit Card");
        cbPayment.setOnAction(e -> handlePaymentSelection());

        paymentDetailBox = new VBox(6);
        lblPayDetail     = new Label();
        lblPayDetail.setTextFill(Color.LIGHTGRAY);
        tfPayDetail = styledField("");
        tfPayDetail.setVisible(false);
        paymentDetailBox.getChildren().addAll(lblPayDetail, tfPayDetail);

        // ── Book Button ──────────────────────────────────────────────────────
        Button btnBook = new Button("  BOOK TICKET  ");
        btnBook.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        btnBook.setStyle("-fx-background-color: #0f3460; -fx-text-fill: white;"
                + "-fx-border-color: #e94560; -fx-border-width: 2;"
                + "-fx-padding: 10 30; -fx-cursor: hand;");
        btnBook.setOnMouseEntered(e -> btnBook.setStyle("-fx-background-color: #e94560;"
                + "-fx-text-fill: white; -fx-padding: 10 30; -fx-cursor: hand;"));
        btnBook.setOnMouseExited(e  -> btnBook.setStyle("-fx-background-color: #0f3460;"
                + "-fx-text-fill: white; -fx-border-color: #e94560;"
                + "-fx-border-width: 2; -fx-padding: 10 30; -fx-cursor: hand;"));
        btnBook.setOnAction(e -> handleBooking());

        Button btnClear = new Button("  CLEAR  ");
        btnClear.setFont(Font.font("Arial", 13));
        btnClear.setStyle("-fx-background-color: transparent; -fx-text-fill: #aaa;"
                + "-fx-border-color: #555; -fx-border-width: 1; -fx-padding: 10 20; -fx-cursor: hand;");
        btnClear.setOnAction(e -> clearForm());

        HBox btnRow = new HBox(14, btnBook, btnClear);
        btnRow.setAlignment(Pos.CENTER_LEFT);

        lblStatus = new Label("");
        lblStatus.setFont(Font.font("Arial", 12));

        // ── Assemble ─────────────────────────────────────────────────────────
        VBox form = new VBox(12,
            secPassenger, passengerGrid,
            new Separator(),
            secFlight, flightGrid,
            new Separator(),
            secPayment,
            new HBox(12, new Label("Payment:") {{ setTextFill(Color.LIGHTGRAY); }}, cbPayment),
            paymentDetailBox,
            new Separator(),
            btnRow, lblStatus
        );
        form.setPadding(new Insets(20));
        form.setStyle("-fx-background-color: #16213e;");

        ScrollPane sp = new ScrollPane(form);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background-color: #16213e; -fx-background: #16213e;");
        return sp;
    }

    // ─── Ticket Panel ─────────────────────────────────────────────────────────
    private VBox buildTicketPanel() {
        Label lbl = sectionLabel("🎫  Generated Ticket");

        taTicket = new TextArea("Your ticket will appear here after booking...");
        taTicket.setEditable(false);
        taTicket.setWrapText(false);
        taTicket.setFont(Font.font("Monospaced", 13));
        taTicket.setStyle("-fx-control-inner-background: #0f3460; -fx-text-fill: #e2e2e2;"
                + "-fx-border-color: #e94560; -fx-border-width: 1;");
        VBox.setVgrow(taTicket, Priority.ALWAYS);

        VBox box = new VBox(12, lbl, taTicket);
        box.setPadding(new Insets(20));
        box.setStyle("-fx-background-color: #16213e;");
        VBox.setVgrow(taTicket, Priority.ALWAYS);
        return box;
    }

    // ─── Session History Panel ────────────────────────────────────────────────
    private VBox buildHistoryPanel() {
        Label lbl = sectionLabel("📋  Session Booking History");

        taHistory = new TextArea("No bookings yet in this session.");
        taHistory.setEditable(false);
        taHistory.setPrefHeight(120);
        taHistory.setStyle("-fx-control-inner-background: #0a0a1a; -fx-text-fill: #90ee90;"
                + "-fx-font-family: Monospaced;");

        VBox box = new VBox(8, lbl, taHistory);
        box.setPadding(new Insets(12, 20, 16, 20));
        box.setStyle("-fx-background-color: #0f3460;");
        return box;
    }

    // ─── Core Booking Logic ───────────────────────────────────────────────────
    private void handleBooking() {
        // 1. Input validation
        if (!validateInputs()) return;

        try {
            // 2. Build Passenger (uses Inheritance: Passenger extends Person)
            String name = tfName.getText().trim();
            String id   = tfId.getText().trim();
            int    age  = Integer.parseInt(tfAge.getText().trim());
            Passenger passenger = new Passenger(name, id, age);

            // 3. Get selected Flight
            int flightIndex = cbFlight.getSelectionModel().getSelectedIndex();
            Flight flight = flights.get(flightIndex);
            if (!flight.bookSeat()) {
                showAlert(Alert.AlertType.WARNING, "No Seats", "Sorry, this flight has no available seats.");
                return;
            }

            // 4. Validate & create Seat (uses custom exception)
            String seatTypeStr = cbSeatType.getValue();
            Seat seat = validateAndCreateSeat(seatTypeStr);

            // 5. Determine price based on class
            double price = getPriceForClass(flight, cbFlightClass.getValue());

            // 6. Process Payment (POLYMORPHISM - different pay() per type)
            Payment paymentMethod = resolvePayment();
            boolean paid = paymentMethod.pay(price);
            if (!paid) {
                showAlert(Alert.AlertType.ERROR, "Payment Failed", "Payment could not be processed.");
                return;
            }

            // 7. Generate Ticket
            Ticket ticket = new Ticket(passenger, flight, seat, price);
            bookingHistory.add(ticket);

            // 8. Display ticket
            taTicket.setText(ticket.generateTicket()
                + "\n💳 Payment Method: " + paymentMethod.getPaymentMethod());

            // 9. Update session history log
            sessionLog.append(ticket.getDetails())
                      .append(" | Pay: ").append(paymentMethod.getPaymentMethod())
                      .append("\n");
            taHistory.setText(sessionLog.toString());

            // 10. Success feedback
            setStatus("✅  Booking Successful! Ticket ID: " + ticket.getTicketId(), "#00ff88");

        } catch (NumberFormatException ex) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Age must be a valid number.");
        } catch (InvalidSeatException ex) {
            showAlert(Alert.AlertType.ERROR, "Invalid Seat", ex.getMessage());
        }
    }

    // ─── Seat Validation (throws custom exception) ────────────────────────────
    private Seat validateAndCreateSeat(String seatType) throws InvalidSeatException {
        if (seatType == null || seatType.trim().isEmpty()) {
            throw new InvalidSeatException("No seat type selected. Please choose Window, Middle, or Aisle.");
        }
        if (!seatType.equals("Window") && !seatType.equals("Middle") && !seatType.equals("Aisle")) {
            throw new InvalidSeatException("'" + seatType + "' is not a valid seat type.");
        }
        return new Seat(seatType);
    }

    // ─── Price Calculation ────────────────────────────────────────────────────
    private double getPriceForClass(Flight flight, String flightClass) {
        double base = flight.getPrice();
        return switch (flightClass) {
            case "Business"    -> base * 1.8;
            case "First Class" -> base * 2.5;
            default            -> base;       // Economy
        };
    }

    // ─── Payment Resolution (POLYMORPHISM) ────────────────────────────────────
    private Payment resolvePayment() {
        String method = cbPayment.getValue();
        if (method == null || method.startsWith("Cash")) {
            return new Cash_Payment();
        } else if (method.startsWith("Online")) {
            String wallet = tfPayDetail.getText().trim();
            return new Online_Payment(wallet.isEmpty() ? "N/A" : wallet);
        } else {
            String card = tfPayDetail.getText().trim();
            return new Card_Payment(card.isEmpty() ? "0000000000000000" : card);
        }
    }

    // ─── Payment Selection Handler ────────────────────────────────────────────
    private void handlePaymentSelection() {
        String selected = cbPayment.getValue();
        if (selected == null) return;

        if (selected.startsWith("Online")) {
            lblPayDetail.setText("Wallet Number (JazzCash/EasyPaisa):");
            tfPayDetail.setPromptText("e.g., 03001234567");
            tfPayDetail.setVisible(true);
        } else if (selected.startsWith("Credit")) {
            lblPayDetail.setText("Card Number:");
            tfPayDetail.setPromptText("e.g., 1234567890123456");
            tfPayDetail.setVisible(true);
        } else {
            tfPayDetail.setVisible(false);
            lblPayDetail.setText("");
        }
    }

    // ─── Input Validation ─────────────────────────────────────────────────────
    private boolean validateInputs() {
        if (tfName.getText().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing Field", "Please enter passenger name."); return false;
        }
        if (tfId.getText().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing Field", "Please enter Passport/CNIC."); return false;
        }
        if (tfAge.getText().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing Field", "Please enter age."); return false;
        }
        try {
            int age = Integer.parseInt(tfAge.getText().trim());
            if (age < 1 || age > 120) {
                showAlert(Alert.AlertType.WARNING, "Invalid Age", "Age must be between 1 and 120."); return false;
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Age", "Age must be a number."); return false;
        }
        if (cbFlight.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Missing Field", "Please select a flight."); return false;
        }
        if (cbSeatType.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Missing Field", "Please select a seat type."); return false;
        }
        if (cbPayment.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Missing Field", "Please select a payment method."); return false;
        }
        return true;
    }

    // ─── Sample Flight Data ───────────────────────────────────────────────────
    private void loadSampleFlights() {
        flights.add(new Flight("PIA",         "PK-300", "Karachi",   "Lahore",     "08:00 AM", 50, "Domestic", 8500));
        flights.add(new Flight("PIA",         "PK-512", "Lahore",    "Islamabad",  "10:30 AM", 40, "Domestic", 5500));
        flights.add(new Flight("AirBlue",     "PA-101", "Karachi",   "Islamabad",  "01:00 PM", 60, "Domestic", 9000));
        flights.add(new Flight("AirBlue",     "PA-205", "Islamabad", "Peshawar",   "03:15 PM", 35, "Domestic", 4800));
        flights.add(new Flight("FlyJinnah",   "9P-001", "Karachi",   "Quetta",     "06:00 AM", 45, "Domestic", 7200));
        flights.add(new Flight("Emirates",    "EK-602", "Karachi",   "Dubai",      "11:45 PM", 200,"International", 45000));
        flights.add(new Flight("Qatar Airways","QR-635","Lahore",    "Doha",       "02:00 AM", 180,"International", 52000));
        flights.add(new Flight("Turkish Airlines","TK-708","Karachi","Istanbul",   "07:30 PM", 160,"International", 78000));
    }

    // ─── Helper: Clear Form ───────────────────────────────────────────────────
    private void clearForm() {
        tfName.clear(); tfId.clear(); tfAge.clear();
        tfPayDetail.clear();
        cbFlight.getSelectionModel().clearSelection();
        cbFlightClass.getSelectionModel().clearSelection();
        cbSeatType.getSelectionModel().clearSelection();
        cbPayment.getSelectionModel().clearSelection();
        tfPayDetail.setVisible(false);
        lblPayDetail.setText("");
        taTicket.setText("Your ticket will appear here after booking...");
        setStatus("", "white");
    }

    // ─── UI Helpers ───────────────────────────────────────────────────────────
    private Label sectionLabel(String text) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        lbl.setTextFill(Color.web("#e94560"));
        return lbl;
    }

    private TextField styledField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle("-fx-background-color: #0f3460; -fx-text-fill: white;"
                + "-fx-prompt-text-fill: #888; -fx-border-color: #333; -fx-border-width: 1;");
        return tf;
    }

    @SuppressWarnings("unchecked")
    private <T> ComboBox<T> styledCombo(T... items) {
        ComboBox<T> cb = new ComboBox<>(FXCollections.observableArrayList(items));
        cb.setMaxWidth(Double.MAX_VALUE);
        cb.setStyle("-fx-background-color: #0f3460; -fx-text-fill: white;");
        cb.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(T item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item.toString());
                setTextFill(Color.WHITE);
            }
        });
        return cb;
    }

    private GridPane makeGrid(Object... labelControlPairs) {
        GridPane grid = new GridPane();
        grid.setHgap(14); grid.setVgap(10);
        grid.getColumnConstraints().addAll(
            colConstraint(160), colConstraint(300)
        );
        for (int i = 0; i < labelControlPairs.length; i += 2) {
            Label lbl = new Label((String) labelControlPairs[i]);
            lbl.setTextFill(Color.LIGHTGRAY);
            lbl.setFont(Font.font("Arial", 13));
            grid.add(lbl, 0, i / 2);
            grid.add((javafx.scene.Node) labelControlPairs[i + 1], 1, i / 2);
        }
        return grid;
    }

    private javafx.scene.layout.ColumnConstraints colConstraint(double width) {
        javafx.scene.layout.ColumnConstraints cc = new javafx.scene.layout.ColumnConstraints();
        cc.setPrefWidth(width);
        return cc;
    }

    private void setStatus(String msg, String color) {
        lblStatus.setText(msg);
        lblStatus.setStyle("-fx-text-fill: " + color + "; -fx-font-weight: bold;");
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // ─── Entry Point ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        launch(args);
    }
}
