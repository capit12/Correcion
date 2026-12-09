package uce.edu.ec.dominio;

public class Banco {
    private Empleado[] empleados;
    private int numEmp;

    public Banco(int cantidad) {
        int capacidad = Math.max(1, cantidad);
        this.empleados = new Empleado[capacidad];
        this.numEmp = 0;
    }

    public Banco() {
        this(3);
    }

    public int getNumEmp() {
        return numEmp;
    }

    public void setNumEmp(int numEmp) {
        this.numEmp = numEmp;
    }

    public Empleado[] getEmpleados() {
        return empleados;
    }

    public void setEmpleados(Empleado[] empleados) {
        this.empleados = empleados;
    }

    public void agregar(String nombre, String apellido, String cargo) {
        if (numEmp == empleados.length) {
            int nuevaCapacidad = empleados.length + 1;
            Empleado[] nuevoArreglo = new Empleado[nuevaCapacidad];
            for (int i = 0; i < numEmp; i++) {
                nuevoArreglo[i] = empleados[i];
            }
            empleados = nuevoArreglo;
        }

        Empleado emp = new Empleado();
        emp.setNombre(nombre);
        emp.setApellido(apellido);
        emp.setCargo(cargo);

        empleados[numEmp] = emp;
        numEmp++;
    }

    public String consultar() {
        if (numEmp == 0) {
            return "No hay empleados en el registro";
        }
        String texto = "";
        for (int i = 0; i < numEmp; i++) {
            if (empleados[i] != null) {
                texto += empleados[i].toString();
            }
        }
        return texto;
    }
    public void editar(int id, String nombre, String apellido, String cargo) {
        if (id < 0 || id >= numEmp || empleados[id] == null) {
            System.out.println("ID de empleado no válido: " + id);
            return;
        }
        empleados[id].setNombre(nombre);
        empleados[id].setApellido(apellido);
        empleados[id].setCargo(cargo);
    }

    public void borrar(int indice) {
        if (indice < 0 || indice >= numEmp) {
            System.out.println("Indice fuera de rango: " + indice);
            return;
        }

        for (int i = indice; i < numEmp - 1; i++) {
            empleados[i] = empleados[i + 1];
        }

        numEmp--;
        empleados[numEmp] = null;

        Empleado[] redimensionado = new Empleado[numEmp];
        for (int i = 0; i < numEmp; i++) {
            redimensionado[i] = empleados[i];
        }
        empleados = redimensionado;
    }
}