
package com.mycompany.petssystem;

import co.edu.ue.conection.ConexionDB;
import co.edu.ue.entities.Pet;
import co.edu.ue.repository.PetRepository;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;


public class PetsSystem {

    public static void main(String[] args) {
       /* try(Connection con = ConexionDB.getConexion()){
            if(con != null && !con.isClosed()){
                System.out.println("Hay conexion a a DB");
            }
        }catch(SQLException){
       short edad = 1;
       byte status = 1;
       Pet pet = new Pet("roco", edad, status, 1);
       PetRepository repository = new PetRepository();
       boolean response = repository.registerPet(pet);
       
       if (response) System.out.println("Se registro mascota");
       else System.out.println("No se registo mascota");
        }*/
       PetRepository repository = new PetRepository();
        try {
            List<Pet> petList = repository.getAllPets();
            if(petList.isEmpty()){
                System.out.println("No hay mascotas registradas");
            }else{
                for(Pet p: petList){
                    System.out.println(p);
                }
            }
        } catch (Exception e) {
            System.out.println(""+e.getMessage());
        }
    }
}
