package webcomm;

import io.swagger.client.ApiException;
import io.swagger.client.api.BookyearsApi;
import io.swagger.client.api.JournalsApi;
import io.swagger.client.api.RelationsApi;
import io.swagger.client.api.VatCodesApi;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

import model.CacheModel;

import io.swagger.client.model.BookyearServiceData;
import io.swagger.client.model.JournalServiceData;
import io.swagger.client.model.VatCodeServiceData;

import io.swagger.client.model.RelationServiceData;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.AppConstants;
import util.AppUtil;

/*
 * This class contains all methods used to communicate with the Octopus WS
 * These methods will be executed after use of the program, flushing
 */
public class WSACache1 extends WSAcces {

    private static WSAcces instance;

    public WSACache1() {
        super("Please wait while the application caches existing data.");
    }

    // cache
    @Override
    public void execute(String dossierToken) {

        try {
            // retrieve all relations
            // filter out the relations that aren't needed, we only need clients
            Set<RelationServiceData> octClients = new HashSet<>();
            RelationsApi relationsApi = new RelationsApi();
            // The null argumenst are optional search parameters  
            System.out.println(AppConstants.dossierID + " "+ dossierToken);
            List<RelationServiceData> relationServiceDataArray = relationsApi.getRelations(AppConstants.dossierID, dossierToken, null, null, null, null);
            for (RelationServiceData relation : relationServiceDataArray) {
                //warning TODO keep non-clients out
                //download all clients/leveranciers not to copy, an external id
                if (relation.getClient()){
                    octClients.add(relation);
                }
            }
            CacheModel.setOctClients(octClients);
            //Cache all bookyears and their respective journals
            Map<BookyearServiceData, List<JournalServiceData>> bookYearJournalMap = new HashMap<>();
            BookyearsApi bookYearsApi = new BookyearsApi();
            List<BookyearServiceData> bookyearServiceDataArray;
            bookyearServiceDataArray = bookYearsApi.getBookyears(AppConstants.dossierID, dossierToken);
            for (BookyearServiceData bookyear : bookyearServiceDataArray) {
                JournalsApi journalsApi = new JournalsApi();
                List<JournalServiceData> journalServiceDataArray = journalsApi.getJournals(AppConstants.dossierID,
                        bookyear.getBookyearKey().getId(), dossierToken);
                bookYearJournalMap.put(bookyear,
                        journalServiceDataArray);
            }
            CacheModel.setAllBookYearsMappedToJournals(bookYearJournalMap);

            // cache VAT codes
            VatCodesApi vatCodesApi = new VatCodesApi();
            List<VatCodeServiceData> vatCodesList = vatCodesApi.getVatCodes(AppConstants.dossierID, dossierToken);

            SortedMap<String, VatCodeServiceData> vatCodesMap = new TreeMap<>();
            for (VatCodeServiceData vatCode : vatCodesList) {
                vatCodesMap.put(vatCode.getCode(), vatCode);
            }
            CacheModel.setVatCodes(vatCodesMap);
        } catch (ApiException ex) {
            Logger.getLogger(WSACache1.class.getName()).log(Level.SEVERE, null, ex);
            AppUtil.saveToLog(ex.getResponseBody());
        }

    }

    public static WSAcces getInstance() {
        if (instance == null) {
            instance = new WSACache1();
        }
        return instance;
    }

}
