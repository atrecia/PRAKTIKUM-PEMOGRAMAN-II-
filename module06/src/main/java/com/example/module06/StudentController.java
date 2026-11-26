package com.example.module06;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;


public class StudentController {
    @FXML
    private TableView<Student> studentTable;

    @FXML
    private TableColumn<Student, String> studentIdCol;

    @FXML
    private TableColumn<Student, String> nameCol;

    @FXML
    public void initialize(){


        studentIdCol.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        ObservableList<Student> studentList = FXCollections.observableArrayList(
                new Student(1, "Naila", "2510817120014"),
                new Student(2, "Naily", "2510817120013"),
                new Student(3, "Atres", "2510817120012"),
                new Student(4, "Atris", "2510817120011"),
                new Student(5, "Cia", "2510817120010"),
                new Student(6, "Rahma", "2510817120009"),
                new Student(7, "Rahmi", "2510817120008"),
                new Student(8, "Queen", "2510817120007"),
                new Student(9, "King", "2510817120006"),
                new Student(10, "Ratres", "2510817120005")
        );
        studentTable.setItems(studentList);
    }

}

