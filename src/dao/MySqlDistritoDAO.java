/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Distrito;
import interfaces.ICrud;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import utils.MySqlConexion;

/**
 *
 * @author LAB-USR-LNORTE
 */
public class MySqlDistritoDAO implements ICrud<Distrito, Integer>{

    @Override
    public int save(Distrito d) {
        Connection cn = null;
        PreparedStatement ps = null;
        int resultado = -1;
        try{
            cn = MySqlConexion.getConexion();

            String sql = "INSERT INTO tb_distrito VALUES (?, ?)";

            ps = cn.prepareStatement(sql);
            ps.setInt(1, d.getCodigo());
            ps.setString(2, d.getNombre());

            resultado = ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            try {
                if(ps != null) ps.close();
                if(cn != null) cn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        
        return resultado;
    }

    @Override
    public int update(Distrito d) {
        Connection cn = null;
        PreparedStatement ps = null;
        int resultado = -1;
        try{
            cn = MySqlConexion.getConexion();

            String sql = "update ";

            ps = cn.prepareStatement(sql);
            ps.setInt(1, d.getCodigo());
            ps.setString(2, d.getNombre());

            resultado = ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            try {
                if(ps != null) ps.close();
                if(cn != null) cn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        
        return resultado;
    }

    @Override
    public int deleteByCode(Integer code) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

//    @Override
//    public List<Distrito> findAll() {
//        Connection cn =null;
//        PreparedStatement ps = null;    
//        ResultSet rs = null;
//        //Crear objeto de colección list usando el implementador Arraylist
//        List<Distrito> datos = new ArrayList<>();
//        Distrito d = null;
//        try{
//            cn = MySqlConexion.getConexion();
//            String sql = "select*from tb_distrito";
//            ps = cn.prepareStatement(sql);
//            rs = ps.executeQuery();
//            
//            while(rs.next()){
//                d = new Distrito();
//                d.setCodigo(rs.getInt(1));
//                d.setNombre(rs.getString(2));
//                datos.add(d);
//            }
//        }catch(Exception e){
//            e.printStackTrace();
//        }finally{
//            try {
//                if(rs !=null) rs.close();
//                if(ps != null) ps.close();
//                if(cn != null) cn.close();
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//        return datos;
//    }
    
    @Override
    public List<Distrito> findAll() {
        String query = "select*from tb_distrito";
        
        List<Distrito> distritos = MySqlConexion.executeSelectQuery(query, rs ->{
            try{
                Distrito d = new Distrito();
                d.setCodigo(rs.getInt(1));
                d.setNombre(rs.getString(2));
                return d;
            }catch(SQLException e){
                throw new RuntimeException(e);
            }
        });
        return distritos;
    }

    @Override
    public Distrito findById(Integer code) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    
    
}
