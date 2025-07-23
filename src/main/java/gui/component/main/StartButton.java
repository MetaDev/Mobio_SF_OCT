package gui.component.main;

import gui.component.custom.OKNotificationWindow;
import gui.component.custom.OKCancelNotificationWindow;
import file.FileHandler;
import gui.component.custom.PleaseWaitBackgroundProcess;
import gui.component.custom.WaitProcess;
import io.swagger.client.model.BuySellBookingServiceData;
import io.swagger.client.model.RelationServiceData;

import java.awt.Dimension;
import java.awt.FileDialog;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collection;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import model.CacheModel;

import model.ConflictTabelModel;
import model.ConflictTabelRow;
import model.FlushModel;
import salestoaccountinglogic.SToABooking;
import salestoaccountinglogic.SToAClient;
import util.AppUtil;
import webcomm.WSAFlush;
import webcomm.WSCommunicator;

/*
 * This button starts the process of reading the csv containing all new bookings
 * It will show a scroll list containing any and all conflicts
 */
public class StartButton extends JButton implements ActionListener {

    private ConflictTabelModel tableModel;
    private JFrame parent;

    public StartButton(ConflictTabelModel model) {
        super("Open");
        this.tableModel = model;
        this.parent=parent;
        addActionListener(this);
        setPreferredSize(new Dimension(50, 20));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (tableModel.getRows() != null && !tableModel.getRows().isEmpty()) {
            if (!OKCancelNotificationWindow
                    .open("Another sales file has already been imported.\n"
                            + "Edited values in cells will be lost.\n"
                            + "Client mapping is saved.\n"
                            + "Press Cancel if you want avoid losing your work.")) {
                return;
            }
        }
        FileDialog fc = new FileDialog(new Frame(), "Save", FileDialog.LOAD);
        fc.setFile("*.csv");
        fc.setVisible(true);
        fc.setTitle("Open SalesForce .csv file");
        final String fn = fc.getFile();
        final String path = fc.getDirectory();
        if (fn != null && fn != "") {
            new Thread(new Runnable() {
                @Override
                public void run() {
                    WaitProcess process = new WaitProcess(path + "/" + fn) {
                        @Override
                        public Object execute() {
                            tableModel.setAllRows(FileHandler.parseCSV((String) super.arg0));

                            return null;
                        }
                    };
                    // open dialog and execute process
                    new PleaseWaitBackgroundProcess()
                            .start(parent,
                                    "Checking input data, this can moment if the VAT checking server is slow",
                                    process);

                }
            }).start();

        }

    }

}
