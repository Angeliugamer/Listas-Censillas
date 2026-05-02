package Modelos;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ListaEstudiantes {

    private Nodo_Estudiante cab;

    public ListaEstudiantes() {
        this.cab = null;
    }

    public void agregarAlInicio(Nodo_Estudiante estudiante) {
        if (estudiante.getInformacion().getEdad() >= 5) {
            if (cab == null) {
                cab = estudiante;
                JOptionPane.showMessageDialog(null, "Nuevo estudiante agregado a la lista.");
            } else {
                estudiante.setSig(cab);
                cab = estudiante;
                JOptionPane.showMessageDialog(null, "Nuevo estudiante agregado al inicio de la lista.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "El estudiante no cumple con la edad\nsuficiente para ingresar a primaría.");
        }
    }

    public void agregarEntreNodos(String id, Nodo_Estudiante estudiante) {
        if (estudiante.getInformacion().getEdad() >= 5) {

            if (cab == null) {
                JOptionPane.showMessageDialog(null, "  Error..! No se pudo agregar entre nodos, lista vacía..!");
                return;
            }

            Nodo_Estudiante temp = cab;

            while (temp != null) {
                if (temp.getInformacion().getId().equals(id)) {

                    if (temp.getSig()== null) {
                        JOptionPane.showMessageDialog(null, "No se puede agregar un estudiante después del último nodo.");
                        return;
                    }

                    estudiante.setSig(temp.getSig());
                    temp.setSig(estudiante);
                    return;
                }
                temp = temp.getSig();
            }

            JOptionPane.showMessageDialog(null, "No se pudo agregar, no existe un estudiante con la identificacicón:" + id);
        } else {
            JOptionPane.showMessageDialog(null, "El estudiante no cumple con la edad\nsuficiente para ingresar a primaría.");
        }
    }

    public void agregarAlFinal(Nodo_Estudiante estudiante) {
        if (estudiante.getInformacion().getEdad() >= 5) {
            if (cab == null) {
                cab = estudiante;
                JOptionPane.showMessageDialog(null, "Nuevo estudiante agregado a la lista.");
            } else {
                Nodo_Estudiante temp = cab;
                while (temp.getSig()!= null) {
                    temp = temp.getSig();
                }
                temp.setSig(estudiante);
                JOptionPane.showMessageDialog(null, "Nuevo estudiante agregado al final de la lista.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "El estudiante no cumple con la edad\nsuficiente para ingresar a primaría.");
        }
    }

    public void reporteMayorEdadPrimeroYQuinto() {
        int mayorEdad1 = Integer.MIN_VALUE, mayorEdad5 = Integer.MIN_VALUE;
        Nodo_Estudiante temp = cab;

        while (temp != null) {
            if (temp.getInformacion().getGrado() == 1 && temp.getInformacion().getEdad() > mayorEdad1) {
                mayorEdad1 = temp.getInformacion().getEdad();
            }
            if (temp.getInformacion().getGrado() == 5 && temp.getInformacion().getEdad() > mayorEdad5) {
                mayorEdad5 = temp.getInformacion().getEdad();
            }
            temp = temp.getSig();
        }

        temp = cab;
        StringBuilder info1 = new StringBuilder("Estudiantes con mayor edad en Grado 1:\n");
        StringBuilder info5 = new StringBuilder("Estudiantes con mayor edad en Grado 5:\n");

        while (temp != null) {
            if (temp.getInformacion().getGrado() == 1 && temp.getInformacion().getEdad() == mayorEdad1) {
                info1.append("- ").append(temp.getInformacion().getNombre()).append(" | Sexo: ").append(temp.getInformacion().getSexo()).append("\n");
            }
            if (temp.getInformacion().getGrado() == 5 && temp.getInformacion().getEdad() == mayorEdad5) {
                info5.append("- ").append(temp.getInformacion().getNombre()).append(" | Sexo: ").append(temp.getInformacion().getSexo()).append("\n");
            }
            temp = temp.getSig();
        }

        JOptionPane.showMessageDialog(null, info1.toString());
        JOptionPane.showMessageDialog(null, info5.toString());
    }

    public void reporteNinasQuintoGrado() {
        int cantidadNinas = 0;
        int sumaEdades = 0;
        Nodo_Estudiante temp = cab;

        StringBuilder mujeres = new StringBuilder("Mujeres en Grado 5:\n");

        while (temp != null) {
            if (temp.getInformacion().getGrado() == 5 && temp.getInformacion().getSexo().equalsIgnoreCase("Femenino")) {
                mujeres.append("- ").append(temp.getInformacion().getNombre()).append(" | Edad: ").append(temp.getInformacion().getEdad()).append("\n");
                cantidadNinas++;
                sumaEdades += temp.getInformacion().getEdad();
            }
            temp = temp.getSig();
        }

        double edadPromedio = (cantidadNinas > 0) ? (double) sumaEdades / cantidadNinas : 0;

        mujeres.append("\nCantidad de Mujeres: ").append(cantidadNinas)
                .append("\nEdad Promedio: ").append(String.format("%.2f", edadPromedio));

        JOptionPane.showMessageDialog(null, mujeres.toString());
    }

    public void reportePorGeneroPrimerGrado() {
        Nodo_Estudiante temp = cab;
        int mujeres = 0, hombres = 0;
        StringBuilder info = new StringBuilder("Estudiantes de Grado 1:\n");

        while (temp != null) {
            if (temp.getInformacion().getGrado() == 1) {
                info.append("- ").append(temp.getInformacion().getNombre()).append(" | Edad: ").append(temp.getInformacion().getEdad()).append("\n");
                if (temp.getInformacion().getSexo().equalsIgnoreCase("Femenino")) {
                    mujeres++;
                } else if (temp.getInformacion().getSexo().equalsIgnoreCase("Masculino")) {
                    hombres++;
                }
            }
            temp = temp.getSig();
        }

        info.append("\nCantidad de Hombres: ").append(hombres)
                .append("\nCantidad de Mujeres: ").append(mujeres);

        JOptionPane.showMessageDialog(null, info.toString());
    }

    public void llenarTabla(JTable tabla) {
        DefaultTableModel dataModel = new DefaultTableModel();

        String[] columnas = {
            "Identificación",
            "Nombre",
            "Edad",
            "Sexo",
            "Grado",
            "Nombre Acudiente",
            "Contacto Acudiente"
        };

        dataModel.setColumnIdentifiers(columnas);

        Nodo_Estudiante temp = cab;

        Object[] fila;

        while (temp != null) {

            fila = new Object[7];

            fila[0] = temp.getInformacion().getId();
            fila[1] = temp.getInformacion().getNombre();
            fila[2] = temp.getInformacion().getEdad();
            fila[3] = temp.getInformacion().getSexo();
            
            String grado;
            
            switch (temp.getInformacion().getGrado()) {
                case 1 -> grado = "PRIMERO";
                case 2 -> grado = "SEGUNDO";
                case 3 -> grado = "TERCERO";
                case 4 -> grado = "CUARTO";
                case 5 -> grado = "QUINTO";
                default ->
                    throw new AssertionError();
            }

            fila[4] = grado;
            fila[5] = temp.getInformacion().getNombre_Acu();
            fila[6] = temp.getInformacion().getContacto_Acu();

            dataModel.addRow(fila);
            temp = temp.getSig();
        }

        tabla.setModel(dataModel);
    }
    
    public void terminarGradoQuinto(JTable tabla) {
        if (cab != null) {
            while (cab != null && cab.getInformacion().getGrado() == 5) {
                cab = cab.getSig();
            }
            Nodo_Estudiante temp = cab;
            while (temp != null && temp.getSig()!= null) {
                if (temp.getSig().getInformacion().getGrado() == 5) {
                    temp.setSig(temp.getSig().getSig());
                } else {
                    temp = temp.getSig();
                }
            }

            llenarTabla(tabla);
            JOptionPane.showMessageDialog(null, "Curso finalizado, se han eliminado todos\nlos estudiantes de grado QUINTO.");
        } else {
            JOptionPane.showMessageDialog(null, "Antes de terminar el grado QUINTO\ndebe agregar estudiantes a la lista.");
        }
    }        
    
    public Estudiante buscarPorId_O_Nombre(String dato) {
        Nodo_Estudiante temp = cab;
        while (temp != null) {
            if (temp.getInformacion().getId().equalsIgnoreCase(dato) || temp.getInformacion().getNombre().equalsIgnoreCase(dato)) {
                return temp.getInformacion();
            }
            temp = temp.getSig();
        }
        return null;
    }
}
