package com.iucosoft.practika;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.effect.InnerShadow;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.paint.Color;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class Main2 extends Application {
    private static List<Achizitie> achizitii = new ArrayList<>();
    private static List<Angajat> angajati = new ArrayList<>();
    private static final String FILE_NAME = "Achizitii.txt";
    private Button addButton;
    private Button deleteButton;
    private Button showButton;
    private Button modifyButton;
    private Button maxAchSumButton;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Management Achiziții");

        readFromFile();

        paginaHome(primaryStage);

        primaryStage.show();
    }

    private void paginaHome(Stage primaryStage) {


        setButtons(primaryStage);
        primaryStage.show();

    }

    private Button createButton(String title) {
        Button button = new Button();
        button.setText(title);
        return button;
    }

    private void setButtons(Stage primaryStage) {
        GridPane btnPane = new GridPane();
        btnPane.setVgap(30);
        btnPane.setHgap(50);
        btnPane.setPadding(new Insets(30));

        InnerShadow innerShadow = new InnerShadow();
        innerShadow.setColor(Color.LIGHTGRAY);
        innerShadow.setRadius(10.0);

        Label menuLabel = new Label("                 Meniu                   ");
        menuLabel.setStyle("-fx-font-size: 25px; -fx-text-fill: #36454F; " +
                "-fx-font-weight: bold;");

        addButton = createButton("             Adăugare Achiziție            ");
        addButton.setStyle("-fx-font-size: 18px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F; " +
                "-fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");
        addButton.setMinWidth(70);
        addButton.setMinHeight(50);
        addButton.setEffect(innerShadow);

        deleteButton = createButton("              Ștergere Achiziție             ");
        deleteButton.setStyle("-fx-font-size: 18px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F;" +
                " -fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");
        deleteButton.setMinWidth(70);
        deleteButton.setMinHeight(50);
        deleteButton.setEffect(innerShadow);

        modifyButton = createButton("             Modifică Achiziție             ");
        modifyButton.setStyle("-fx-font-size: 18px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F;" +
                " -fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");
        modifyButton.setMinWidth(70);
        modifyButton.setMinHeight(50);
        modifyButton.setEffect(innerShadow);

        showButton = createButton("               Afișare Achiziții               ");
        showButton.setStyle("-fx-font-size: 18px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F; " +
                "-fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");
        showButton.setMinWidth(70);
        showButton.setMinHeight(50);
        showButton.setEffect(innerShadow);

        maxAchSumButton = createButton("          Suma Maximă Lunară          ");
        maxAchSumButton.setStyle("-fx-font-size: 18px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F; " +
                "-fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");
        maxAchSumButton.setMinWidth(70);
        maxAchSumButton.setMinHeight(50);
        maxAchSumButton.setEffect(innerShadow);

        addButton.setOnAction(e -> showAdaugareAchizitie(primaryStage));
        deleteButton.setOnAction(e -> showStergereAchizitie(primaryStage));
        showButton.setOnAction(e -> showAfisareAchizitii(primaryStage));
        modifyButton.setOnAction(e -> showModificaAchizitie(primaryStage));
        maxAchSumButton.setOnAction(e -> showCalculareSuma(primaryStage));


        btnPane.add(menuLabel, 9,5);
        btnPane.add(addButton, 9, 6);
        btnPane.add(deleteButton, 9, 7);
        btnPane.add(modifyButton, 9, 8);
        btnPane.add(showButton, 9, 9);
        btnPane.add(maxAchSumButton, 9, 10);

        btnPane.setStyle("-fx-background-image: url('file:/C:/Users/vladu/OneDrive/Desktop/practika/back_img.jpg'); " +
                "-fx-background-size: cover; " +
                "-fx-background-position: center center;");

        Scene scene = new Scene(btnPane, 1200, 800);
        primaryStage.setScene(scene);
    }


    private void showAdaugareAchizitie(Stage primaryStage) {
        GridPane grid = new GridPane();
        grid.setVgap(25);
        grid.setHgap(43);
        grid.setPadding(new Insets(20));

        Label subdiviziuneLabel = new Label("Denumire subdiviziune:");
        subdiviziuneLabel.setStyle("-fx-font-size: 15px;");
        TextField subdiviziuneField = new TextField();

        Label adresaLabel = new Label("Adresă subdiviziune:");
        adresaLabel.setStyle("-fx-font-size: 15px;");
        TextField adresaField = new TextField();

        Label telefonLabel = new Label("Telefon subdiviziune:");
        telefonLabel.setStyle("-fx-font-size: 15px;");
        TextField telefonField = new TextField();

        Label angajatLabel = new Label("Nume angajat:");
        angajatLabel.setStyle("-fx-font-size: 15px;");
        TextField angajatField = new TextField();

        Label sumaAngajatLabel = new Label("Sumă maximă lunară angajat:");
        sumaAngajatLabel.setStyle("-fx-font-size: 15px;");
        TextField sumaAngajatField = new TextField();

        Label categorieLabel = new Label("Denumire categorie cheltuieli:");
        categorieLabel.setStyle("-fx-font-size: 15px;");
        TextField categorieField = new TextField();

        Label descriereCategorieLabel = new Label("Descriere categorie cheltuieli:");
        descriereCategorieLabel.setStyle("-fx-font-size: 15px;");
        TextField descriereCategorieField = new TextField();

        Label sumaCategorieLabel = new Label("Sumă maximă lunară categorie cheltuieli:");
        sumaCategorieLabel.setStyle("-fx-font-size: 15px;");
        TextField sumaCategorieField = new TextField();

        Label dataLabel = new Label("Data achiziției:");
        dataLabel.setStyle("-fx-font-size: 15px;");
        TextField dataField = new TextField();

        Label sumaAchizitieLabel = new Label("Sumă achiziție:");
        sumaAchizitieLabel.setStyle("-fx-font-size: 15px;");
        TextField sumaAchizitieField = new TextField();

        Button adaugaButton = new Button("Adaugă Achiziție");
        adaugaButton.setStyle("-fx-font-size: 10px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F; " +
                "-fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");
        adaugaButton.setMinWidth(70);
        adaugaButton.setMinHeight(50);

        adaugaButton.setOnAction(e -> {
            try {
                String telefon = telefonField.getText();
                if (!telefon.matches("\\d{9}")) {
                    throw new IllegalArgumentException("Telefonul trebuie să conțină exact 9 cifre.");
                }

                String data = dataField.getText();
                DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate parsedDate = LocalDate.parse(data, dateFormatter);
                LocalDate startDate = LocalDate.of(1999, 1, 1);
                LocalDate endDate = LocalDate.of(2025, 12, 31);
                if (parsedDate.isBefore(startDate) || parsedDate.isAfter(endDate)) {
                    throw new IllegalArgumentException("Data trebuie să fie între 1999 și 2025.");
                }

                adaugaAchizitie(
                        subdiviziuneField.getText(), adresaField.getText(), telefon,
                        angajatField.getText(), Double.parseDouble(sumaAngajatField.getText()),
                        categorieField.getText(), descriereCategorieField.getText(),
                        Double.parseDouble(sumaCategorieField.getText()), data,
                        Double.parseDouble(sumaAchizitieField.getText())
                );
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Format incorect", "Suma trebuie să fie un număr valid.");
            } catch (DateTimeParseException ex) {
                showAlert(Alert.AlertType.ERROR, "Format incorect", "Data trebuie să fie în formatul YYYY-MM-DD.");
            } catch (IllegalArgumentException ex) {
                showAlert(Alert.AlertType.ERROR, "Valoare incorectă", ex.getMessage());
            }
        });

        Button homeButton = new Button("Home");
        homeButton.setStyle("-fx-font-size: 10px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F; " +
                "-fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");

        homeButton.setMinWidth(70);
        homeButton.setMinHeight(50);
        homeButton.setOnAction(e -> paginaHome(primaryStage));

        grid.add(subdiviziuneLabel, 9, 2);
        grid.add(subdiviziuneField, 10, 2);
        grid.add(adresaLabel, 9, 3);
        grid.add(adresaField, 10, 3);
        grid.add(telefonLabel, 9, 4);
        grid.add(telefonField, 10, 4);
        grid.add(angajatLabel, 9, 5);
        grid.add(angajatField, 10, 5);
        grid.add(sumaAngajatLabel, 9, 6);
        grid.add(sumaAngajatField, 10, 6);
        grid.add(categorieLabel, 9, 7);
        grid.add(categorieField, 10, 7);
        grid.add(descriereCategorieLabel, 9, 8);
        grid.add(descriereCategorieField, 10, 8);
        grid.add(sumaCategorieLabel, 9, 9);
        grid.add(sumaCategorieField, 10, 9);
        grid.add(dataLabel, 9, 10);
        grid.add(dataField, 10, 10);
        grid.add(sumaAchizitieLabel, 9, 11);
        grid.add(sumaAchizitieField, 10, 11);
        grid.add(adaugaButton, 9, 12);
        grid.add(homeButton, 10, 12);

        grid.setStyle("-fx-background-image: url('file:/C:/Users/vladu/OneDrive/Desktop/floricele.jpg'); " +
                "-fx-background-size: cover; " +
                "-fx-background-position: center center;");

        Scene scene = new Scene(grid, 1200, 800);

        primaryStage.setScene(scene);
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private TableView<Achizitie> createTableView() {
        TableView<Achizitie> tableView = new TableView<>();
        tableView.setItems(FXCollections.observableArrayList(achizitii));
        tableView.setMinHeight(600);
        tableView.setMinWidth(600);

        TableColumn<Achizitie, String> subdiviziuneCol = new TableColumn<>("Subdiviziune");
        subdiviziuneCol.setCellValueFactory(new PropertyValueFactory<>("denumire"));

        TableColumn<Achizitie, String> adresaCol = new TableColumn<>("Adresă");
        adresaCol.setCellValueFactory(new PropertyValueFactory<>("adresa"));

        TableColumn<Achizitie, String> telefonCol = new TableColumn<>("Telefon");
        telefonCol.setCellValueFactory(new PropertyValueFactory<>("telefon"));

        TableColumn<Achizitie, String> angajatCol = new TableColumn<>("Angajat");
        angajatCol.setCellValueFactory(new PropertyValueFactory<>("angajat"));

        TableColumn<Achizitie, Double> sumaAngajatCol = new TableColumn<>("Sumă Angajat");
        sumaAngajatCol.setCellValueFactory(new PropertyValueFactory<>("sumaMaximaLunaraAngajat"));

        TableColumn<Achizitie, String> categorieCol = new TableColumn<>("Categorie");
        categorieCol.setCellValueFactory(new PropertyValueFactory<>("denumireCategorie"));

        TableColumn<Achizitie, String> descriereCategorieCol = new TableColumn<>("Descriere Categorie");
        descriereCategorieCol.setCellValueFactory(new PropertyValueFactory<>("descriereCategorie"));

        TableColumn<Achizitie, Double> sumaCategorieCol = new TableColumn<>("Sumă Categorie");
        sumaCategorieCol.setCellValueFactory(new PropertyValueFactory<>("sumaMaximaLunaraCategorie"));

        TableColumn<Achizitie, String> dataCol = new TableColumn<>("Data");
        dataCol.setCellValueFactory(new PropertyValueFactory<>("data"));

        TableColumn<Achizitie, Double> sumaAchizitieCol = new TableColumn<>("Sumă Achiziție");
        sumaAchizitieCol.setCellValueFactory(new PropertyValueFactory<>("suma"));

        tableView.getColumns().addAll(subdiviziuneCol, adresaCol, telefonCol, angajatCol, sumaAngajatCol, categorieCol, descriereCategorieCol, sumaCategorieCol, dataCol, sumaAchizitieCol);

        return tableView;
    }

    private void showAfisareAchizitii(Stage primaryStage) {
        VBox vBox = new VBox(10);
        vBox.setPadding(new Insets(20));
        vBox.setStyle("-fx-background-image: url('file:/C:/Users/vladu/OneDrive/Desktop/floricele.jpg'); " +
                "-fx-background-size: cover; " +
                "-fx-background-position: center center;");

        if (achizitii.isEmpty()) {
            vBox.getChildren().add(new Label("Nu există achiziții înregistrate."));
        } else {
            TableView<Achizitie> tableView = createTableView();
            vBox.getChildren().add(tableView);

        }

        Button homeButton = new Button("Home");
        homeButton.setStyle("-fx-font-size: 10px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F; " +
                "-fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");
        homeButton.setOnAction(e -> paginaHome(primaryStage));
        vBox.getChildren().add(homeButton);

        Scene scene = new Scene(vBox, 1200, 800);
        primaryStage.setScene(scene);
    }

    private void showModificaAchizitie(Stage primaryStage) {
        VBox pane = new VBox(10);
        pane.setPadding(new Insets(20));

        pane.setStyle("-fx-background-image: url('file:/C:/Users/vladu/OneDrive/Desktop/floricele.jpg'); " +
                "-fx-background-size: cover; " +
                "-fx-background-position: center center;");

        Label lblTitlu = new Label("Modificare Achiziție");
        lblTitlu.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        pane.getChildren().add(lblTitlu);

        if (achizitii.isEmpty()) {
            pane.getChildren().add(new Label("Nu există achiziții înregistrate."));
        } else {
            Label lblSelect = new Label("Selectați achiziția de modificat:");
            lblSelect.setStyle("-fx-font-size: 15px;");
            pane.getChildren().add(lblSelect);

            TableView<Achizitie> tableView = createTableView();
            pane.getChildren().add(tableView);

            Button modificaButton = new Button("Modifică Achiziția Selectată");
            modificaButton.setStyle("-fx-font-size: 10px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F; " +
                    "-fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");

            modificaButton.setOnAction(e -> {
                Achizitie selectedAchizitie = tableView.getSelectionModel().getSelectedItem();
                if (selectedAchizitie != null) {
                    showEditAchizitieForm(primaryStage, selectedAchizitie);
                }
            });

            pane.getChildren().add(modificaButton);
        }

        Button homeButton = new Button("Home");
        homeButton.setStyle("-fx-font-size: 10px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F; " +
                "-fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");
        homeButton.setOnAction(e -> paginaHome(primaryStage));
        pane.getChildren().add(homeButton);

        Scene scene = new Scene(pane, 1200, 800);
        primaryStage.setScene(scene);
    }

    private void showEditAchizitieForm(Stage primaryStage, Achizitie achizitie) {
        VBox pane = new VBox(10);
        pane.setPadding(new Insets(20));
        pane.setStyle("-fx-background-image: url('file:/C:/Users/vladu/OneDrive/Desktop/floricele.jpg'); " +
                "-fx-background-size: cover; " +
                "-fx-background-position: center center;");

        Label lblTitlu = new Label("Editare Achiziție");
        lblTitlu.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        pane.getChildren().add(lblTitlu);

        // --- câmpuri ---
        TextField numeSubdiviziuneField = new TextField(achizitie.getDenumire());
        numeSubdiviziuneField.setPromptText("Nume Subdiviziune");

        TextField adresaSubdiviziuneField = new TextField(achizitie.getAdresa());
        adresaSubdiviziuneField.setPromptText("Adresa Subdiviziune");

        TextField telefonSubdiviziuneField = new TextField(achizitie.getTelefon());
        telefonSubdiviziuneField.setPromptText("Telefon Subdiviziune");

        TextField angajatSubdiviziuneField = new TextField(achizitie.getAngajat());
        angajatSubdiviziuneField.setPromptText("Angajat Subdiviziune");

        TextField sumaAchizitieField = new TextField(String.valueOf(achizitie.getSuma()));
        sumaAchizitieField.setPromptText("Suma Achiziție");

        TextField dataAchizitieiField = new TextField(achizitie.getData());
        dataAchizitieiField.setPromptText("Data Achiziției");

        TextField categorieField = new TextField(achizitie.getDenumireCategorie());
        categorieField.setPromptText("Categorie Achiziției");

        TextField descriereCategorieField = new TextField(achizitie.getDescriereCategorie());
        descriereCategorieField.setPromptText("Descriere Categorie Achiziției");

        TextField sumaCategorieField = new TextField(String.valueOf(achizitie.getSumaMaximaLunaraCategorie()));
        sumaCategorieField.setPromptText("Suma Categorie Achiziției");

        TextField sumaAngajatField = new TextField(String.valueOf(achizitie.getSumaMaximaLunaraAngajat()));
        sumaAngajatField.setPromptText("Suma Angajat Achiziției");

        // --- buton salvare ---
        Button saveButton = new Button("Save");
        saveButton.setStyle("-fx-font-size: 10px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F; " +
                "-fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");
        saveButton.setOnAction(e -> {
            try {
                // validare telefon
                String telefon = telefonSubdiviziuneField.getText();
                if (!telefon.matches("\\d{9}")) {
                    throw new IllegalArgumentException("Telefonul trebuie să conțină exact 9 cifre.");
                }

                // validare dată
                String data = dataAchizitieiField.getText();
                DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate parsedDate = LocalDate.parse(data, dateFormatter);
                LocalDate startDate = LocalDate.of(1999, 1, 1);
                LocalDate endDate = LocalDate.of(2025, 12, 31);
                if (parsedDate.isBefore(startDate) || parsedDate.isAfter(endDate)) {
                    throw new IllegalArgumentException("Data trebuie să fie între 1999 și 2025.");
                }

                // ✅ actualizare obiect existent
                achizitie.setData(data);
                achizitie.setSuma(Double.parseDouble(sumaAchizitieField.getText()));

                achizitie.getSubdiviziune().setDenumire(numeSubdiviziuneField.getText());
                achizitie.getSubdiviziune().setAdresa(adresaSubdiviziuneField.getText());
                achizitie.getSubdiviziune().setTelefon(telefon);
                achizitie.getSubdiviziune().getAngajat().setNume(angajatSubdiviziuneField.getText());
                achizitie.getSubdiviziune().getAngajat().setSumaMaximaLunara(Double.parseDouble(sumaAngajatField.getText()));

                achizitie.getCategorie().setDenumire(categorieField.getText());
                achizitie.getCategorie().setDescriere(descriereCategorieField.getText());
                achizitie.getCategorie().setSumaMaximaLunara(Double.parseDouble(sumaCategorieField.getText()));

                // confirmare
                showAlert(Alert.AlertType.INFORMATION, "Succes", "Achiziția a fost actualizată!");

                // revenire la listă
                showModificaAchizitie(primaryStage);

            } catch (DateTimeParseException ex) {
                showAlert(Alert.AlertType.ERROR, "Format incorect", "Data trebuie să fie în formatul YYYY-MM-DD.");
            } catch (IllegalArgumentException ex) {
                showAlert(Alert.AlertType.ERROR, "Valoare incorectă", ex.getMessage());
            }
        });

        // --- buton back ---
        Button backButton = new Button("Home");
        backButton.setStyle("-fx-font-size: 10px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F; " +
                "-fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");
        backButton.setOnAction(e -> showModificaAchizitie(primaryStage));

        pane.getChildren().addAll(
                numeSubdiviziuneField,
                adresaSubdiviziuneField,
                telefonSubdiviziuneField,
                angajatSubdiviziuneField,
                sumaAchizitieField,
                dataAchizitieiField,
                categorieField,
                descriereCategorieField,
                sumaCategorieField,
                sumaAngajatField,
                saveButton,
                backButton
        );

        Scene scene = new Scene(pane, 1200, 800);
        primaryStage.setScene(scene);
    }



    private void showStergereAchizitie(Stage primaryStage) {
        VBox pane = new VBox(10);
        pane.setPadding(new Insets(20));

        pane.setStyle("-fx-background-image: url('file:/C:/Users/vladu/OneDrive/Desktop/practika/floricele.jpg'); " +
                "-fx-background-size: cover; " +
                "-fx-background-position: center center;");

        Label lblTitlu = new Label("Ștergere Achiziție");
        lblTitlu.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        pane.getChildren().add(lblTitlu);

        if (achizitii.isEmpty()) {
            pane.getChildren().add(new Label("Nu există achiziții înregistrate."));
        } else {
            Label lblSelect = new Label("Selectați achiziția de șters:");
            lblSelect.setStyle("-fx-font-size: 15px;");
            pane.getChildren().add(lblSelect);

            TableView<Achizitie> tableView = createTableView();
            pane.getChildren().add(tableView);

            Button stergeButton = new Button("Șterge Achiziția Selectată");
            stergeButton.setStyle("-fx-font-size: 10px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F; " +
                    "-fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");
            stergeButton.setOnAction(e -> {
                Achizitie selectedAchizitie = tableView.getSelectionModel().getSelectedItem();
                if (selectedAchizitie != null) {
                    achizitii.remove(selectedAchizitie);
                    saveToFile();
                    showStergereAchizitie(primaryStage);
                }
            });

            pane.getChildren().add(stergeButton);
        }

        Button homeButton = new Button("Home");
        homeButton.setStyle("-fx-font-size: 10px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F; " +
                "-fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");
        homeButton.setOnAction(e -> paginaHome(primaryStage));
        pane.getChildren().add(homeButton);

        Scene scene = new Scene(pane, 1200, 800);
        primaryStage.setScene(scene);
    }

    private void showCalculareSuma(Stage primaryStage) {
        double sumaMaximaLunara = CalculatorSumaMaximaLunaraAngajati.calculeazaSumaMaximaLunara(angajati, achizitii);
        Label sumaLabel = new Label("Suma maximă lunară a angajaților: " + String.format("%.2f", sumaMaximaLunara));
        sumaLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");

        float mediaSalariilor = angajati.isEmpty() ? 0.0F : (float) angajati.stream()
                .mapToDouble(Angajat::getSumaMaximaLunara)
                .average()
                .orElse(0.0);
        Label mediaLabel = new Label("Media cheltuielilor maxime permise: " + String.format("%.2f", mediaSalariilor));
        mediaLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");

        VBox vBox = new VBox(20, sumaLabel, mediaLabel);
        vBox.setPadding(new Insets(20));
        vBox.setAlignment(Pos.CENTER);

        vBox.setStyle("-fx-background-image: url('file:/C:/Users/vladu/OneDrive/Desktop/floricele.jpg'); " +
                "-fx-background-size: cover; " +
                "-fx-background-position: center center;");

        Button homeButton = new Button("Home");
        homeButton.setStyle("-fx-font-size: 10px; -fx-background-color: #E6E6E6; -fx-text-fill: #36454F; " +
                "-fx-font-weight: bold; -fx-border-color: #36454F; -fx-border-width: 1px;");
        homeButton.setOnAction(e -> paginaHome(primaryStage));
        vBox.getChildren().add(homeButton);

        Scene scene = new Scene(vBox, 1200, 800);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Calculare Sumă Maximă");
        primaryStage.show();
    }

    private static void adaugaAchizitie(String denumireSubdiviziune, String adresaSubdiviziune,
                                        String telefonSubdiviziune, String numeAngajat, double sumaMaximaLunaraAngajat,
                                        String denumireCategorie, String descriereCategorie, double sumaMaximaLunaraCategorie,
                                        String dataAchizitie, double sumaAchizitie) {
        Angajat angajat = new Angajat(numeAngajat, sumaMaximaLunaraAngajat);
        angajati.add(angajat);
        Subdiviziune subdiviziune = new Subdiviziune(denumireSubdiviziune, adresaSubdiviziune, telefonSubdiviziune, angajat);
        CategorieCheltuieli categorie = new CategorieCheltuieli(denumireCategorie, descriereCategorie, sumaMaximaLunaraCategorie);
        Achizitie achizitie = new Achizitie(categorie, dataAchizitie, sumaAchizitie, subdiviziune);

        achizitii.add(achizitie);
        saveToFile();
    }

    private static void readFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 10) {
                    String denumireSubdiviziune = parts[0];
                    String adresaSubdiviziune = parts[1];
                    String telefonSubdiviziune = parts[2];
                    String numeAngajat = parts[3];
                    double sumaMaximaLunaraAngajat = Double.parseDouble(parts[4]);
                    String denumireCategorie = parts[5];
                    String descriereCategorie = parts[6];
                    double sumaMaximaLunaraCategorie = Double.parseDouble(parts[7]);
                    String dataAchizitie = parts[8];
                    double sumaAchizitie = Double.parseDouble(parts[9]);

                    Angajat angajat = new Angajat(numeAngajat, sumaMaximaLunaraAngajat);
                    angajati.add(angajat);
                    Subdiviziune subdiviziune = new Subdiviziune(denumireSubdiviziune, adresaSubdiviziune, telefonSubdiviziune, angajat);
                    CategorieCheltuieli categorie = new CategorieCheltuieli(denumireCategorie, descriereCategorie, sumaMaximaLunaraCategorie);
                    Achizitie achizitie = new Achizitie(categorie, dataAchizitie, sumaAchizitie, subdiviziune);

                    achizitii.add(achizitie);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Achizitie achizitie : achizitii) {
                writer.write(achizitie.getSubdiviziune().getDenumire() + ";" +
                        achizitie.getSubdiviziune().getAdresa() + ";" +
                        achizitie.getSubdiviziune().getTelefon() + ";" +
                        achizitie.getSubdiviziune().getAngajat().getNume() + ";" +
                        achizitie.getSubdiviziune().getAngajat().getSumaMaximaLunara() + ";" +
                        achizitie.getCategorie().getDenumire() + ";" +
                        achizitie.getCategorie().getDescriere() + ";" +
                        achizitie.getCategorie().getSumaMaximaLunara() + ";" +
                        achizitie.getData() + ";" +
                        achizitie.getSuma() + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

