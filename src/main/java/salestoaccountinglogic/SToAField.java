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

        ParticulierBelgium, ParticulierEurope, CorporationBelgium, CorporationEurope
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
        //Search for numeric and alpha characters.
        String new_BTWNr = toAlphaNum(BTWNr);
        System.out.println(new_BTWNr);
        if (new_BTWNr.length() < 2) {
            return false;
        }
        // X: a letter or digit; 9: a digit
        String countryCode = new_BTWNr.substring(0, 2);
        // 1 block of 10 digits (BE0999999999) or (BE1999999999) or
        // (BE999999999)
        if (countryCode.equals("BE")) {
            return new_BTWNr.matches("^BE[0-1][0-9]{9}$")
                    || new_BTWNr.matches("^BE[0-9]{9}$");
        } // 1 block of 12 characters (NL999999999B99)
        else if (countryCode.equals("NL")) {
            return new_BTWNr.matches("^NL[0-9]{9}B[0-9]{2}$");
        }// 1 block of 8 characters (DK99999999)
        else if (countryCode.equals("DK")) {
            return new_BTWNr.matches("^DK[0-9]{8}$");
        } // 1 block of 9 digits (DE999999999)
        else if (countryCode.equals("DE")) {
            return new_BTWNr.matches("^DE[0-9]{9}$");
        } // 1 block of 2 characters, 1 block of 9 digits (FRXX999999999)
        else if (countryCode.equals("FR")) {
            return new_BTWNr.matches("^FR[0-9A-Za-z]{2}[0-9]{9}$");
        } // 1 block of 9 characters (ESX9999999X)
        // The first and last characters may be alpha or numeric; but they may
        // not both be numeric.
        else if (countryCode.equals("ES")) {
            return new_BTWNr.matches("^ES[A-Za-z][0-9]{7}[A-Za-z]$")
                    || new_BTWNr.matches("^ES[0-9]{8}[A-Za-z]$")
                    || new_BTWNr.matches("^ES[A-Za-z][0-9]{8}$");
        } // 1 block of 8 digits LU99999999
        else if (countryCode.equals("LU")) {
            return new_BTWNr.matches("^LU[0-9]{8}$");
        } // 12 characters
        else if (countryCode.equals("SE")) {
            return new_BTWNr.matches("^SE[0-9]{12}$");
        }else if (countryCode.equals("AT")) {
            return new_BTWNr.matches("^ATU[0-9]{8}$");
        } 
        else if (countryCode.equals("ES")) {
            return new_BTWNr.matches("^SI[0-9]{8}$");
        } //GB health authorities: HA then 3 digits
        else if (countryCode.equals("HA")) {
            return new_BTWNr.matches("^HA[0-9]{3}$");
        } //GB standarad 9 digits GB999 9999 73
        else if (countryCode.equals("GB")) {
            return new_BTWNr.matches("^GB[0-9]{11}$");
        }
        //CHE 9 numeric digits plus TVA/MWST/IVA
        else if (countryCode.equals("CH")) {
            return new_BTWNr.matches("^CHE[0-9]{9}$");
        } else if (countryCode.equals("IT")) {
            return new_BTWNr.matches("^IT[0-9]{11}$");
        } else if (countryCode.equals("PL")) {
            return new_BTWNr.matches("^PL[0-9]{10}$");
        } else if (countryCodeMapping.containsValue(getCountryCodeFromBTWNr(new_BTWNr))) {
            if (!AppConstants.BTWFormatNotSupportedMessage) {
                OKNotificationWindow.openError("Country code found: " + getCountryCodeFromBTWNr(BTWNr) + " but the BTW format is not supported, contact developper.", true);
                AppConstants.BTWFormatNotSupportedMessage = true;
            }
            return true;
        } // particulier so no BTW number, but it can't be empty
        else {
            return isBTWNrParticulier(BTWNr);
        }
    }

    public static Date parseDate(String s) {
        try {
            DateFormat SFFormat = new SimpleDateFormat("d/MM/yyyy");
            return SFFormat.parse(s);
        } catch (ParseException e) {
            return null;
        }
    }

    public static boolean isBTWNrParticulier(String BTWNr) {
        return BTWNr.equals(AppConstants.particulierCode);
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
