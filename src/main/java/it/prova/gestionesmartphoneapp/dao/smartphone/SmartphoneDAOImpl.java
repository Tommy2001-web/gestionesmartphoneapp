package it.prova.gestionesmartphoneapp.dao.smartphone;

import it.prova.gestionesmartphoneapp.model.App;
import it.prova.gestionesmartphoneapp.model.Smartphone;
import org.hibernate.query.NativeQuery;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.util.List;

public class SmartphoneDAOImpl implements SmartphoneDAO {

    private EntityManager entityManager;

    @Override
    public void disassociaTutteLeApp(Long idSmartphone) throws Exception {
        if (idSmartphone == null)
            throw new Exception("Input non valido");

        Smartphone smartphoneInstance = entityManager.find(Smartphone.class, idSmartphone);

        smartphoneInstance.getApp().clear();

        entityManager.merge(smartphoneInstance);
    }

    @Override
    public List<Smartphone> findAll() throws Exception {
        return entityManager.createQuery("from Smartphone", Smartphone.class).getResultList();
    }

    @Override
    public Smartphone findById(Long id) throws Exception {
        return entityManager.find(Smartphone.class, id);
    }

    public Smartphone findByIdEager(Long id) throws Exception {
        return entityManager.createQuery(
                        "select s from Smartphone s left join fetch s.app where s.id = :id",
                        Smartphone.class)
                .setParameter("id", id)
                .getSingleResult();
    }

    @Override
    public void update(Smartphone input) throws Exception {
        if (input == null) {
            throw new Exception("Problema valore in input");
        }
        input = entityManager.merge(input);
    }

    @Override
    public void insert(Smartphone nuovoSmartphone) throws Exception {
        if (nuovoSmartphone == null) {
            throw new Exception("Problema valore in input");
        }
        entityManager.persist(nuovoSmartphone);
    }

    @Override
    public void delete(Long id) throws Exception {

        if (id == null)
            throw new Exception("Problema valore in input");

        entityManager.createQuery("delete from Smartphone where id=?1").setParameter(1, id).executeUpdate();
    }

    @Override
    public void aggiornaVersioneEDataApp(App appInstance) throws Exception {

        if (appInstance == null)
            throw new Exception("Valore in input non valido");

        Query query = entityManager.createQuery(
                "update App a set a.dataUltimoAggiornamento = :data where a.id = :id");

        query.setParameter("data", appInstance.getDataUltimoAggiornamento());
        query.setParameter("id", appInstance.getId());

        query.executeUpdate();
    }

    @Override
    public void disinstallaApp(Long idSmartphone, Long idApp) throws Exception {
        if (idSmartphone == null || idApp == null) {
            throw new Exception("Input non valido");
        }

        int rows = entityManager.createNativeQuery(
                        "delete from smartphone_app where smartphone_id = ?1 and app_id = ?2")
                .setParameter(1, idSmartphone)
                .setParameter(2, idApp)
                .executeUpdate();

        if (rows == 0) {
            throw new Exception("Nessuna app disinstallata: associazione non trovata");
        }
    }

    @Override
    public void setEntityManager(EntityManager entityManager) {
        this.entityManager = entityManager;
    }
}
