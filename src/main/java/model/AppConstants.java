package model;

import io.swagger.client.model.BookyearServiceData;
import io.swagger.client.model.JournalServiceData;

//save all enums, filenames from config, ... here
public class AppConstants {
        public static int dossierID;
        public static String SoftwareHouseUuid = "129a451c-1f79-4702-8ebd-17415ece1014";
	
     
        
	public static final String clientMapFile = "clientMap.csv";
	public static final String bookingAccountMapFile = "bookingAccountMap.csv";
	public static final String countryCodeMapFile = "countryCodeMap.csv";
	public static final String languageMapFile = "languageMap.csv";
	public static final String preferenceFile = "preferences.csv";
	public static final String muntCode = "EUR";
	public static final String particulierCode = "Particulier";
	public static String defaultLanguage = "2";
	public static final String shippingAndHandlingReference = "Shipping and Handling";
	private static String userName = "";
	private static String passWord = "";
	public static String logFile = "log.txt";
        
         //both initiated in SToAConfig
        public static String configDir;
        public static String logDir ;

	private static JournalServiceData activeJournal;
	private static BookyearServiceData activeBookYear;
        public static boolean BTWFormatNotSupportedMessage=false;
	public static void setActiveBookYearAndJournal(
			BookyearServiceData activeBookYear, JournalServiceData journal) {
		AppConstants.activeJournal = journal;
		AppConstants.activeBookYear = activeBookYear;
	}

	public static JournalServiceData getActiveJournal() {
		return activeJournal;
	}

	public static BookyearServiceData getActiveBookYear() {
		return activeBookYear;
	}

	public static int getStartBookingNr() {
		return activeJournal.getLastBookedDocumentNr() + 1;
	}

	public static String getUserName() {
		return userName;
	}

	public static void setUserName(String userName) {
		AppConstants.userName = userName;
	}

	public static String getPassWord() {
		return passWord;
	}

	public static void setPassWord(String passWord) {
		AppConstants.passWord = passWord;
	}

	// Specifieer het verval dag type : 1 - Einde maand , 2 - na factuur
	public static final int experitiationType = 2;

}
