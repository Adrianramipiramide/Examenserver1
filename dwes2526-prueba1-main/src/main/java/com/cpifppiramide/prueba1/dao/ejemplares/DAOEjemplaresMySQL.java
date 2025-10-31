package com.cpifppiramide.prueba1.dao.ejemplares;

import com.cpifppiramide.prueba1.context.DBConnection;
import com.cpifppiramide.prueba1.entidades.Color;
import com.cpifppiramide.prueba1.entidades.Ejemplar;
import com.cpifppiramide.prueba1.entidades.Prenda;
import com.cpifppiramide.prueba1.entidades.Talla;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOEjemplaresMySQL implements DAOEjemplares{
    @Override
    public List<Ejemplar> get(Prenda prenda) {
        List<Ejemplar> ejemplares = new ArrayList<>();
        String consulta ="select * from ejemplares where prenda like ?";

        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(consulta);
            statement.setString(1, prenda.getMarca());
            ResultSet rs = statement.executeQuery();

            while (rs.next()){
                Color color = Color.valueOf(rs.getString("color"));
                Talla talla = Talla.valueOf(rs.getString("talla"));
                int stock = rs.getInt("stock");
                Ejemplar e = new Ejemplar(prenda,color,talla,stock);
                ejemplares.add(e);
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return ejemplares;
    }

    @Override
    public void inserta(Ejemplar ejemplar) {
            String consulta = "insert into ejemplares(prenda,color,talla,stock) values (?,?,?,?)";
            try{
                PreparedStatement statement = DBConnection.getInstance().prepareStatement(consulta);
                statement.setString(1, String.valueOf(ejemplar.getPrenda()));
                statement.setString(2, String.valueOf(ejemplar.getColor()));
                statement.setString(3, String.valueOf(ejemplar.getTalla()));
                statement.setInt(4,ejemplar.getStock());
                statement.execute();

            }catch(SQLException e){
                e.printStackTrace();
            }
    }
}
