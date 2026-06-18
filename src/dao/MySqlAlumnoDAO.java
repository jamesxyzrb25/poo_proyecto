/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Alumno;
import interfaces.ICrud;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import utils.MySqlConexion;

/**
 *
 * @author LAB-USR-LNORTE
 */
public class MySqlAlumnoDAO implements ICrud<Alumno, Integer>{

    @Override
    public int save(Alumno a) {
        Connection cn = null;
        PreparedStatement ps = null;
        int resultado = -1;
        try{
            cn = MySqlConexion.getConexion();

            String sql = "INSERT INTO tb_alumno VALUES (?, ?,?,?,?,?,?)";

            ps = cn.prepareStatement(sql);
            ps.setInt(1, a.getCodigo());
            ps.setString(2, a.getNombre());
            ps.setString(3, a.getApellidoPaterno());
            ps.setString(4, a.getApellidoMaterno());
            ps.setString(5, String.valueOf(a.getSexo()));
            ps.setString(6, a.getDireccion());
            ps.setInt(7, a.getCodDistrito());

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
    public int update(Alumno a) {
        Connection cn = null;
        PreparedStatement ps = null;
        int resultado = -1;
        try{
            cn = MySqlConexion.getConexion();

            String sql = "UPDATE tb_alumno SET nom_alu=?, ape_pat_alu=?, ape_mat_alu =?, sexo_alu=?, dir_alu=?, cod_dis_alu=? WHERE cod_alu=?";

            ps = cn.prepareStatement(sql);
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getApellidoPaterno());
            ps.setString(3, a.getApellidoMaterno());
            ps.setString(4, String.valueOf(a.getSexo()));
            ps.setString(5, a.getDireccion());
            ps.setInt(6, a.getCodDistrito());
            ps.setInt(7, a.getCodigo());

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
        Connection cn = null;
        PreparedStatement ps = null;
        int resultado = -1;
        try{
            cn = MySqlConexion.getConexion();

            String sql = "DELETE FROM tb_alumno WHERE cod_alu=?";

            ps = cn.prepareStatement(sql);
            
            ps.setInt(1, code);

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
    public List<Alumno> findAll() {
        Connection cn =null;
        PreparedStatement ps = null;    
        ResultSet rs = null;
        //Crear objeto de colección list usando el implementador Arraylist
        List<Alumno> datos = new ArrayList<>();
        Alumno a = null;
        try{
            cn = MySqlConexion.getConexion();
            String sql = "select*from tb_alumno";
            ps = cn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while(rs.next()){
                a = new Alumno();
                a.setCodigo(rs.getInt(1));
                a.setNombre(rs.getString(2));
                a.setApellidoPaterno(rs.getString(3));
                a.setApellidoMaterno(rs.getString(4));
                a.setSexo(rs.getString(5).charAt(0));
                a.setDireccion(rs.getString(6));
                a.setCodDistrito(rs.getInt(7));
                
                datos.add(a);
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

    @Override
    public Alumno findById(Integer code) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
