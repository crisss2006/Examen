package org.duoc.examen.views;

import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.duoc.examen.HelloApplication;
import org.duoc.examen.controller.DatabaseConnection;
import org.duoc.examen.model.Auto;
import org.duoc.examen.model.Vehiculo;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ComprarVehiculo {

    public void ComprarVehiculos(Stage stage) {
        ObservableList<Vehiculo> listaVehiculos = FXCollections.observableArrayList();
        TableView<Vehiculo> tablaAutos = new TableView<>();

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

        tablaAutos.getColumns().addAll(colId, colTipo, colMarca, colModelo, colAnio, colPrecio, colStock, colPuertas);
        tablaAutos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tablaAutos.setItems(listaVehiculos);

        cargarAutos(listaVehiculos);

        Button btnComprar = new Button("Vender");
        Label lblComprar = new Label();

        btnComprar.setOnAction(event -> {
            Vehiculo auto = tablaAutos.getSelectionModel().getSelectedItem();

            try (Connection con = DatabaseConnection.getConnection()) {
                String sql = "update producto set stock = stock - 1 where id = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, auto.getId());
                pst.executeUpdate();

                lblComprar.setText(auto.getMarca() + " " + auto.getModelo() + " vendido por $" + auto.getPrecio());

                cargarAutos(listaVehiculos);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });

        Button btnVolver = new Button("Volver");

        btnVolver.setOnAction(event -> {
            HelloApplication helloApplication = new HelloApplication();
            try {
                helloApplication.start(stage);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        VBox boxPrincipal = new VBox(10, tablaAutos, btnComprar, lblComprar, btnVolver);
        boxPrincipal.setPadding(new Insets(35));

        Scene scene = new Scene(boxPrincipal, 900, 550);
        stage.setTitle("Ventas Vehiculos");
        stage.setScene(scene);
        stage.show();
    }

    private void cargarAutos(ObservableList<Vehiculo> listaAutos) {
        listaAutos.clear();
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "select * from producto where tipo = 'Auto'";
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
                int puertas = rs.getInt("puertas");

                listaAutos.add(new Auto(id, tipo, marca, modelo, anio, precio, stock, puertas));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}