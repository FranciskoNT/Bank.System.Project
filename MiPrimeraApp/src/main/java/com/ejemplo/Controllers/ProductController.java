package com.ejemplo.Controllers;

import com.ejemplo.Models.Product;
import com.ejemplo.Dao.ProductDAO;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ProductController {

    @FXML private TableView<Product> productsTable;
    @FXML private TableColumn<Product, Integer> colId;
    @FXML private TableColumn<Product, String> colName;
    @FXML private TableColumn<Product, Double> colPrice;
    @FXML private TableColumn<Product, Integer> colQuantity;

    @FXML private TextField txtName;
    @FXML private TextField txtPrice;
    @FXML private TextField txtQuantity;

    private final ProductDAO dao = new ProductDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        productsTable.getSelectionModel().selectedItemProperty().addListener((obs, last, selected) -> {

            if (selected != null) {
                txtName.setText(selected.getName());
                txtPrice.setText(String.valueOf(selected.getPrice()));
                txtQuantity.setText(String.valueOf(selected.getQuantity()));
            }
        });
        loadData();
    }
    // Data loading
    public void loadData() {
        productsTable.setItems(
            FXCollections.observableArrayList(dao.getAllProducts())
        );
    }

    // Validar campos
    public void validateFields() {
        // Validate if the fields are empty
        if (txtName.getText().isBlank() ||
            txtPrice.getText().isBlank() ||
            txtQuantity.getText().isBlank()) {

            throw new IllegalArgumentException(
                "All fields are required"
            );
        }
        // Validate the name length
        if (txtName.getText().length() > 30 ||
            txtName.getText().length() < 3) {

            throw new IllegalArgumentException(
                "Invalid name length, it must be between 3 and 30 characters"
            );
        }

        // Transform the price and quantity to their respective types
        Double price;
        int quantity;

        try {
            price = Double.parseDouble(txtPrice.getText());
            quantity = Integer.parseInt(txtQuantity.getText());

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "The price and quantity must be numeric values"
            );
        }

        // Validate the price and quantity values
        if (price <= 0 || quantity <= 0) {
            throw new IllegalArgumentException(
                "The price and quantity must be positive values"
            );
        }
    }

    // Show alerts
    public void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Important");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Create product
    public void create() {
        try {
            validateFields();
            Product product = new Product(
                txtName.getText(),
                Double.parseDouble(txtPrice.getText()),
                Integer.parseInt(txtQuantity.getText())
            );

            if (!dao.insertProduct(product)) {
                showAlert("Something went wrong, the product could not be created");
                return;
            }
            showAlert("Product created successfully");
            loadData();
            txtName.clear();
            txtPrice.clear();
            txtQuantity.clear();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert(e.getMessage());

        }
    }
    // Update product
    public boolean update() {
        Product product = productsTable.getSelectionModel().getSelectedItem();
        if (product == null) {
            showAlert("Select a product to update");
            return false;
        }
        try {
            validateFields();
            Product newProduct = new Product(
                product.getId(),
                txtName.getText(),
                Double.parseDouble(txtPrice.getText()),
                Integer.parseInt(txtQuantity.getText())
            );

            if(dao.updateProduct(newProduct)) {
                showAlert("Product updated successfully");
                loadData();
                clearFields();
            }
            return true;
        } catch (Exception e) {
            showAlert(e.getMessage());
            return false;
        }
    }

    // Delete product
    public boolean delete() {
        Product product = productsTable.getSelectionModel().getSelectedItem();
        if (product == null) {
            showAlert("Select a product to delete");
            return false;
        }
        if(dao.deleteProduct(product.getId())) {
            showAlert("Product deleted successfully");
            loadData();
            clearFields();
        }
        return true;
    }

    public void clearFields() {
        txtName.clear();
        txtPrice.clear();
        txtQuantity.clear();
    }
}
