package it.prova.gestionesmartphoneapp.dao.smartphone;

import it.prova.gestionesmartphoneapp.dao.IBaseDAO;
import it.prova.gestionesmartphoneapp.model.App;
import it.prova.gestionesmartphoneapp.model.Smartphone;

public interface SmartphoneDAO extends IBaseDAO<Smartphone> {
    public void disassociaTutteLeApp(Long idSmartphone) throws Exception;
    public void aggiornaVersioneEDataApp (App appInstance) throws Exception;
    public void disinstallaApp (Long idSmartphone, Long idApp) throws Exception;
    public Smartphone findByIdEager(Long id) throws Exception;
}
