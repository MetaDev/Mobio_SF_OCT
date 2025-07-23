import io.swagger.client.*;
import io.swagger.client.auth.*;
import io.swagger.client.model.*;
import io.swagger.client.api.AccountsApi;

import java.io.File;
import java.util.*;

public class AccountsApiExample {

    public static void main(String[] args) {

        AccountsApi apiInstance = new AccountsApi();
        Integer dossierId = 56; // Integer | Dossier ID
        Integer bookyearId = 56; // Integer | Bookyear ID
        String dossierToken = "dossierToken_example"; // String | Dossier Token
        try {
            List<AccountServiceData> result = apiInstance.getAccounts(dossierId, bookyearId, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountsApi#getAccounts");
            e.printStackTrace();
        }
    }
}
//public class AccountsApiExample {
//
//    public static void main(String[] args) {
//
//        AccountsApi apiInstance = new AccountsApi();
//        Integer dossierId = 56; // Integer | Dossier ID
//        String dossierToken = "dossierToken_example"; // String | Dossier Token
//        String modifiedTimeStamp = "modifiedTimeStamp_example"; // String | Modified Timestamp
//        try {
//            SyncAccountAmounts result = apiInstance.getModifiedAccountAmounts(dossierId, dossierToken, modifiedTimeStamp);
//            System.out.println(result);
//        } catch (ApiException e) {
//            System.err.println("Exception when calling AccountsApi#getModifiedAccountAmounts");
//            e.printStackTrace();
//        }
//    }
//}
//import io.swagger.client.*;
//        import io.swagger.client.auth.*;
//        import io.swagger.client.model.*;
//        import io.swagger.client.api.AccountsApi;
//
//import java.io.File;
//import java.util.*;
//
//public class AccountsApiExample {
//
//    public static void main(String[] args) {
//
//        AccountsApi apiInstance = new AccountsApi();
//        Integer dossierId = 56; // Integer | Dossier ID
//        String modifiedTimeStamp = "modifiedTimeStamp_example"; // String | Modified Timestamp
//        String dossierToken = "dossierToken_example"; // String | Dossier Token
//        try {
//            SyncAccounts result = apiInstance.getModifiedAccounts(dossierId, modifiedTimeStamp, dossierToken);
//            System.out.println(result);
//        } catch (ApiException e) {
//            System.err.println("Exception when calling AccountsApi#getModifiedAccounts");
//            e.printStackTrace();
//        }
//    }
//}
//import io.swagger.client.*;
//        import io.swagger.client.auth.*;
//        import io.swagger.client.model.*;
//        import io.swagger.client.api.AccountsApi;
//
//import java.io.File;
//import java.util.*;
//
//public class AccountsApiExample {
//
//    public static void main(String[] args) {
//
//        AccountsApi apiInstance = new AccountsApi();
//        AccountServiceData body = new AccountServiceData(); // AccountServiceData | Account
//        Integer dossierId = 56; // Integer | Dossier ID
//        String dossierToken = "dossierToken_example"; // String | Dossier Token
//        try {
//            apiInstance.insertUpdateAccount(body, dossierId, dossierToken);
//        } catch (ApiException e) {
//            System.err.println("Exception when calling AccountsApi#insertUpdateAccount");
//            e.printStackTrace();
//        }
//    }
//}