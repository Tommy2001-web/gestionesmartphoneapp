package it.prova.gestionesmartphoneapp.test;

import it.prova.gestionesmartphoneapp.dao.EntityManagerUtil;
import it.prova.gestionesmartphoneapp.model.App;
import it.prova.gestionesmartphoneapp.model.Smartphone;
import it.prova.gestionesmartphoneapp.service.AppService;
import it.prova.gestionesmartphoneapp.service.MyServiceFactory;
import it.prova.gestionesmartphoneapp.service.SmartphoneService;

import java.time.LocalDate;

public class TestGestioneAppSmartphone {
    public static void main(String[] args) {

        AppService appServiceInstance = MyServiceFactory.getAppServiceInstance();
        SmartphoneService smartphoneServiceInstance = MyServiceFactory.getSmartphoneServiceInstance();

        try {

            System.out.println("In tabella ci sono: " + smartphoneServiceInstance.listAll().size()
                    + " smartphone e " + appServiceInstance.listAll().size() + " app");

            testInsertSmartphone(smartphoneServiceInstance);

            testUpdateVersioneOS(smartphoneServiceInstance);

            testInsertApp(appServiceInstance);

            testAggiornaVersioneEDataApp(appServiceInstance, smartphoneServiceInstance);

            testDisinstallaApp(appServiceInstance, smartphoneServiceInstance);

            testRimozioneCompletaSmartphone(appServiceInstance, smartphoneServiceInstance);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            EntityManagerUtil.shutdown();
        }

    }

    private static void testInsertSmartphone(SmartphoneService smartphoneServiceInstance) throws Exception {
        System.out.println("-------------testInsertSmartphone inizio-------------");
        Smartphone cellulareDaInserire = new Smartphone("Samsung", "GalaxyA50", 200, "7");
        smartphoneServiceInstance.inserisciNuovo(cellulareDaInserire);
        if (smartphoneServiceInstance.caricaSingoloElemento(cellulareDaInserire.getId()) == null)
            throw new Exception("TestInsertSmartphone FAILED: cellulare non presente sul db");
        System.out.println("----------------testInsertSmartphone PASSED---------------");
    }

    private static void testUpdateVersioneOS(SmartphoneService smartphoneServiceInstance) throws Exception {
        System.out.println("-------------testUpdateVersioneOS inizio-------------");
        Smartphone cellulareDaInserire = new Smartphone("Samsung", "GalaxyA50", 200, "7");
        smartphoneServiceInstance.inserisciNuovo(cellulareDaInserire);
        if (smartphoneServiceInstance.caricaSingoloElemento(cellulareDaInserire.getId()) == null)
            throw new Exception("testUpdateVersioneOS FAILED: cellulare non presente sul db");
        cellulareDaInserire.setVersioneOS("8");
        smartphoneServiceInstance.aggiorna(cellulareDaInserire);
        if (!smartphoneServiceInstance.caricaSingoloElemento(cellulareDaInserire.getId()).getVersioneOS().equals("8"))
            throw new Exception("testUpdateVersioneOS FAILED: dato non correttamente aggiornato");
        System.out.println("----------------testUpdateVersioneOS PASSED---------------");
    }

    private static void testInsertApp(AppService appServiceInstance) throws Exception {
        System.out.println("-------------testInsertApp inizio-------------");
        App appDaInserire = new App("instagram", LocalDate.of(2018, 7, 5), LocalDate.of(2016, 7, 5), "CDC400");
        appServiceInstance.inserisciNuovo(appDaInserire);
        if (appServiceInstance.caricaSingoloElemento(appDaInserire.getId()) == null)
            throw new Exception("testInsertApp FAILED: cellulare non presente sul db");
        System.out.println("----------------testInsertApp PASSED---------------");
    }

    private static void testAggiornaVersioneEDataApp(AppService appServiceInstance, SmartphoneService smartphoneServiceInstance) throws Exception {
        System.out.println("-------------testAggiornaVersioneEDataApp inizio-------------");
        App appDaInserire = new App("instagram", LocalDate.of(2018, 7, 5), LocalDate.of(2016, 7, 5), "CDC400");
        appServiceInstance.inserisciNuovo(appDaInserire);
        if (appServiceInstance.caricaSingoloElemento(appDaInserire.getId()) == null)
            throw new Exception("testAggiornaVersioneEDataApp FAILED: cellulare non presente sul db");
        Smartphone cellulareDaInserire = new Smartphone("Samsung", "GalaxyA50", 200, "7");
        smartphoneServiceInstance.inserisciNuovo(cellulareDaInserire);

        smartphoneServiceInstance.aggiornaVersioneEDataApp(cellulareDaInserire.getId(), appDaInserire.getId(), "8");
        if (!smartphoneServiceInstance.caricaSingoloElemento(cellulareDaInserire.getId()).getVersioneOS().equals("8"))
            throw new Exception("testAggiornaVersioneEDataApp FAILED: dato non correttamente aggiornato");

        System.out.println("----------------testAggiornaVersioneEDataApp PASSED---------------");
    }

    private static void testDisinstallaApp(AppService appServiceInstance, SmartphoneService smartphoneServiceInstance) throws Exception {
        System.out.println("-------------testDisinstallaApp inizio-------------");

        App appDaInserire = new App("WhatsApp", LocalDate.of(2015, 5, 10),
                LocalDate.of(2015, 5, 10), "META001");
        appServiceInstance.inserisciNuovo(appDaInserire);

        Smartphone smartphoneDaInserire = new Smartphone("Samsung", "GalaxyS10", 500, "10");
        smartphoneServiceInstance.inserisciNuovo(smartphoneDaInserire);

        // installo app
        smartphoneDaInserire.getApp().add(appDaInserire);
        smartphoneServiceInstance.aggiorna(smartphoneDaInserire);

        // disinstallo
        smartphoneServiceInstance.disinstallaApp(smartphoneDaInserire.getId(), appDaInserire.getId());

        // ricarico smartphone
        Smartphone smartphoneCaricato = smartphoneServiceInstance.caricaSingoloElementoEager(smartphoneDaInserire.getId());

        // verifico che non ci siano più app
        if (smartphoneCaricato.getApp() != null && !smartphoneCaricato.getApp().isEmpty())
            throw new Exception("testDisinstallaApp FAILED: app non disinstallata");

        System.out.println("----------------testDisinstallaApp PASSED---------------");
    }

    private static void testRimozioneCompletaSmartphone(AppService appServiceInstance,
                                                        SmartphoneService smartphoneServiceInstance) throws Exception {

        System.out.println("-------------testRimozioneCompletaSmartphone inizio-------------");

        // 1. Inserisci le app
        App app1 = new App("Instagram", LocalDate.of(2018, 7, 5),
                LocalDate.of(2016, 7, 5), "CDC400");
        App app2 = new App("Facebook", LocalDate.of(2017, 3, 3),
                LocalDate.of(2015, 3, 3), "META200");

        appServiceInstance.inserisciNuovo(app1);
        appServiceInstance.inserisciNuovo(app2);

        // 2. Ricarica le app dal DB per renderle managed
        app1 = appServiceInstance.caricaSingoloElemento(app1.getId());
        app2 = appServiceInstance.caricaSingoloElemento(app2.getId());

        // 3. Inserisci lo smartphone e collega le app già managed
        Smartphone smartphone = new Smartphone("Samsung", "GalaxyA50", 200, "7");
        smartphone.getApp().add(app1);
        smartphone.getApp().add(app2);

        smartphoneServiceInstance.inserisciNuovo(smartphone);

        // Rimuovo lo smartphone
        smartphoneServiceInstance.rimuovi(smartphone.getId());

        // Verifico che lo smartphone sia stato eliminato
        if (smartphoneServiceInstance.caricaSingoloElemento(smartphone.getId()) != null)
            throw new Exception("testRimozioneCompletaSmartphone FAILED");

        System.out.println("----------------testRimozioneCompletaSmartphone PASSED---------------");
    }

}
