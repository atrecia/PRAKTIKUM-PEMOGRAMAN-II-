package com.example.module7.controller;

import com.example.module7.model.Book;
import com.example.module7.model.Customer;
import com.example.module7.model.Sale;
import com.example.module7.service.BookService;
import com.example.module7.service.CustomerService;
import com.example.module7.service.SaleService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class SaleController {
    @FXML private ComboBox<Customer> customerComboBox;
    @FXML private ComboBox<Book> bookComboBox;
    @FXML private TextField quantityField;
    @FXML private DatePicker datePicker;

    @FXML private TableView<Sale> saleTable;
    @FXML private TableColumn<Sale, String> customerColumn;
    @FXML private TableColumn<Sale, String> bookColumn;
    @FXML private TableColumn<Sale, Integer> quantityColumn;
    @FXML private TableColumn<Sale, Double> totalColumn;
    @FXML private TableColumn<Sale, LocalDate> dateColumn;

    private final SaleService saleService = new SaleService();
    private final CustomerService customerService = new CustomerService();
    private final BookService bookService = new BookService();

    @FXML
    public void initialize() {
        customerColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        bookColumn.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        totalColumn.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("saleDate"));

        refreshData();

        saleTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, selectedSale) -> {
                    if (selectedSale != null) {
                        quantityField.setText(String.valueOf(selectedSale.getQuantity()));
                        datePicker.setValue(selectedSale.getSaleDate());

                        customerComboBox.getItems().stream()
                                .filter(c -> c.getCustomerId() == selectedSale.getCustomerId())
                                .findFirst()
                                .ifPresent(customerComboBox::setValue);

                        bookComboBox.getItems().stream()
                                .filter(b -> b.getBookId() == selectedSale.getBookId())
                                .findFirst()
                                .ifPresent(bookComboBox::setValue);
                    }
                }
        );
    }

    public void refreshData() {
            customerComboBox.setItems(customerService.findAllCustomers());
        bookComboBox.setItems(bookService.findAllBooks());
        saleTable.setItems(saleService.findAllSales());
    }

    private void clearFields() {
        customerComboBox.setValue(null);
        bookComboBox.setValue(null);
        quantityField.clear();
        datePicker.setValue(null);
        saleTable.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleAddSale() {
        try {
            Customer customer = customerComboBox.getValue();
            Book book = bookComboBox.getValue();
            if (customer == null || book == null) {
                showAlert("Validation Error", "Please select both customer and book.");
                return;
            }

            int quantity = Integer.parseInt(quantityField.getText());
            double totalPrice = book.getPrice() * quantity;
            LocalDate saleDate = datePicker.getValue() != null ? datePicker.getValue() : LocalDate.now();

                Sale sale = new Sale(0, customer.getCustomerId(), book.getBookId(), quantity, totalPrice, saleDate, customer.getName(), book.getTitle());
            saleService.addSale(sale);
            refreshData();
            clearFields();
        } catch (NumberFormatException e) {
            showAlert("Input Error", "Quantity must be a valid number.");
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        }
    }

    @FXML
    private void handleEditSale() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Selection Error", "Please select a sale from the table to edit.");
            return;
        }

        try {
            Customer customer = customerComboBox.getValue();
            Book book = bookComboBox.getValue();
            if (customer == null || book == null) {
                showAlert("Validation Error", "Please select both customer and book.");
                return;
            }

            int quantity = Integer.parseInt(quantityField.getText());
            double totalPrice = book.getPrice() * quantity;

            selected.setCustomerId(customer.getCustomerId());
            selected.setBookId(book.getBookId());
            selected.setQuantity(quantity);
            selected.setTotalPrice(totalPrice);
            selected.setSaleDate(datePicker.getValue());

            saleService.updateSale(selected);
            refreshData();
            clearFields();
        } catch (NumberFormatException e) {
            showAlert("Input Error", "Quantity must be a valid number.");
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        }
    }

    @FXML
    private void handleDeleteSale() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Selection Error", "Please select a sale from the table to delete.");
            return;
        }

        saleService.deleteSale(selected.getSaleId());
        refreshData();
        clearFields();
    }
}