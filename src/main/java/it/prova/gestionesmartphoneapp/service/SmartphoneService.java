package it.prova.gestionesmartphoneapp.service;

import it.prova.gestionesmartphoneapp.dao.app.AppDAO;
import it.prova.gestionesmartphoneapp.dao.smartphone.SmartphoneDAO;
import it.prova.gestionesmartphoneapp.model.App;
import it.prova.gestionesmartphoneapp.model.Smartphone;

import java.util.List;

public interface SmartphoneService {

    public void rimuoviSmartphoneConDisassociazione(Long idSmartphone) throws Exception;

    public List<Smartphone> listAll() throws Exception;

    public Smartphone caricaSingoloElemento(Long id) throws Exception;

    public Smartphone caricaSingoloElementoEager(Long id) throws Exception;

    public void aggiorna(Smartphone smartphoneInstance) throws Exception;

    public void inserisciNuovo(Smartphone smartphoneInstance) throws Exception;

    public void rimuovi(Long idSmartphone) throws Exception;

    public void aggiornaVersioneEDataApp (Long idSmartphone, Long idApp, String nuovaVersione) throws Exception;

    public void disinstallaApp(Long idSmartphone, Long idApp) throws Exception;

    public void setAppDAO (AppDAO appDAO);

    public void setSmartphoneDAO (SmartphoneDAO smartphoneDAO);
}
