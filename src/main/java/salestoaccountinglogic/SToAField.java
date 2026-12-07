package salestoaccountinglogic;


import file.FileHandler;
import gui.component.custom.OKNotificationWindow;

import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.iban4j.Iban;
import org.iban4j.IbanFormatException;
import org.iban4j.IbanUtil;
import org.iban4j.Bic;
import org.iban4j.BicFormatException;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import model.AppConstants;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import util.AppUtil;

//Here comes the code concerning, checking, parsing and converting fields
public class SToAField {
//"Fact nr","Credit nota nr","Client-Auto-ID","Accountnaam","Factuurstraat","Factuurpostcode",
//"Factuurplaats","Factuurland","BTW","Factuur datum","Vervaldag","Uw ref.",
//"Verzending en afhandeling","Payment Terms",
//"Alg. Totaal incl BTW",-> the total amount 
//"Total BTW - TVA at 6%","Totaal BTW aan 6%", -> the amount calculated with 6 VAT, and the actual amount of VAT
//"Total BTW - TVA at 21%","Totaal BTW aan 21%", -> same as above, these two need to come on seperate lines
//"Shipping and Handling BTW - TVA %" the VAT code for shipping and handling, corresponds to the highest amount
//
    // all fields in order from imported csv with booking lines

    public enum ImportFields {

        FactuurNummer, CreditNotaNummer, KlantID, Naam, StraatEnNummer, Postcode,
        Gemeente, Land, BTWNummer, FactuurDatum, VervalDatum, Referentie,
        ShippingAndHandlingAmount, NrOfExperitiationDays,
        BoekingBedragInclBTW, BTW6Total, BTW6Amount, BTW21Total, BTW21Amount, ShippingAndHandlingVATCode
    }


    public enum VATLiability {
        ParticulierBelgium,
        ParticulierEurope,
        ParticulierOutsideEU,
        CorporationBelgium,
        CorporationEurope,
        CorporationOutsideEU
    }

    // Specifieer de taal van de relatie : 0 - Nederlands , 1 - Frans , 2 -
    // Engels
    public enum Language {

        Dutch, French, English
    }

    // from country code to booking account id
    private static Map<String, String> bookingAccount = new HashMap<>();
    private static Map<String, String> countryCodeMapping = new HashMap<>();
    private static Map<String, String> languageMapping = new HashMap<>();
    private static Map<String, String> vatLiabilityNameMapping = new HashMap<>();

    /*
     * different for each client
     */
    public static String getBookingAccountSuggestion(String countryCode) {
        return bookingAccount.get(countryCode);
    }

    /*
     * all mapping initialisation is done here
     */
    public static void init() {
        // map Vat type on it's name
        vatLiabilityNameMapping
                .put("1", VATLiability.CorporationBelgium.name());
        vatLiabilityNameMapping.put("4", VATLiability.CorporationEurope.name());
        vatLiabilityNameMapping
                .put("7", VATLiability.ParticulierBelgium.name());
        vatLiabilityNameMapping.put("8", VATLiability.ParticulierEurope.name());
        vatLiabilityNameMapping.put("6", VATLiability.CorporationOutsideEU.name());
        vatLiabilityNameMapping.put("9", VATLiability.ParticulierOutsideEU.name());

        // map English country name to ISO-2 letter Country Code
        System.out.println(AppUtil
                .mergeFileNameAndFolderName(AppConstants.countryCodeMapFile,
                        AppConstants.configDir));
        List<String[]> countryCodes = FileHandler.parseCSV(AppUtil
                .mergeFileNameAndFolderName(AppConstants.countryCodeMapFile,
                        AppConstants.configDir));
        FileHandler.cacheCSVMapping(countryCodes, countryCodeMapping);
        // map country code to a language (int)
        List<String[]> languages = FileHandler.parseCSV(AppUtil
                .mergeFileNameAndFolderName(AppConstants.languageMapFile,
                        AppConstants.configDir));
        FileHandler.cacheCSVMapping(languages, languageMapping);
        // Map booking accounts from country code to booking account id
        List<String[]> bookingAccounts = FileHandler.parseCSV(AppUtil
                .mergeFileNameAndFolderName(AppConstants.bookingAccountMapFile,
                        AppConstants.configDir));
        FileHandler.cacheCSVMapping(bookingAccounts, bookingAccount);

    }

    public static String getVATLiabilityName(String vatType) {
        return vatLiabilityNameMapping.get(vatType);
    }

    public static String getVATLiabilityCodeByname(String vatName) {
        return AppUtil.getKeyByValue(vatLiabilityNameMapping, vatName);
    }

    public static String getLanguageSuggestionFromMapping(String countryCode) {
        return languageMapping.get(countryCode);
    }

    public static String getlanguagedescription(int languageCode) {
        return SToAField.Language.values()[languageCode].name();
    }

    public static String getCountryCodeFromCountryName(String countryName) {
        if (countryCodeMapping.containsKey(countryName)) {
            return countryCodeMapping.get(countryName);
        }
        return "Country code suggestion not found";
    }

    public static boolean isAlphaNumeric(String s) {
        return s.matches("^[a-zA-Z0-9]*$");
    }

    public static String getCountryCodeFromBTWNr(String BTWNr) {
        if (BTWNr.length() >= 2) {
            return BTWNr.substring(0, 2);
        }
        return "";
    }
    static Map<String, Boolean> VATcheckCache = new HashMap<>();

    public static boolean isBTWNumber(String BTWNr) {
        String newBTWNr = toAlphaNum(BTWNr);
        if (newBTWNr == null || newBTWNr.length() < 2) {
            return false;
        }

        // Controle op 'PARTICULIER' code
        if (newBTWNr.equalsIgnoreCase(AppConstants.particulierCode)) {
            return true;
        }
        // Andorrees belastingnummer, bijvoorbeeld F003417Y of F-003417-Y.
        if (newBTWNr.matches("(?i)[ACDEFGLOPU][0-9]{6}[A-Z]")) {
            return true;
        }
        String countryCode = newBTWNr.substring(0, 2).toUpperCase();

        switch (countryCode) {
            case "BE":
                return newBTWNr.matches("^BE[0-1][0-9]{9}$") || newBTWNr.matches("^BE[0-9]{9}$");
            case "NL":
                return newBTWNr.matches("^NL[0-9]{9}B[0-9]{2}$");
            case "DK":
                return newBTWNr.matches("^DK[0-9]{8}$");
            case "DE":
                return newBTWNr.matches("^DE[0-9]{9}$");
            case "FR":
                return newBTWNr.matches("^FR[0-9A-Za-z]{2}[0-9]{9}$");
            case "ES":
                return newBTWNr.matches("^ES[A-Za-z][0-9]{7}[A-Za-z]$")
                        || newBTWNr.matches("^ES[0-9]{8}[A-Za-z]$")
                        || newBTWNr.matches("^ES[A-Za-z][0-9]{8}$");
            case "LU":
                return newBTWNr.matches("^LU[0-9]{8}$");
            case "SE":
                return newBTWNr.matches("^SE[0-9]{12}$");
            case "AT":
                return newBTWNr.matches("^ATU[0-9]{8}$");
            case "SI":
                return newBTWNr.matches("^SI[0-9]{8}$");
            case "GB":
                return newBTWNr.matches("^GB[0-9]{9}$") || newBTWNr.matches("^GB[0-9]{12}$");
            case "HA": // GB health authority
                return newBTWNr.matches("^HA[0-9]{3}$");
            case "CH":
                return newBTWNr.matches("^CHE[0-9]{9}$");
            case "IT":
                return newBTWNr.matches("^IT[0-9]{11}$");
            case "PL":
                return newBTWNr.matches("^PL[0-9]{10}$");
            default:
                // Indien landcode gekend maar geen regex gedefinieerd
                if (countryCodeMapping.containsValue(getCountryCodeFromBTWNr(newBTWNr))) {
                    if (!AppConstants.BTWFormatNotSupportedMessage) {
                        OKNotificationWindow.openError("Country code found: " + getCountryCodeFromBTWNr(BTWNr)
                                + " but the BTW format is not supported. Contact the developer.", true);
                        AppConstants.BTWFormatNotSupportedMessage = true;
                    }
                    return true; // aanvaard het, met waarschuwing
                }
                // Particulier fallback (indien geen geldige countrycode)
                return isBTWNrParticulier(BTWNr);
        }
    }



    public static boolean isBTWNrParticulier(String BTWNr) {
        return BTWNr != null && BTWNr.trim().equalsIgnoreCase(AppConstants.particulierCode);
    }

    public static Date parseDate(String s) {
        try {
            DateFormat SFFormat = new SimpleDateFormat("d/MM/yyyy");
            return SFFormat.parse(s);
        } catch (ParseException e) {
            return null;
        }
    }



    public static LocalDate stringToLocalDate(String s) {
        return LocalDate.parse(s, DateTimeFormatter.ofPattern("d/MM/yyyy"));

    }

    public static Double parseDouble(String s) throws NumberFormatException, ParseException {
        NumberFormat format = NumberFormat.getInstance(Locale.FRANCE);
        if (s.length() != 0) {
            Number number = format.parse(s);
            return number.doubleValue();
        }
        return (double) 0;

    }

    public static String doubleToString(double d) {
        NumberFormat format = NumberFormat.getInstance(Locale.FRANCE);
        return format.format(d);

    }

    // Convert booking date (DD/MM/YYYY) to 201407 (YYYYMM)
    public static int getPeriodSuggestion(String date) {
        Date bookingDate = parseDate(date);
        Calendar cal = Calendar.getInstance();
        cal.setTime(bookingDate);
        // January is 0
        String period = cal.get(Calendar.YEAR) + ""
                + String.format("%02d", (cal.get(Calendar.MONTH) + 1));
        return Integer.parseInt(period);
    }
public static boolean BIC_is_valid(String BICstr){
    try {
        Bic bic = Bic.valueOf(BICstr);
       return true;
    } catch (BicFormatException e) {
        return false;
    }
}
    public static boolean IBAN_is_valid(String IBANstr){
        try {
            Iban iban = Iban.valueOf(IBANstr);
            return true;
        } catch (IbanFormatException e) {
            return false;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
//source OCtopus:https://login.octopus.be/manual/NL/management_relations_import.htm

    /**
     * Omschrijving 0 Onbekend 1 Belgische BTW-plichtige 4 Intracommunautaire
     * BTW-plichtige 6 BTW-plichtige buiten EU 7 Particulier Belgie 8
     * Particulier EU 9 Particulier niet EU
     */
    // return BTWplichtigheid based on BTWnumber
    public static String getBTWPlichtigheid(String BTWNr, String countryName) {

        String countryCode = getCountryCodeFromCountryName(countryName);

        if ("AD".equals(countryCode)) {
            return isBTWNrParticulier(BTWNr) ? "9" : "6";
        }
        // particulier
        if (isBTWNrParticulier(BTWNr)) {
            // belg
            if (countryName.equals("Belgium")) {
                return "7";
            } // europees
            else {
                return "8";
            }
        } // Onderneming
        else {
            // belg
            if (BTWNr.startsWith("BE")) {
                return "1";
            } // europees
            else {
                return "4";
            }
        }

    }

    public static boolean isCorrectDate(String s) {
        try {
            DateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
            // to check if date can exist, eg. feb 31 2007 doesn't
            formatter.setLenient(false);
            formatter.parse(s);
        } catch (ParseException e) {
            return false;
        }
        return true;
    }

    public static boolean isInteger(String s) {
        try {
            Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return false;
        }
        // only got here if we didn't return false
        return true;
    }

    public static boolean isDouble(String s) {
        try {
            NumberFormat format = NumberFormat.getInstance(Locale.FRANCE);
            Number number = format.parse(s);
            double d = number.doubleValue();
        } catch (NumberFormatException | ParseException e) {
            return false;
        }
        return true;
    }

    public static boolean isNotOptional(String s) {
        if (s == null) {
            return false;
        }
        return !s.equals("");
    }

    public static boolean hasMaximumLength(String s, int l) {
        return s.length() <= l;
    }

    public static String getMuntCode() {
        return AppConstants.muntCode;
    }

    public static boolean isCountryCode(String countryCode) {
        return countryCodeMapping.values().contains(countryCode);
    }

    /*
     * based on the amount of VAT payed, determine code
     */
    public static String getBTWCodeSuggestion(String BTW6, String BTW21) {
        //if something goes wrong with the parsing output default 00 code
        try {

            double btw6 = parseDouble(BTW6);
            double btw21 = parseDouble(BTW21);
            // 21
            if (btw21 != 0) {
                return "21";
            } // 6
            else if (btw6 != 0) {
                return "06";
            } else // intra communotaire
            if (btw6 == 0 && btw21 == 0) {
                return "CM";

            }
        } catch (Exception e) {

        }
        // error
        return "00";

    }

    /*
     * vat numbers received from webservice can contain dots which complicate
     * the error detecting
     */
    public static String toAlphaNum(String s) {
        return s.replaceAll("[^0-9A-Za-z]+", "");
    }

}
