package controller;

import database.DBUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.FoodItem;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MainController {
    @FXML private TableView<FoodItem> tableView;
    @FXML private TableColumn<FoodItem, Integer> colId;
    @FXML private TableColumn<FoodItem, String> colName;
    @FXML private TableColumn<FoodItem, String> colCategory;
    @FXML private TableColumn<FoodItem, Integer> colQuantity;
    @FXML private TableColumn<FoodItem, String> colExpiry;

    @FXML private TextField nameField;
    @FXML private TextField categoryField;
    @FXML private TextField quantityField;
    @FXML private TextField expiryDateField;
    @FXML private Button addButton;
    @FXML private Button deleteButton;

    private final ObservableList<FoodItem> items = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        setupTableColumns();
        tableView.setItems(items);
        refreshTable();
    }

    private void setupTableColumns() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colExpiry.setCellValueFactory(new PropertyValueFactory<>("expiryDate"));
    }

    @FXML
    private void handleAdd() {
        String name = nameField.getText() == null ? "" : nameField.getText().trim();
        String category = categoryField.getText() == null ? "" : categoryField.getText().trim();
        String quantityText = quantityField.getText() == null ? "0" : quantityField.getText().trim();
        String expiry = expiryDateField.getText() == null ? "" : expiryDateField.getText().trim();

        int quantity;
        try {
            quantity = Integer.parseInt(quantityText);
        } catch (NumberFormatException e) {
            quantity = 0;
        }

        if (name.isEmpty()) {
            return;
        }

        try (Connection connection = DBUtil.getConnection()) {
            DBUtil.insertFoodItem(connection, name, category, quantity, expiry);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert item", e);
        }

        clearInputFields();
        refreshTable();
    }

    @FXML
    private void handleDelete() {
        FoodItem selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        try (Connection connection = DBUtil.getConnection()) {
            DBUtil.deleteFoodItemById(connection, selected.getId());
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete item", e);
        }
        refreshTable();
    }

    private void refreshTable() {
        items.clear();
        try (Connection connection = DBUtil.getConnection(); ResultSet rs = DBUtil.selectAllFoodItems(connection)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String category = rs.getString("category");
                int quantity = rs.getInt("quantity");
                String expiry = rs.getString("expiry_date");
                items.add(new FoodItem(id, name, category, quantity, expiry));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load items", e);
        }
    }

    private void clearInputFields() {
        nameField.clear();
        categoryField.clear();
        quantityField.clear();
        expiryDateField.clear();
    }
}


