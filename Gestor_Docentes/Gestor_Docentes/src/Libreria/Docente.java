package Libreria;

public class Docente {
    private int numeroInterno;
    private String run;
    private String nombre;
    private String appat;
    private String apmat;
    private String direccion;
    private String telefono;
    private String email;
    private String estado;
    private int idProfesion; 

    public Docente() {}

    public Docente(int numeroInterno, String run, String nombre, String appat, String apmat, 
                   String direccion, String telefono, String email, String estado, 
                   int idProfesion) {
        this.numeroInterno = numeroInterno;
        this.run = run;
        this.nombre = nombre;
        this.appat = appat;
        this.apmat = apmat;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.estado = estado;
        this.idProfesion = idProfesion;
    }

    // Getters y Setters actualizados
    public int getNumeroInterno() { return numeroInterno; }
    public void setNumeroInterno(int numeroInterno) { this.numeroInterno = numeroInterno; }
    public String getRun() { return run; }
    public void setRun(String run) { this.run = run; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getAppat() { return appat; }
    public void setAppat(String appat) { this.appat = appat; }
    public String getApmat() { return apmat; }
    public void setApmat(String apmat) { this.apmat = apmat; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public int getIdProfesion() { return idProfesion; }
    public void setIdProfesion(int idProfesion) { this.idProfesion = idProfesion; }
}