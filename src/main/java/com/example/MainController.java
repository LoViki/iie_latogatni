/*
* File: MainController.java
* Author: Lovas Viktor
* Copyright: 2026, Lovas Viktor
* Group: Szoft II-E
* Date: 2026-12-22
* Github: https://github.com/LoViki/iie_latogatni.git
* Licenc: MIT
*/

package com.example;

import java.util.ArrayList;
import java.util.List;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    @FXML
    private TableView<City> cityTable;
    
    @FXML
    private TableColumn<City, String> nameCol;

    @FXML
    private TableColumn<City, String> countyCol;

    @FXML
    private TableColumn<City, Double> areaCol;

    @FXML
    private TableColumn<City, Integer> populationCol;

    @FXML
    void initialize(){
        System.out.println("Működik...");

        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        countyCol.setCellValueFactory(new PropertyValueFactory<>("county"));
        areaCol.setCellValueFactory(new PropertyValueFactory<>("area"));
        populationCol.setCellValueFactory(new PropertyValueFactory<>("population"));
        
        List<City> cityList = new ArrayList<>();
        cityList.add(new City("Székesfehérvár", "Fejér", 170.89, 95545));
        cityList.add(new City("Szombathely", "Vas", 97.5, 78324));
        cityList.add(new City("Sopron", "Győr-Moson-Sopron", 169.04, 62900));
        cityList.add(new City("Zalaegerszeg", "Zala", 102.42, 55470));
        cityList.add(new City("Sárvár", "Vas", 64.65, 15072));
        cityList.add(new City("Lenti", "Zala", 73.79, 7348));
        cityList.add(new City("Zalakaros", "Zala", 	17.17, 1936));
        // cityList.add(new City("Mezőtúr", "Jász-Nagykun Szolnok", 8.25, 17000));

        cityTable.getItems().addAll(cityList);
    }


    @FXML
    void onClickAboutBtn(ActionEvent event) {
        Alert a = new Alert(AlertType.INFORMATION);
        // a.setWidth(500.0);
        a.setTitle("Névjegy");
        a.setHeaderText("latogatni");
        a.setContentText(
            "latogatni 1.0\n" + 
            "Szoft II-E\n" + 
            "Licenc: MIT\n" + 
            "JavaFX\nKészült: 2026-12-22\n" +
            "készítette: Lovas Viktor");
        a.getDialogPane().setPrefWidth(420);
        a.getDialogPane().setPrefHeight(300);
        a.initOwner(App.currentStage);
        a.show();
    }

    
    @FXML
    void onClickExitBtn(ActionEvent event) {
        Platform.exit();
    }

}
