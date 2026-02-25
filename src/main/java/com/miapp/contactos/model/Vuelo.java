package com.miapp.contactos.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "vista_vuelos")
public class Vuelo {

    @Id
    @Column(name = "id_vuelo")
    private Integer id;

    @Column(name = "codigo_vuelo")
    private String numeroVuelo;

    @Column(name = "compania")
    private String compania;

    @Column(name = "avion")
    private String avion;

    @Column(name = "ciudad_origen")
    private String ciudadOrigen;

    @Column(name = "aeropuerto_origen")
    private String aeropuertoOrigen;

    @Column(name = "ciudad_destino")
    private String ciudadDestino;

    @Column(name = "aeropuerto_destino")
    private String aeropuertoDestino;

    @Column(name = "terminal")
    private String terminal;

    @Column(name = "puerta")
    private String puerta;

    @Column(name = "hora_salida")
    private LocalDateTime horaSalida;

    @Column(name = "hora_llegada")
    private LocalDateTime horaLlegada;

    public Vuelo() {}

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
    public LocalDateTime getHoraSalida() { return horaSalida; }
    public void setHoraSalida(LocalDateTime horaSalida) { this.horaSalida = horaSalida; }
    public LocalDateTime getHoraLlegada() { return horaLlegada; }
    public void setHoraLlegada(LocalDateTime horaLlegada) { this.horaLlegada = horaLlegada; }
}