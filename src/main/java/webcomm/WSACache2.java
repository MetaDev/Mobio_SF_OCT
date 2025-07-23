package webcomm;

import io.swagger.client.ApiException;
import io.swagger.client.api.AccountsApi;
import io.swagger.client.api.JournalsApi;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

import model.AppConstants;
import model.CacheModel;

import io.swagger.client.model.AccountServiceData;
import io.swagger.client.model.BookyearServiceData;
import io.swagger.client.model.JournalServiceData;
import java.util.logging.Level;
import java.util.logging.Logger;
import util.AppUtil;

public class WSACache2 extends WSAcces {

    private static WSAcces instance;

    public WSACache2() {
        super("Caching booking accounts from chosen book year.");
    }

    @Override
    public void execute(String dossierToken) {

        BookyearServiceData bookYear = AppConstants.getActiveBookYear();

        // cache the accounts that start with a 7, sales accounts
        AccountsApi accountsApi = new AccountsApi();

        List<AccountServiceData> accountServiceDataList;
        try {
            accountServiceDataList = accountsApi.getAccounts(
                    AppConstants.dossierID, bookYear.getBookyearKey().getId(), dossierToken);
            SortedMap<String, AccountServiceData> bookingAcounts = new TreeMap<>();

            for (int i = 0; i < accountServiceDataList.size(); i++) {

                // add all account numbers starting with a 7
                if (String.valueOf(accountServiceDataList.get(i).getAccountKey().getId())
                        .startsWith("7")) {
                    bookingAcounts.put(
                            accountServiceDataList.get(i).getAccountKey().getId() + "",
                            accountServiceDataList.get(i));
                }
            }
            CacheModel.setSalesBookingAccounts(bookingAcounts);
        } catch (ApiException ex) {
            Logger.getLogger(WSACache2.class.getName()).log(Level.SEVERE, null, ex);
            AppUtil.saveToLog(ex.getResponseBody());
        }

    }

    public static WSAcces getInstance() {
        if (instance == null) {
            instance = new WSACache2();
        }
        return instance;
    }

}
