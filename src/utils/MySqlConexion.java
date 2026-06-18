/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;


/**
 *
 * @author Administrador
 */
public class MySqlConexion {
    //Crear metodo estatico para retornarr la conexión con la bd
    public static Connection getConexion(){
        Connection cn = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            String user = "root";
            String pass= "root";
            String url = "jdbc:mysql://localhost/colegio2026?serverTimezone=UTC";
            cn = DriverManager.getConnection(url,user,pass);
        }catch(Exception e){
            e.printStackTrace();
        }
        return cn;
    }
    
    public static <T> List<T> executeSelectQuery(String query, Function<ResultSet, T > mapper){
        Connection cn =null;
        PreparedStatement ps = null;    
        ResultSet rs = null;
        //Crear objeto de colección list usando el implementador Arraylist
        List<T> datos = new ArrayList<>();
        
        try{
            cn = getConexion();
            String sql = query;
            ps = cn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while(rs.next()){
                T d = mapper.apply(rs);
                datos.add(d);
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            try {
                if(rs !=null) rs.close();
                if(ps != null) ps.close();
                if(cn != null) cn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return datos;
    }
}
