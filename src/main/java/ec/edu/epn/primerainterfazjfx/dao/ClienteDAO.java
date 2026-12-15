package ec.edu.epn.primerainterfazjfx.dao;

import ec.edu.epn.primerainterfazjfx.excepciones.DatosInvalidosException;
import ec.edu.epn.primerainterfazjfx.modelo.Cliente;
import ec.edu.epn.primerainterfazjfx.utils.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    private void validar(Cliente c){
        if(c.getCedula().isEmpty() || c.getNombres().isEmpty() || c.getApellidos().isEmpty()
        || c.getDireccion().isBlank() || c.getEmail().isBlank() || c.getFechaNacimiento()==null){
            throw new DatosInvalidosException ("Complete todos los campos");
        }
    }

    private void asignarDatos(PreparedStatement ps, Cliente c) throws SQLException{
        ps.setString(1,c.getCedula());
        ps.setString(2,c.getNombres());
        ps.setString(3,c.getApellidos());
        ps.setObject(4,c.getFechaNacimiento());
        ps.setString(5,String.valueOf(c.getSexo()));
        ps.setString(6,c.getDireccion());
        ps.setString(7,c.getEmail());
        ps.setDouble(8,c.getSueldo());
        ps.setBoolean(9,c.isActivo());
    }

    public List<Cliente> buscar(String cedula) throws SQLException{
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes where cedula LIKE ?";
        Connection con = Conexion.conectar();

        //try with resources
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,"%"+cedula+"%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                lista.add(crearCliente(rs));
            }
        }finally{
            con.close();
        }
        return lista;
    }

    //del objeto a la tabla SQL,el formulario arma el cliente y el DAO copia cada atributo en un ?
    public void insertar (Cliente c) throws SQLException{
        validar(c);
        String sql = "INSERT INTO clientes (cedula, nombres, apellidos, fecha_nacimiento, sexo, direccion, email, sueldo, activo) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection con = Conexion.conectar();

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            asignarDatos(ps,c);
            ps.executeUpdate();
        }finally{
            con.close();
        }
    }

    public void actualizar(Cliente c) throws SQLException {
        validar(c);
        String sql = "UPDATE clientes SET cedula=?, nombres=?, apellidos=?, fecha_nacimiento=?, sexo=?, " +
                "direccion=?, email=?, sueldo=?, activo=? WHERE id=?";
        Connection con = Conexion.conectar();

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            asignarDatos(ps, c);
            ps.setInt(10, c.getId());
            ps.executeUpdate();
        } finally {
            con.close();
        }
    }


    public void eliminar(Cliente c)throws SQLException{
        String sql ="DELETE FROM clientes WHERE id=?";
        Connection con = Conexion.conectar();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,c.getId());
            ps.executeUpdate();
        }finally{
            con.close();
        }
    }

    private Cliente crearCliente(ResultSet rs) throws SQLException{
        return new Cliente (rs.getInt("id"), rs.getString("cedula"),
                rs.getString("nombres"),rs.getString("apellidos"),
                rs.getObject("fecha_nacimiento", LocalDate.class),
                rs.getString("sexo").charAt(0),rs.getString("direccion"),rs.getString("email"),
                rs.getDouble("sueldo"),rs.getBoolean("activo")
                );
    }

}
