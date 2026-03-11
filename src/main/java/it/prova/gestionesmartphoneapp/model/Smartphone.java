package it.prova.gestionesmartphoneapp.model;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "smartphone")
public class Smartphone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "marca")
    private String marca;

    @Column(name = "modello")
    private String modello;

    @Column(name = "prezzo")
    private Integer prezzo;

    @Column(name = "versioneOS")
    private String versioneOS;

    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.LAZY)
    @JoinTable(name = "smartphone_app", joinColumns = @JoinColumn(name = "smartphone_id", referencedColumnName = "id"), inverseJoinColumns = @JoinColumn(name = "app_id", referencedColumnName = "id"))
    private Set<App> app = new HashSet<>();

    public Smartphone() {
    }

    public Smartphone(Long id, String marca, String modello, Integer prezzo, String versioneOS) {
        this.id = id;
        this.marca = marca;
        this.modello = modello;
        this.prezzo = prezzo;
        this.versioneOS = versioneOS;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public Integer getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(Integer prezzo) {
        this.prezzo = prezzo;
    }

    public String getVersioneOS() {
        return versioneOS;
    }

    public void setVersioneOS(String versioneOS) {
        this.versioneOS = versioneOS;
    }

    public Set<App> getApp() {
        return app;
    }

    public void setApp(Set<App> app) {
        this.app = app;
    }

    @Override
    public String toString() {
        return "Smartphone{" +
                "versioneOS='" + versioneOS + '\'' +
                ", prezzo=" + prezzo +
                ", modello='" + modello + '\'' +
                ", marca='" + marca + '\'' +
                ", id=" + id +
                '}';
    }
}
