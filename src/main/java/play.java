/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Harald
 */


import io.swagger.client.ApiException;
import io.swagger.client.api.AuthenticationApi;
import io.swagger.client.api.BookyearsApi;
import io.swagger.client.api.DossiersApi;
import io.swagger.client.model.BookyearServiceData;
import io.swagger.client.model.Credentials;
import io.swagger.client.model.DossierServiceData;
import java.util.List;
import java.util.logging.Level;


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

    public static void main(String[] a) {

//        String test = "2015-12-31";
//        DateTimeFormatter formatter = new DateTimeFormatter(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
//        OffsetDateTime.parse(test, formatter);


        String SoftwareHouseUuid = "129a451c-1f79-4702-8ebd-17415ece1014";
        String UN = "U15070002";
        String PW = "P15070002mob";
////        UN = "harald@D05000000";
////        PW= "harald";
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
             String dossierToken = dossiersApi.connectDossier(dossierId, token,0).getDossiertoken();

             BookyearsApi bookYearsApi = new BookyearsApi();
             List <BookyearServiceData> bookyearServiceDataArray = bookYearsApi.getBookyears(dossierId, dossierToken);


        } catch (ApiException ex) {
            System.out.println("fail");
        }
    }

}