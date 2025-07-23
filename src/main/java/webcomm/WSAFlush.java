package webcomm;

import gui.component.custom.OKNotificationWindow;
import gui.window.main.MainWindow;
import io.swagger.client.ApiException;
import io.swagger.client.api.BookingsApi;
import io.swagger.client.api.BuySellBookingsApi;
import io.swagger.client.api.RelationsApi;
import io.swagger.client.model.BuySellBookingAndAttachmentRequest;
import java.util.ArrayList;
import java.util.List;
import model.FlushModel;
import salestoaccountinglogic.SToAClient;
import util.AppUtil;

import io.swagger.client.model.BuySellBookingServiceData;
import io.swagger.client.model.RelationServiceData;
import java.util.logging.Level;
import java.util.logging.Logger;
import static model.AppConstants.dossierID;

/*
 * This class contains all methods used to communicate with the Octopus WS
 * These methods will be executed after use of the program, flushing
 */
public class WSAFlush extends WSAcces {

    private static WSAcces instance;

    public WSAFlush() {
        super("Please wait while the application uploads new data");
    }

    public static WSAcces getInstance() {
        if (instance == null) {
            instance = new WSAFlush();
        }
        return instance;
    }

    // flush
    @Override
    public void execute(String dossierToken) {
        String logText = "";
        List<String> failedUploadClients = new ArrayList<>();
        boolean error = false;

        RelationsApi relationsApi = new RelationsApi();

        // send all correct, processed data to Octopus
        // first linked and modified relations
        for (RelationServiceData relation : SToAClient
                .getToUploadValidRelations()) {

            if (!error) {
                try {
                    relationsApi.insertUpdateRelation(dossierID, dossierToken, relation);
                } catch (ApiException ex) {
                    Logger.getLogger(WSAFlush.class.getName()).log(Level.SEVERE, null, ex);
                    OKNotificationWindow
                            .openError("Something went wrong when adding client: "
                                    + ex.getResponseBody()
                                    + "Please search upload list of new clients and look for clients with null in the adress or other fields,\n"
                                    + " edit those clients through the recently edited clients window.\n"
                                    + "client: \n"
                                    + AppUtil.printRelation(relation)
                                    + "\nA new log file has been created with all data concerning the upload error.\n"
                                    + "Your Octopus account will not suffer from inconsistent data.\n"
                                    + "Please contact developper for further help.", false);
                    // save all upload data and the client or booking that
                    // caused the error in a log file
                    logText += "------------------------------------------------------\n";
                    logText += ex.getResponseBody()
                            + "\n";
                    logText += "Error log, created upon failing of uploading this relation:\n";
                    error = true;
                    failedUploadClients.add(relation.getRelationIdentificationServiceData().getExternalRelationId() + "");
                }

            } else {
                failedUploadClients.add(relation.getRelationIdentificationServiceData().getExternalRelationId() + "");

            }
            logText += AppUtil.printRelation(relation) + "\n";

        }
        SToAClient.removeClientLinksFromFailedUploadClients(failedUploadClients);
        SToAClient.saveClientMapping();
        // then the new bookings
        BuySellBookingsApi buySellBookingsApi = new BuySellBookingsApi();

        for (BuySellBookingServiceData booking : FlushModel
                .getToUploadBookings()) {
            if (!error) {
                BuySellBookingAndAttachmentRequest buySellBookingandAttachments = 
                      new BuySellBookingAndAttachmentRequest().buySellBookingServiceData(booking);
                
                try {
                    buySellBookingsApi.insertBuySellBooking(dossierID, dossierToken, buySellBookingandAttachments);
                } catch (ApiException ex) {
                    Logger.getLogger(WSAFlush.class.getName()).log(Level.SEVERE, null, ex);
                    OKNotificationWindow
                            .openError("Something went wrong when adding booking: "
                                    + ex.getResponseBody()
                                    + "\n"
                                    + "\n booking: "
                                    + AppUtil.printBooking(booking)
                                    + "\nA new log file can be created with all data concerning the upload error.\n"
                                    + "Your Octopus account will not suffer from inconsistent data.\n"
                                    + "Please contact developper for further help, enclose saved log file in attachments.", false);
                    // save all upload data and the client or booking that
                    // caused
                    // the error in a log file
                    logText += "------------------------------------------------------\n";
                    logText += ex.getResponseBody();
                    logText += "Error log, created upon failing of uploading this booking:\n";
                    error = true;
                }
                
            }
            logText += AppUtil.printBooking(booking) + "\n";
        }
        // save logtext to log file
        if (error) {
            AppUtil.saveToLog(logText);
            OKNotificationWindow
                    .openWarning("The upload was (partly) unsuccesful.\nThe application will close.", false);
        } else {
            // show window, upload complete, please close application
            OKNotificationWindow
                    .openWarning("The upload was successful.\nThe application will close.", false);

        }
        MainWindow.close();

    }
}
