package org.duoc.examen;

import javafx.application.Application;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.duoc.examen.controller.DatabaseConnection;
import org.duoc.examen.model.Auto;
import org.duoc.examen.model.Moto;
import org.duoc.examen.model.Vehiculo;
import org.duoc.examen.views.ComprarVehiculo;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        ObservableList<Vehiculo> listaVehiculos = FXCollections.observableArrayList();
        TableView<Vehiculo> tablaVehiculos = new TableView<>();

        TableColumn<Vehiculo, Integer> colId = new TableColumn<>("Id");
        colId.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));

        TableColumn<Vehiculo, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getTipo()));

        TableColumn<Vehiculo, String> colMarca = new TableColumn<>("Marca");
        colMarca.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getMarca()));

        TableColumn<Vehiculo, String> colModelo = new TableColumn<>("Modelo");
        colModelo.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getModelo()));

        TableColumn<Vehiculo, Integer> colAnio = new TableColumn<>("Año");
        colAnio.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getAnio()));

        TableColumn<Vehiculo, Integer> colPrecio = new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrecio()));

        TableColumn<Vehiculo, Integer> colStock = new TableColumn<>("Stock");
        colStock.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getStock()));

        TableColumn<Vehiculo, Integer> colPuertas = new TableColumn<>("Puertas");
        colPuertas.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPuertas()));

        TableColumn<Vehiculo, Integer> colCilindrada = new TableColumn<>("Cilindrada");
        colCilindrada.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getCilindrada()));

        tablaVehiculos.getColumns().addAll(colId, colTipo, colMarca, colModelo, colAnio, colPrecio, colStock, colPuertas, colCilindrada);

        tablaVehiculos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "select * from producto";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String tipo = rs.getString("tipo");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                int anio = rs.getInt("anio");
                int precio = rs.getInt("precio");
                int stock = rs.getInt("stock");

                if ("Auto".equals(tipo)) {
                    int puertas = rs.getInt("puertas");
                    listaVehiculos.add(new Auto(id, tipo, marca, modelo, anio, precio, stock, puertas));
                } else if ("Moto".equals(tipo)) {
                    int cilindrada = rs.getInt("cilindrada");
                    listaVehiculos.add(new Moto(id, tipo, marca, modelo, anio, precio, stock, cilindrada));
                }
            }
        }catch (SQLException e) {
            System.out.println("Error");

        }


        tablaVehiculos.setItems(listaVehiculos);



        VBox boxAuto = new VBox();
        Label lblAuto = new Label("Auto");
        RadioButton rbAuto = new RadioButton();
        boxAuto.getChildren().addAll(lblAuto, rbAuto);

        VBox boxMoto = new VBox();
        Label lblMoto = new Label("Moto");
        RadioButton rbMoto = new RadioButton();
        boxMoto.getChildren().addAll(lblMoto, rbMoto);

        ToggleGroup tgVehiculos = new ToggleGroup();
        rbAuto.setToggleGroup(tgVehiculos);
        rbMoto.setToggleGroup(tgVehiculos);

        HBox hbVehiculos = new HBox();
        hbVehiculos.getChildren().addAll(boxAuto, boxMoto);
        hbVehiculos.setSpacing(10);

        Label lblId = new Label("Id");
        TextField txtId = new TextField();
        txtId.setDisable(true);

        Label lblMarca = new Label("Marca");
        TextField txtMarca = new TextField();

        Label lblModelo = new Label("Modelo");
        TextField txtModelo = new TextField();

        Label lblAnio = new Label("Año");
        TextField txtAnio = new TextField();

        Label lblPrecio = new Label("Precio");
        TextField txtPrecio = new TextField();

        Label lblStock = new Label("Stock");
        TextField txtStock = new TextField();

        Label lblPuertas = new Label("Puertas");
        TextField txtPuertas = new TextField();

        Label lblCilindrada = new Label("Cilindrada");
        TextField txtCilindrada = new TextField();

        Button btnAgregar = new Button("Agregar");

        VBox boxForm = new VBox(8, lblId, txtId, hbVehiculos, lblMarca, txtMarca, lblModelo, txtModelo, lblAnio, txtAnio, lblPrecio, txtPrecio, lblStock, txtStock, lblPuertas, txtPuertas, lblCilindrada, txtCilindrada, btnAgregar);
        boxForm.setPadding(new Insets(35));




        tablaVehiculos.setOnMouseClicked(event -> {
            Vehiculo p = tablaVehiculos.getSelectionModel().getSelectedItem();
            txtId.setText(String.valueOf(p.getId()));
            txtMarca.setText(p.getMarca());
            txtModelo.setText(p.getModelo());
            txtAnio.setText(String.valueOf(p.getAnio()));
            txtPrecio.setText(String.valueOf(p.getPrecio()));
            txtStock.setText(String.valueOf(p.getStock()));
            txtPuertas.setText(String.valueOf(p.getPuertas()));
            txtCilindrada.setText(String.valueOf(p.getCilindrada()));

            if (p.getTipo().equals("Auto")) {
                rbAuto.setSelected(true);
            } else if (p.getTipo().equals("Moto")) {
                rbMoto.setSelected(true);
            }
        });


        Button btnUpdate = new Button("Actualizar");
        Button btnDelete = new Button("Eliminar");

        btnDelete.setOnAction(event -> {
            try (Connection con = DatabaseConnection.getConnection()) {
                String sql = "delete from producto where id = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, txtId.getText());
                pst.executeUpdate();

                tablaVehiculos.getItems().clear();
                sql = "select * from producto";
                pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String tipo = rs.getString("tipo");
                    String marca = rs.getString("marca");
                    String modelo = rs.getString("modelo");
                    int anio = rs.getInt("anio");
                    int precio = rs.getInt("precio");
                    int stock = rs.getInt("stock");

                    if ("Auto".equals(tipo)) {
                        int puertas = rs.getInt("puertas");
                        listaVehiculos.add(new Auto(id, tipo, marca, modelo, anio, precio, stock, puertas));
                    } else if ("Moto".equals(tipo)) {
                        int cilindrada = rs.getInt("cilindrada");
                        listaVehiculos.add(new Moto(id, tipo, marca, modelo, anio, precio, stock, cilindrada));
                    }

                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });


        btnAgregar.setOnAction(event -> {
            try (Connection con = DatabaseConnection.getConnection()) {
                String sql = "INSERT INTO producto (tipo, marca, modelo, anio, precio, stock, puertas, cilindrada) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);

                String tipo;
                int puertas = 0;
                int cilindrada = 0;

                if (rbAuto.isSelected()) {
                    tipo = "Auto";
                    puertas = Integer.parseInt(txtPuertas.getText());
                } else {
                    tipo = "Moto";
                    cilindrada = Integer.parseInt(txtCilindrada.getText());
                }

                pst.setString(1, tipo);
                pst.setString(2, txtMarca.getText());
                pst.setString(3, txtModelo.getText());
                pst.setInt(4, Integer.parseInt(txtAnio.getText()));
                pst.setInt(5, Integer.parseInt(txtPrecio.getText()));
                pst.setInt(6, Integer.parseInt(txtStock.getText()));
                pst.setInt(7, puertas);
                pst.setInt(8, cilindrada);

                pst.executeUpdate();

                tablaVehiculos.getItems().clear();
                sql = "SELECT * FROM producto";
                pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String t = rs.getString("tipo");
                    String marca = rs.getString("marca");
                    String modelo = rs.getString("modelo");
                    int anio = rs.getInt("anio");
                    int precio = rs.getInt("precio");
                    int stock = rs.getInt("stock");

                    if ("Auto".equals(t)) {
                        int p = rs.getInt("puertas");
                        listaVehiculos.add(new Auto(id, t, marca, modelo, anio, precio, stock, p));
                    } else if ("Moto".equals(t)) {
                        int c = rs.getInt("cilindrada");
                        listaVehiculos.add(new Moto(id, t, marca, modelo, anio, precio, stock, c));
                    }
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        });

        btnUpdate.setOnAction(event -> {
            try (Connection con = DatabaseConnection.getConnection()) {
                String sql = "update producto set tipo = ?, marca = ?, modelo = ?, anio = ?, precio = ?, stock = ?, puertas = ?, cilindrada = ? where id = ?";
                PreparedStatement pst = con.prepareStatement(sql);

                String tipo;
                int puertas = 0;
                int cilindrada = 0;

                if (rbAuto.isSelected()) {
                    tipo = "Auto";
                    puertas = Integer.parseInt(txtPuertas.getText());
                } else {
                    tipo = "Moto";
                    cilindrada = Integer.parseInt(txtCilindrada.getText());
                }

                pst.setString(1, tipo);
                pst.setString(2, txtMarca.getText());
                pst.setString(3, txtModelo.getText());
                pst.setInt(4, Integer.parseInt(txtAnio.getText()));
                pst.setInt(5, Integer.parseInt(txtPrecio.getText()));
                pst.setInt(6, Integer.parseInt(txtStock.getText()));
                pst.setInt(7, puertas);
                pst.setInt(8, cilindrada);
                pst.setInt(9, Integer.parseInt(txtId.getText()));

                pst.executeUpdate();

                tablaVehiculos.getItems().clear();
                sql = "SELECT * FROM producto";
                pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String t = rs.getString("tipo");
                    String marca = rs.getString("marca");
                    String modelo = rs.getString("modelo");
                    int anio = rs.getInt("anio");
                    int precio = rs.getInt("precio");
                    int stock = rs.getInt("stock");

                    if ("Auto".equals(t)) {
                        int p = rs.getInt("puertas");
                        listaVehiculos.add(new Auto(id, t, marca, modelo, anio, precio, stock, p));
                    } else if ("Moto".equals(t)) {
                        int c = rs.getInt("cilindrada");
                        listaVehiculos.add(new Moto(id, t, marca, modelo, anio, precio, stock, c));
                    }
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        });

        rbAuto.setOnAction(event -> {
            txtPuertas.setDisable(false);
            txtCilindrada.setDisable(true);
            txtCilindrada.setText("0");
        });

        rbMoto.setOnAction(event -> {
            txtPuertas.setDisable(true);
            txtCilindrada.setDisable(false);
            txtPuertas.setText("0");
        });

        Button btnComprar = new Button("Vender Vehiculo");

        btnComprar.setOnAction(event -> {
            ComprarVehiculo comprarVehiculo = new ComprarVehiculo();
            comprarVehiculo.ComprarVehiculos(stage);
        });



        HBox boxBotones = new HBox(10, btnUpdate, btnDelete);

        VBox container = new VBox(5,tablaVehiculos, boxBotones, btnComprar);
        container.setSpacing(10);
        HBox root = new HBox(30, container, boxForm);
        Scene scene = new Scene(root, 1000, 600);
        stage.setTitle("Creación de Vehiculos");
        stage.setScene(scene);
        stage.show();
    }
}
