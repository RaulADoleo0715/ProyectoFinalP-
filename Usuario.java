public class Usuario{
    private String nombre, apellido, telefono, correo;
    private String usuario, clave;

    public Usuario(String nombre, String apellido, String telefono, String correo, String usuario, String clave) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
        this.usuario = usuario;
        this.clave = clave;
    }
   
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public String getUsuario() { return usuario; }
    public String getClave() { return clave; } 
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setCorreo(String correo) { this.correo = correo; }

    public Object[] aFila() {
        return new Object[] { getNombre(), getApellido(), getTelefono(), getCorreo(), usuario };
    }
}
