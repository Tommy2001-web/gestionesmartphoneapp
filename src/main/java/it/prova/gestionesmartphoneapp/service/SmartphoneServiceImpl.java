package it.prova.gestionesmartphoneapp.service;

import it.prova.gestionesmartphoneapp.dao.app.AppDAO;
import it.prova.gestionesmartphoneapp.model.App;
import it.prova.gestionesmartphoneapp.service.SmartphoneService;
import it.prova.gestionesmartphoneapp.dao.EntityManagerUtil;
import it.prova.gestionesmartphoneapp.dao.smartphone.SmartphoneDAO;
import it.prova.gestionesmartphoneapp.model.Smartphone;

import javax.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;

public class SmartphoneServiceImpl implements SmartphoneService {

    private SmartphoneDAO smartphoneDAO;
    private AppDAO appDAO;

    @Override
    public List<Smartphone> listAll() throws Exception {

        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {

            smartphoneDAO.setEntityManager(entityManager);


            return smartphoneDAO.findAll();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public Smartphone caricaSingoloElemento(Long id) throws Exception {

        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {

            smartphoneDAO.setEntityManager(entityManager);


            return smartphoneDAO.findById(id);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public void rimuoviSmartphoneConDisassociazione(Long idSmartphone) throws Exception {

        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {

            entityManager.getTransaction().begin();

            smartphoneDAO.setEntityManager(entityManager);

            Smartphone smartphoneInstance = smartphoneDAO.findById(idSmartphone);

            if (smartphoneInstance == null)
                throw new Exception("Smartphone non trovato");

            // disassocio tutte le app
            smartphoneDAO.disassociaTutteLeApp(idSmartphone);

            // rimuovo lo smartphone
            smartphoneDAO.delete(idSmartphone);

            entityManager.getTransaction().commit();

        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public Smartphone caricaSingoloElementoEager(Long id) throws Exception {
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {

            smartphoneDAO.setEntityManager(entityManager);


            return smartphoneDAO.findByIdEager(id);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public void aggiorna(Smartphone smartphoneInstance) throws Exception {

        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {

            entityManager.getTransaction().begin();


            smartphoneDAO.setEntityManager(entityManager);


            smartphoneDAO.update(smartphoneInstance);

            entityManager.getTransaction().commit();
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public void inserisciNuovo(Smartphone smartphoneInstance) throws Exception {

        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {

            entityManager.getTransaction().begin();


            smartphoneDAO.setEntityManager(entityManager);


            smartphoneDAO.insert(smartphoneInstance);

            entityManager.getTransaction().commit();
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public void rimuovi(Long idSmartphone) throws Exception {

        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {

            entityManager.getTransaction().begin();


            smartphoneDAO.setEntityManager(entityManager);


            smartphoneDAO.delete(idSmartphone);

            entityManager.getTransaction().commit();
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public void setAppDAO(AppDAO appDAO) {
        this.appDAO = appDAO;
    }

    @Override
    public void aggiornaVersioneEDataApp(Long idSmartphone, Long idApp, String nuovaVersione) throws Exception {

        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {
            entityManager.getTransaction().begin();

            smartphoneDAO.setEntityManager(entityManager);
            appDAO.setEntityManager(entityManager);

            Smartphone smartphone = smartphoneDAO.findById(idSmartphone);
            App app = appDAO.findById(idApp);

            if (smartphone == null || app == null) {
                throw new Exception("Smartphone o App non trovati");
            }

            smartphone.setVersioneOS(nuovaVersione);
            app.setDataUltimoAggiornamento(LocalDate.now());

            smartphoneDAO.update(smartphone);
            appDAO.update(app);

            entityManager.getTransaction().commit();

        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public void disinstallaApp(Long idSmartphone, Long idApp) throws Exception {

        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {
            entityManager.getTransaction().begin();

            smartphoneDAO.setEntityManager(entityManager);
            appDAO.setEntityManager(entityManager);

            Smartphone smartphone = smartphoneDAO.findById(idSmartphone);
            App app = appDAO.findById(idApp);

            smartphoneDAO.disinstallaApp(idSmartphone, idApp);

            entityManager.getTransaction().commit();

        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public void setSmartphoneDAO(SmartphoneDAO smartphoneDAO) {
        this.smartphoneDAO = smartphoneDAO;
    }
}
