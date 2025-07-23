package salestoaccountinglogic;

import file.FileHandler;
import gui.component.custom.OKNotificationWindow;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.AppConstants;

public class SToAConfig {
public static void init(){
        AppConstants.configDir = findExecPath() +"/config";
        AppConstants.logDir = findExecPath() +"/log";
	SToAField.init();
	SToAClient.init();
}
 public static String findExecPath(){
        String path = "";
        try {
            path = FileHandler.class
                    .getProtectionDomain()
                    .getCodeSource()
                    .getLocation()
                    .toURI()
                    .getPath();
            String[] filePath = Arrays.copyOfRange(path.split("/"), 0, path.split("/").length - 1);
            while (filePath.length > 1 && !filePath[filePath.length - 1].contains("CSVtoOct")) {
                filePath = Arrays.copyOfRange(filePath, 0, filePath.length - 1);
            }
            path=String.join("/", filePath);
        } catch (URISyntaxException ex) {
            Logger.getLogger(FileHandler.class.getName()).log(Level.SEVERE, null, ex);
            OKNotificationWindow
                            .openError("There was a problem opening the config folder, maybe you changed the name of a folder?", false);
        }
        return path;
    }
}
