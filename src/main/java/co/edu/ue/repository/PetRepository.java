
package co.edu.ue.repository;

import co.edu.ue.conection.ConexionDB;
import co.edu.ue.entities.Pet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PetRepository {
    public boolean registerPet(Pet pet) {
        final String SQL_QUERY = "INSERT INTO pets" 
                + "(pet_name, pet_edad, pet_status, type_id) VALUES(?,?,?,?)";
        try(Connection con = ConexionDB.getConexion();
            PreparedStatement preStament = con.prepareStatement(SQL_QUERY)){
            preStament.setString(1, pet.getName());
            preStament.setShort(2, pet.getEdad());
            preStament.setByte(3, pet.getStatus());
            preStament.setInt(4, pet.gettypeId());
            
            return preStament.executeUpdate() > 0;
        }catch(SQLException e){
            throw new RuntimeException("Error al crear mascota", e);
        }
    }
    
    public List<Pet> getAllPets(){
        final String SQL = "SELECT * FROM pets WHERE pet_status=1";
        
        List<Pet> petList = new ArrayList<>();
        
        try(Connection con = ConexionDB.getConexion();
            PreparedStatement preStament = con.prepareStatement(SQL)){
        
            try(ResultSet result = preStament.executeQuery()){
                while(result.next()){
                    Pet pet = new Pet(
                        result.getInt("pet_id"),
                        result.getString("pet_name"),
                        result.getShort("pet_edad"),
                        result.getByte("pet_status"),
                        result.getInt("type_id")      
                );
                petList.add(pet);
                }
            }
        }catch(SQLException e){
            throw new RuntimeException("Error al consultar las mascotas" +e.getMessage());
        }
        return petList;
    }
}
