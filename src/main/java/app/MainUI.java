package app;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import model.Customer;
import policy.FifoQueuePolicy;
import policy.HospitalQueuePolicy;
import policy.QueuePolicy;
import service.QueueManager;
import service.ServiceCounter;

import java.util.List;

public class MainUI extends Application {

    private QueueManager queueManager;
    private ServiceCounter counter1;
    private ServiceCounter counter2;

    private int nextCustomerId = 1;

    private ListView<String> queueView = new ListView<>();
    private Label statsLabel = new Label("Total Served: 0 | Avg Time: 0");

    @Override
    public void start(Stage stage) {

        QueuePolicy policy = new HospitalQueuePolicy();
        queueManager = new QueueManager(policy);

        TextField nameField = new TextField();
        nameField.setPromptText("Customer Name");

        TextField priorityField = new TextField();
        priorityField.setPromptText("Priority");

        TextField serviceTimeField = new TextField();
        serviceTimeField.setPromptText("Service Time (sec)");

        Button addButton = new Button("Add Customer");

        ComboBox<String> policyBox = new ComboBox<>();
        policyBox.getItems().addAll("Hospital Priority", "FIFO");
        policyBox.setValue("Hospital Priority");

        Button startCounters = new Button("Start Counters");
        Button stopCounters = new Button("Stop Counters");

        addButton.setOnAction(e -> {
            try {
                Customer c = new Customer(
                        nextCustomerId++,
                        nameField.getText(),
                        Integer.parseInt(priorityField.getText()),
                        Integer.parseInt(serviceTimeField.getText())
                );

                queueManager.addCustomer(c);
                refreshQueue();

                nameField.clear();
                priorityField.clear();
                serviceTimeField.clear();

            } catch (Exception ex) {
                showAlert("Invalid input!");
            }
        });

        policyBox.setOnAction(e -> {
            QueuePolicy newPolicy =
                    policyBox.getValue().equals("FIFO")
                            ? new FifoQueuePolicy()
                            : new HospitalQueuePolicy();

            queueManager.changePolicy(newPolicy);
            refreshQueue();
        });

        startCounters.setOnAction(e -> {
            counter1 = new ServiceCounter("Counter 1", queueManager);
            counter2 = new ServiceCounter("Counter 2", queueManager);
            counter1.start();
            counter2.start();

            startStatsUpdater();
        });

        stopCounters.setOnAction(e -> {
            if (counter1 != null) counter1.stopCounter();
            if (counter2 != null) counter2.stopCounter();
        });

        VBox layout = new VBox(10,
                new Label("Smart Queue Management System"),
                nameField,
                priorityField,
                serviceTimeField,
                addButton,
                new Label("Policy"),
                policyBox,
                new Label("Queue"),
                queueView,
                startCounters,
                stopCounters,
                statsLabel
        );

        layout.setStyle("-fx-padding: 15");

        stage.setScene(new Scene(layout, 420, 600));
        stage.setTitle("Smart Queue System");
        stage.show();
    }

    private void refreshQueue() {
        queueView.getItems().clear();
        List<Customer> snapshot = queueManager.getQueueSnapshot();
        for (Customer c : snapshot) {
            queueView.getItems().add(
                    c.getId() + " " + c.getName() +
                            " (P:" + c.getPriorityLevel() + ")"
            );
        }
    }

    private void startStatsUpdater() {
        Thread t = new Thread(() -> {
            while (true) {
                Platform.runLater(() -> statsLabel.setText(
                        "Total Served: " + queueManager.getTotalCustomersServed()
                                + " | Avg Time: "
                                + String.format("%.2f", queueManager.getAverageServiceTime())
                ));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        t.setDaemon(true);
        t.start();
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR, msg);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
