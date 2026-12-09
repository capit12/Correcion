package uce.edu.ec.dominio;
import java.util.Objects;

public class Empleado {
    private String nombre;
    private String apellido;
    private String cargo;

    public Empleado(){}
    public Empleado(String nombre, String apellido, String cargo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cargo = cargo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido(){
        return apellido;
    }
    public void setApellido(String apellido){
        this.apellido = apellido;
    }
    public String getCargo(){
        return cargo;
    }
    public void setCargo(String cargo){
        this.cargo =  cargo;
    }

    @Override
    public String toString() {
        return "Empleado: {Apellido:" + this.apellido + ", Nombre:" + this.nombre + ", Cargo:" + this.cargo + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Empleado empleado)) return false;
        return Objects.equals(nombre, empleado.nombre) && Objects.equals(apellido, empleado.apellido) && Objects.equals(cargo, empleado.cargo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, apellido, cargo);
    }
}