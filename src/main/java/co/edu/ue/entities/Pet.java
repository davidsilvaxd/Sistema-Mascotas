
package co.edu.ue.entities;

public class Pet {
     //atributos
    private int id;
    private String name;
    private short edad;
    private byte status;
    private int typeId;
    
    //constructores - Sobre carga

    public Pet() {
    }

    public Pet(int id, String name, short edad, byte status, int typeId) {
        this.id = id;
        this.name = name;
        this.edad = edad;
        this.status = status;
        this.typeId = typeId;
    }

    public Pet(String name, short edad, byte status, int typeId) {
        this.name = name;
        this.edad = edad;
        this.status = status;
        this.typeId = typeId;
    }
    
    //metodos de acceso

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public short getEdad() {
        return edad;
    }

    public void setEdad(short edad) {
        this.edad = edad;
    }

    public byte getStatus() {
        return status;
    }

    public void setStatus(byte status) {
        this.status = status;
    }

    public int gettypeId() {
        return typeId;
    }

    public void settypeId(int typeId) {
        this.typeId = typeId;
    }
    
    //toString

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pet{");
        sb.append("id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", edad=").append(edad);
        sb.append(", status=").append(status);
        sb.append(", typeId=").append(typeId);
        sb.append('}');
        return sb.toString();
    }
    
}
