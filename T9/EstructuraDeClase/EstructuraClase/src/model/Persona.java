package model;


// molde del futuro objeto -> espacio en memoria

public class Persona {



    //atributos - definen característica del objeto

    private String nombre;
    private String correo;
    private String telefono;

    //constructores - construir el objeto y dar valores iniciar a los atributos

    // sobrecarga -> tener N metodos con el mismo nombre, pero con diferente firma.

    //La palabra reservada this. en programacion hace referencia a:
        // el ámbito más general (atributos de arriba) , igualando a la más cercana.

    public Persona() {}

    public Persona(String nombre, String correo, String telefono) {
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
    }

    //metodos - funcionalidades
     //     GETTER & SETTER

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
