package com.miapp.contactos.dto;

public class VueloDTO {
    private Integer id;
    private String numeroVuelo;
    private String compania;
    private String avion;
    private String ciudadOrigen;
    private String aeropuertoOrigen;
    private String ciudadDestino;
    private String aeropuertoDestino;
    private String terminal;
    private String puerta;
    private String horaSalida;
    private String horaLlegada;

    public VueloDTO() {}

    public VueloDTO(Integer id, String numeroVuelo, String compania, String avion, String ciudadOrigen, String aeropuertoOrigen, String ciudadDestino, String aeropuertoDestino, String terminal, String puerta, String horaSalida, String horaLlegada) {
        this.id = id;
        this.numeroVuelo = numeroVuelo;
        this.compania = compania;
        this.avion = avion;
        this.ciudadOrigen = ciudadOrigen;
        this.aeropuertoOrigen = aeropuertoOrigen;
        this.ciudadDestino = ciudadDestino;
        this.aeropuertoDestino = aeropuertoDestino;
        this.terminal = terminal;
        this.puerta = puerta;
        this.horaSalida = horaSalida;
        this.horaLlegada = horaLlegada;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNumeroVuelo() { return numeroVuelo; }
    public void setNumeroVuelo(String numeroVuelo) { this.numeroVuelo = numeroVuelo; }
    public String getCompania() { return compania; }
    public void setCompania(String compania) { this.compania = compania; }
    public String getAvion() { return avion; }
    public void setAvion(String avion) { this.avion = avion; }
    public String getCiudadOrigen() { return ciudadOrigen; }
    public void setCiudadOrigen(String ciudadOrigen) { this.ciudadOrigen = ciudadOrigen; }
    public String getAeropuertoOrigen() { return aeropuertoOrigen; }
    public void setAeropuertoOrigen(String aeropuertoOrigen) { this.aeropuertoOrigen = aeropuertoOrigen; }
    public String getCiudadDestino() { return ciudadDestino; }
    public void setCiudadDestino(String ciudadDestino) { this.ciudadDestino = ciudadDestino; }
    public String getAeropuertoDestino() { return aeropuertoDestino; }
    public void setAeropuertoDestino(String aeropuertoDestino) { this.aeropuertoDestino = aeropuertoDestino; }
    public String getTerminal() { return terminal; }
    public void setTerminal(String terminal) { this.terminal = terminal; }
    public String getPuerta() { return puerta; }
    public void setPuerta(String puerta) { this.puerta = puerta; }
    public String getHoraSalida() { return horaSalida; }
    public void setHoraSalida(String horaSalida) { this.horaSalida = horaSalida; }
    public String getHoraLlegada() { return horaLlegada; }
    public void setHoraLlegada(String horaLlegada) { this.horaLlegada = horaLlegada; }
}