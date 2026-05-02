package Modelos;

public class Nodo_Estudiante {
    
    private Estudiante informacion;
    private Nodo_Estudiante sig;

    public Nodo_Estudiante(Estudiante informacion) {
        this.informacion = informacion;
        this.sig = null;
    }

    public Estudiante getInformacion() {
        return informacion;
    }

    public void setInformacion(Estudiante informacion) {
        this.informacion = informacion;
    }

    public Nodo_Estudiante getSig() {
        return sig;
    }

    public void setSig(Nodo_Estudiante sig) {
        this.sig = sig;
    }   
    
}
