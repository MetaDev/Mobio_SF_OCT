/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Harald
 */


import gui.component.custom.OKNotificationWindow;
import io.swagger.client.ApiException;
import io.swagger.client.api.AuthenticationApi;
import io.swagger.client.api.BookyearsApi;
import io.swagger.client.api.DossiersApi;
import io.swagger.client.api.RelationsApi;
import io.swagger.client.model.BookyearServiceData;
import io.swagger.client.model.Credentials;
import io.swagger.client.model.DossierServiceData;
import io.swagger.client.model.RelationServiceData;
import model.AppConstants;
import salestoaccountinglogic.SToAClient;
import util.AppUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

import gui.component.custom.OKNotificationWindow;
import io.swagger.client.ApiException;
import io.swagger.client.api.RelationsApi;
import io.swagger.client.model.RelationServiceData;
import salestoaccountinglogic.SToAClient;
import util.AppUtil;
import webcomm.WSAFlush;

import javax.crypto.spec.PSource;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

import static model.AppConstants.dossierID;
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Harald
 */
public class play {




        private static final Logger LOG = Logger.getLogger(play.class.getName());

        /**
         * Repairs all relations that have externalRelationId == 0 by:
         *  - fetching all relations from Octopus
         *  - assigning new valid external IDs (via SToAClient.addCachedClients)
         *  - uploading all new/edited relations via insertUpdateRelation
         *
         * No bookings are involved here; this is a one-off cleanup / maintenance routine.
         *
         * @param dossierID    the connected dossier id
         * @param dossierToken the dossier token returned by DossiersApi.connectDossier(...)
         */
        public static void repairAndUploadAllExternalIds(int dossierID, String dossierToken) throws ApiException {
            RelationsApi relationsApi = new RelationsApi();
            List<RelationServiceData> toUpload = new ArrayList<>();
            try {
                List<RelationServiceData> relationServiceDataArray = relationsApi.getRelations(dossierID, dossierToken, null, 0, "", "");
                // 2) Let SToAClient assign external IDs where missing
                //    - caches all
                //    - for extId == 0 -> assigns new via getValidExternalID()
                //    - stores edited relations in newOrEditedClients
                int i=10;
                for (RelationServiceData r : relationServiceDataArray) {

                    try {
                        i++;
                        //change ext id if not a client
                        if (!r.getClient()){
//                            System.out.println(r.getRelationIdentificationServiceData().getExternalRelationId());
//                            System.out.println(r.getName());
//                        System.out.println(r.getCountry());
//                        System.out.println(r);
//                        r.setCurrencyCode("EUR");
                            String c = r.getCountry();
                            System.out.println("code"+c);
                            if (c != null && c.trim().isEmpty()) {
                                r.setCountry(null);
                                System.out.println("emptynow");
                            }
                            r.getRelationIdentificationServiceData().setExternalRelationId(null);
                            relationsApi.insertUpdateRelation(dossierID, dossierToken, r);


                        }
//                        upload

                    } catch (ApiException ex) {
                        System.out.println(ex.getResponseBody());
                        System.out.println(r.getName());
                        System.out.println(r.getCountry());
                        System.out.println(r);
                    }
                }


            } catch (ApiException e) {
                throw new RuntimeException(e);
            }
        }


    public static void main(String[] a) {

//        String test = "2015-12-31";
//        DateTimeFormatter formatter = new DateTimeFormatter(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
//        OffsetDateTime.parse(test, formatter);


        String SoftwareHouseUuid = "129a451c-1f79-4702-8ebd-17415ece1014";
        String UN = "U15070002";
        String PW = "P15070002mob";
//        String UN = "harald@D05000000";
//        String PW= "harald";
//        
        Credentials credentials = new Credentials();
        credentials.setUser(UN);
        credentials.setPassword(PW);
        AuthenticationApi authentication = new AuthenticationApi();
        try {
            String token = authentication.authenticateUser(SoftwareHouseUuid,credentials).getToken();


            DossiersApi dossiersApi = new DossiersApi();
            List<DossierServiceData> dossierServiceDataArray = dossiersApi.getDossiers(token);
            for (DossierServiceData d : dossierServiceDataArray) {
                System.out.println(d.getDossierKey());
                System.out.println(d.getDossierDescription());
            }

             int dossierId = (int) dossierServiceDataArray.get(0).getDossierKey().getId();
            System.out.println("deze"+dossierServiceDataArray.get(0).getDossierDescription());
             String dossierToken = dossiersApi.connectDossier(dossierId, token,0).getDossiertoken();

             BookyearsApi bookYearsApi = new BookyearsApi();
             List <BookyearServiceData> bookyearServiceDataArray = bookYearsApi.getBookyears(dossierId, dossierToken);
            repairAndUploadAllExternalIds(dossierId,dossierToken);

        } catch (ApiException ex) {
            System.out.println(ex.getResponseBody());
        }
    }

}