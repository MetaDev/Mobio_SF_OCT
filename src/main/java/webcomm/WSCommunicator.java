package webcomm;

import gui.component.custom.OKNotificationWindow;
import gui.component.custom.PleaseWaitBackgroundProcess;
import gui.component.custom.WaitProcess;
import io.swagger.client.ApiException;
import io.swagger.client.api.AuthenticationApi;
import io.swagger.client.api.DossiersApi;
import io.swagger.client.model.AuthenticationToken;
import io.swagger.client.model.Credentials;
import io.swagger.client.model.DossierServiceData;
import io.swagger.client.model.DossierTokenResult;
import java.util.List;

import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JFrame;
import model.AppConstants;


public class WSCommunicator {
    

    /*
	 * communication is in 2 steps login and execution of WSAcces should be done
	 * in different thread and show please wait window
     */
    public static String getDossierToken( ) {
        String SoftwareHouseUuid = AppConstants.SoftwareHouseUuid;
        String UN = AppConstants.getUserName();
        String PW = AppConstants.getPassWord();

        Credentials credentials = new Credentials();
        credentials.setUser(UN);
        credentials.setPassword(PW);
        AuthenticationApi authentication = new AuthenticationApi();

        String dossierToken = null;
        try {
            AuthenticationToken authToken = authentication.authenticateUser(SoftwareHouseUuid, credentials);
            String token = authToken.getToken();
            DossiersApi dossiersApi = new DossiersApi();
            List<DossierServiceData> dossierServiceDataArray = dossiersApi.getDossiers(token);
            //TODO create dropdown to select dossier at login!!!            
             int dossierId = (int) dossierServiceDataArray.get(0).getDossierKey().getId();
             AppConstants.dossierID=dossierId;
            //set dossier default to 0, set locale to 0
             DossierTokenResult result = dossiersApi.connectDossier(dossierId, token,0);
             dossierToken = result.getDossiertoken();
        } catch (ApiException ex) {
            Logger.getLogger(WSCommunicator.class.getName()).log(Level.SEVERE, null, ex);
            OKNotificationWindow.openError("An error occured when login in: " + ex.getMessage(), false);
        }
        return dossierToken;
    }

    public static String loginWithAlert(JFrame parent) {

        WaitProcess process = new WaitProcess() {
            @Override
            public Object execute() {
                return WSCommunicator.getDossierToken();
            }
        };
        // open dialog and execute process
        return (String) new PleaseWaitBackgroundProcess().start(parent,
                "Please wait while the application tries to log in.", process);
    }

    public static void executeWithAlert(JFrame parent, String token,
            WSAcces acces) {

        WaitProcess process = new WaitProcess(token, acces) {
            @Override
            public Object execute() {
                String token = (String) super.arg0;
                WSAcces acces = (WSAcces) super.arg1;
                WSCommunicator.execute(token, acces);
                return null;
            }
        };
        // open dialog and execute process
        new PleaseWaitBackgroundProcess().start(parent, acces.getMessage(),
                process);
    }

    public static void execute(String dossierToken, WSAcces acces) {
        
        // voer acces uit
        acces.execute(dossierToken);
    }

    public static void loginAndExecuteWithAlert(JFrame parent, WSAcces acces) {

        WaitProcess process = new WaitProcess(acces) {
            @Override
            public Object execute() {
                WSAcces acces = (WSAcces) super.arg0;
                WSCommunicator.execute(WSCommunicator.getDossierToken(), acces);
                return null;
            }
        };
        // open dialog and execute process
        new PleaseWaitBackgroundProcess().start(parent, acces.getMessage(),
                process);
    }

    public static void loginAndExecute(WSAcces acces) {
        execute(getDossierToken(), acces);
    }

}
