package com.cpifppiramide.prueba1.dao.prendas;

import com.cpifppiramide.prueba1.context.DBConnection;
import com.cpifppiramide.prueba1.entidades.Ejemplar;
import com.cpifppiramide.prueba1.entidades.Prenda;
import com.cpifppiramide.prueba1.entidades.TipoPrenda;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOPrendasMySQL implements DAOPrendas{
    @Override
    public List<Prenda> lista() {
        List<Prenda> listaPrendas = new ArrayList<>();
        String consulta = "select marca, tipoPrenda, SUM(stock) as stock from prendas join ejemplares on prendas.marca = ejemplares.prenda group by marca;";
        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(consulta);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                String marca = rs.getString("marca");
               TipoPrenda tipoPrenda = TipoPrenda.valueOf(rs.getString("tipoPrenda"));
                Prenda p = new Prenda(marca,tipoPrenda);
                int stock = rs.getInt("stock");
                for (int i = 0; i < stock; i++) {
                    p.addEjemplar(new Ejemplar());
                }
                listaPrendas.add(p);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return listaPrendas;
    }

    @Override
    public Prenda ver(String marca) {

        String consulta = "select * from prendas where marca = ?";
        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(consulta);
            statement.setString(1,marca);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                return new Prenda(rs.getString("marca"), TipoPrenda.valueOf(rs.getString("tipoPrenda")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
 return  new Prenda ("adidas",TipoPrenda.Pantalon);
    }

    @Override
    public void inserta(Prenda prenda) {
        String consulta ="insert into prendas (marca, tipoPrenda) values (?,?)";
//no estoy seguro de que esto funcioine conrrectamente
        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(consulta);
            statement.setString(1,prenda.getMarca());
            statement.setString(2,String.valueOf(prenda.getTipoPrenda()));
            statement.execute();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
