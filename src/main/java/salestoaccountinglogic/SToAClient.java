package salestoaccountinglogic;


import file.FileHandler;
import java.util.ArrayList;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import model.AppConstants;
import model.CacheModel;
import util.AppUtil;

import io.swagger.client.model.RelationServiceData;

public class SToAClient {

    // key is oct id , value sf id

    private static Map<String, String> clientsMapping = new HashMap<>();
    // key is Import id , value Octopus external id
    private static Map<String, String> newClientsMapping = new HashMap<>();

    private static Set<RelationServiceData> allClients = new HashSet<>();

    // new clients, to be used when uploading
    private static Set<RelationServiceData> newOrEditedClients = new HashSet<>();

    public static RelationServiceData getClientFromExtID(String extID) {
        if (extID == null) {
            return null;
        }
        for (RelationServiceData relation : allClients) {
            if ((relation.getRelationIdentificationServiceData().getExternalRelationId()+ "").equals(extID)) {
                return relation;
            }
        }
        return null;
    }

    public static RelationServiceData getClientFromExtID(int extID) {
        if (extID == 0) {
            return null;
        }
        for (RelationServiceData relation : allClients) {
            if ((relation.getRelationIdentificationServiceData().getExternalRelationId() == extID)) {
                return relation;
            }
        }
        return null;
    }

    public static boolean clientHasMapping(RelationServiceData client) {
        return clientsMapping
                .containsValue(client.getRelationIdentificationServiceData().getExternalRelationId()+ "");
    }

    /*
     * Use this method when adding a new or edited clients
     */
    public static void addNewOrEditedClient(RelationServiceData client) {
        allClients.add(client);
        newOrEditedClients.add(client);
    }

    /*
     * When creating a new client, check with this method first if a client with
     * this VATNr doesn't already exist
     */
    public static RelationServiceData getClientByVATNr(String VATnr) {
        // private clients don't need a VAT nr
        if (isPrivate(VATnr)) {
            return null;
        }
        for (RelationServiceData client : allClients) {
            if (VATnr.equals(SToAField.toAlphaNum(client.getVatNr()))) {
                return client;
            }
        }
        return null;
    }

    public static boolean isPrivate(String VATnr) {
        return AppConstants.particulierCode.equals(VATnr);
    }

    /*
     * Use this method to save already existing clients
     */
    public static void addCachedClients(Collection<RelationServiceData> clients) {
        Set<RelationServiceData> clientsWithoutExtID = new HashSet<>();
        // seperate clients with and without ext ID
        for (RelationServiceData client : clients) {
            if (client.getRelationIdentificationServiceData().getExternalRelationId() == 0) {
                clientsWithoutExtID.add(client);
            } else {
                addCachedClient(client);
            }
        }
        // give clients without ext ID a valid ID
        for (RelationServiceData client : clientsWithoutExtID) {
            client.getRelationIdentificationServiceData().setExternalRelationId(getValidExternalID());
            // add edited client
            addNewOrEditedClient(client);
        }

    }

    public static Set<RelationServiceData> getAllClients() {
        return allClients;
    }

    public static Set<RelationServiceData> getNewOrEditedClients() {
        return newOrEditedClients;
    }

    /*
     * If a cached client has an ext ID, add
     */
    private static void addCachedClient(RelationServiceData client) {
        allClients.add(client);
    }

    /*
     * When adding new client this method is used to retrieve a valid extID
     */
    public static int getValidExternalID() {
        // valid ext ID's start with 1
        int i = 1;
        while (i < Integer.MAX_VALUE) {
            // ID not yet used
            if (getClientFromExtID(i) == null) {
                return i;
            }
            i++;
        }
        // more clients than Integer values from 1 to MAX
        return 0;
    }

    public static boolean clientIsValid(RelationServiceData client) {
        // check Octopusexternalid, VATNR,CountryCode,IBanNr,BicCode
        if (!fieldIsValid(ClientFields.OctopusExternalID,
                client.getRelationIdentificationServiceData().getExternalRelationId() + "")) {
            return false;
        }
        // an Octopus relation object returns a formatted VAT nr
        if (!fieldIsValid(ClientFields.BTWNummer,
                SToAField.toAlphaNum(client.getVatNr()))) {
            return false;
        }
        if (!fieldIsValid(ClientFields.LandCode, client.getCountry())) {
            return false;
        }
        if (!fieldIsValid(ClientFields.IBANNummer, client.getIbanAccountNr())) {
            return false;
        }
        if (!fieldIsValid(ClientFields.BICCODE, client.getBicCode())) {
            return false;
        }
        return true;
    }

    public static void init() {
        // build client mapping
        List<String[]> clientMapLines = FileHandler.parseCSV(AppUtil
                .mergeFileNameAndFolderName(AppConstants.clientMapFile,
                        AppConstants.configDir));
        FileHandler.cacheCSVMapping(clientMapLines, clientsMapping);

    }

    public static String getExternalOctopusID(String clientID) {
        return clientsMapping.get(clientID);
    }

    public static String getClientLanguageSuggestion(String countryCode) {
        String language = SToAField
                .getLanguageSuggestionFromMapping(countryCode);
        if (language == null) {
            language = AppConstants.defaultLanguage;
        }
        return language;

    }

    public static void addNewClientMapping(String importID,
                                           RelationServiceData client) {
        // insert new intended mapping
        clientsMapping.put(importID, client.getRelationIdentificationServiceData().getExternalRelationId() + "");
        newClientsMapping.put(importID, client.getRelationIdentificationServiceData().getExternalRelationId() + "");

    }

    public static Map<String, String> getNewClientsMapping() {
        return newClientsMapping;
    }

    public static List<String> getAllClientIDsLinkedToOctID(String octID) {
        List<String> foundIDs = new ArrayList<>();
        for (Entry<String, String> link : clientsMapping.entrySet()) {
            if (link.getValue().equals(octID)) {
                foundIDs.add(link.getKey());
            }
        }
        return foundIDs;
    }

    public static Set<RelationServiceData> getToUploadValidRelations() {

        Set<RelationServiceData> toUploadRelation = new HashSet<>();
        for (RelationServiceData client : newOrEditedClients) {
            // only upload linked new clients
            if (!CacheModel.getClients().contains(client)) {
                if (clientHasMapping(client)) {
                    toUploadRelation.add(client);
                }
            } // or edited existing clients
            else {
                toUploadRelation.add(client);
            }

        }

        return toUploadRelation;
    }
    public static void removeClientLinksFromFailedUploadClients(List<String> failedClientUploadOctID){
        //remove all links to failed upload clients
        for (String octID : failedClientUploadOctID) {
            //System.out.println("Client with external Octopus ID: "+octID+ " failed.");
            for (String clientID : getAllClientIDsLinkedToOctID(octID)) {
                clientsMapping.remove(clientID);
            }
        }
    }
    // all mapped clients are saved in map so overwrite
    public static void saveClientMapping() {
        FileHandler.flushCSVMapping(clientsMapping, new String[]{"ClientID",
                "OctopusExternalClientID"}, AppUtil.mergeFileNameAndFolderName(
                AppConstants.clientMapFile, AppConstants.configDir));
    }

    // used in edit client window
    public static boolean fieldIsValid(ClientFields field, String s) {

        switch (field) {
            case OctopusExternalID:
                return (SToAField.isInteger(s)) && SToAField.isNotOptional(s);
            case BTWNummer:
                return (SToAField.isBTWNumber(s)) && SToAField.isNotOptional(s);
            case NrOfExperitiationDays:
                return (SToAField.isInteger(s)) && SToAField.isNotOptional(s);
            case LandCode:
                return SToAField.isCountryCode(s);
            case IBANNummer:
                return SToAField.IBAN_is_valid(s) || !SToAField.isNotOptional(s);
            case BICCODE:
                return SToAField.BIC_is_valid(s) || !SToAField.isNotOptional(s);
            default:
                return true;
        }

    }


    // all fields that are filled when creating new client
    public enum ClientFields {

        OctopusExternalID, Naam, Contact, Telefoon, Email, StraatEnNummer, Postcode, Gemeente, LandCode, BTWNummer, IBANNummer, BICCODE, BookingAccount, NrOfExperitiationDays, Language, BTWPlichtigheid
    }
}