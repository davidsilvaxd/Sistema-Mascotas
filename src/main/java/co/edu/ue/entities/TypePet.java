
package co.edu.ue.entities;

public class TypePet {
    private int typeId;
    private String description;
    
    //constructores

    public TypePet() {
    }

    public TypePet(int typeId, String description) {
        this.typeId = typeId;
        this.description = description;
    }
    
    //motodos de acceso

    public int getTypeId() {
        return typeId;
    }

    public void setTypeId(int typeId) {
        this.typeId = typeId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    
    //tostring

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("TypePet{");
        sb.append("typeId=").append(typeId);
        sb.append(", description=").append(description);
        sb.append('}');
        return sb.toString();
    }
    
}
