package Modelos;

public class Estudiante {
 
    private String id;
    private String nombre;
    private int edad;
    private String sexo;
    private int grado;
    private String nombre_Acu;
    private String contacto_Acu;

    public Estudiante(String id, String nombre, int edad, String sexo, int grado, String nombre_Acu, String contacto_Acu) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
        this.grado = grado;
        this.nombre_Acu = nombre_Acu;
        this.contacto_Acu = contacto_Acu;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getGrado() {
        return grado;
    }

    public void setGrado(int grado) {
        this.grado = grado;
    }

    public String getNombre_Acu() {
        return nombre_Acu;
    }

    public void setNombre_Acu(String nombre_Acu) {
        this.nombre_Acu = nombre_Acu;
    }

    public String getContacto_Acu() {
        return contacto_Acu;
    }

    public void setContacto_Acu(String contacto_Acu) {
        this.contacto_Acu = contacto_Acu;
    }  
}
