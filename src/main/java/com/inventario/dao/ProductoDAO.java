package com.inventario.dao;

import com.inventario.db.ConexionDb;
import com.inventario.model.Producto;
import org.mariadb.jdbc.pool.Pool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    //CREATE
    public void crear(Producto p){
        String sql = "INSERT INTO productos (nombre, precio, cantidad) VALUES (?,?,?)";
        try (Connection con = ConexionDb.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, p.getNombre());
            ps.setInt(2, p.getCantidad());
            ps.setDouble(3, p.getPrecio());
            ps.executeUpdate();
        } catch (SQLException e){
            System.out.println("Error al crear:" + e.getMessage());
        }
    }

    //READ
    public List<Producto> listarTodos(){
        List<Producto> lista = new ArrayList<>();
        String sql = "Select * FROM productos";
        try (Connection con = ConexionDb.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()){
                lista.add(new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("cantidad")
                ));
            }
        }catch (SQLException e){
            System.out.println("Error al listar" + e.getMessage());
        }

        return  lista;
    }

    // READ uno por id
    public Producto buscarPorId(int id){
        String sql = "SELECT * FROM productos WHERE id = ?";
        try (Connection con = ConexionDb.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)){

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                return new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("cantidad")
                );
            }
        }catch (SQLException e){
            System.out.println("Erro al buscar: " + e.getMessage());
        }

        return  null;
    }

    //UPDATE
    public void actualizar(Producto p){
        String sql = "UPDATE productos SET nombre=?, precio=?, cantidad=? WHERE id=?";
        try (Connection con = ConexionDb.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getCantidad());
            ps.setInt(4, p.getId());
            int filas = ps.executeUpdate();
            if (filas>0) System.out.println("Producto actualizado");
            else System.out.println("No se encontro producto");

        }catch (SQLException e){
            System.out.println("Error actualizado " + e.getMessage());
        }
    }

    //DELETE
    public void eliminar(int id) {
        String sql = "DELETE FROM productos WHERE id = ?";
        try (Connection con = ConexionDb.getConexion();
        PreparedStatement ps = con.prepareStatement(sql)){

            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            if (filas > 0) System.out.println("Producto eliminado");
        }catch (SQLException e){
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}
