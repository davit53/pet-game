import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalTime;

/**
 * This class creates a parental settings screen for managing time restrictions.
 * It allows the user to set a start time, end time, and enable or disable
 * restrictions.
 * When the user clicks the save button, the selected restrictions are applied.
 *
 * @author Elvis Thai
 */
public class parentalRestrictScreen extends JFrame {
    private JSpinner startTimeSpinner;
    private JSpinner endTimeSpinner;
    private JCheckBox enableRestrictionsCheckBox;
    private parentalRestrictions restrictions;

    /**
     * Constructs a parental settings screen with a start time, end time, and a
     * checkbox for enabling restrictions.
     * The default times are set to 15:00:00 and 18:00:00.
     */
    public parentalRestrictScreen() {
        // creating parentalRestrictions object to save restrictions and load them and
        // set layout for UI
        restrictions = new parentalRestrictions();
        restrictions.loadSettings();
        setTitle("Parental Controls");
        setSize(400, 250);
        setLayout(new GridLayout(4, 2));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // creating UI elements
        JLabel startTimeLabel = new JLabel("Start Time:");
        JLabel endTimeLabel = new JLabel("End Time:");
        startTimeSpinner = new JSpinner(new SpinnerDateModel());
        endTimeSpinner = new JSpinner(new SpinnerDateModel());
        enableRestrictionsCheckBox = new JCheckBox("Enable Restrictions");
        JButton saveButton = new JButton("Save");

        // create the editor for the spinners and set it so it only shows hours and
        // minutes
        JSpinner.DateEditor startEditor = new JSpinner.DateEditor(startTimeSpinner, "HH:mm");
        startTimeSpinner.setEditor(startEditor);
        JSpinner.DateEditor endEditor = new JSpinner.DateEditor(endTimeSpinner, "HH:mm");
        endTimeSpinner.setEditor(endEditor);

        // load previous restrictions from file, if none then set default time of 3-6pm
        LocalTime loadedStartTime = restrictions.getStartTime();
        LocalTime loadedEndTime = restrictions.getEndTime();
        boolean loadedEnabled = restrictions.isEnabled();
        if (loadedStartTime == null) {
            loadedStartTime = LocalTime.of(15, 0);
        }
        if (loadedEndTime == null) {
            loadedEndTime = LocalTime.of(18, 0);
        }
        // set loaded values
        startTimeSpinner.setValue(java.sql.Time.valueOf(loadedStartTime));
        endTimeSpinner.setValue(java.sql.Time.valueOf(loadedEndTime));
        enableRestrictionsCheckBox.setSelected(loadedEnabled);

        // save button action
        saveButton.addActionListener(new ActionListener() {
            /**
             * This method is called when the user clicks the save button. It retrieves the
             * selected start time,
             * end time, and the status of the restrictions checkbox, then displays a
             * message dialog.
             *
             * @param e The ActionEvent that triggered this method.
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                LocalTime startTime = LocalTime.parse(startEditor.getFormat().format(startTimeSpinner.getValue()));
                LocalTime endTime = LocalTime.parse(endEditor.getFormat().format(endTimeSpinner.getValue()));
                boolean isEnabled = enableRestrictionsCheckBox.isSelected();

                // update the instance variables using setRestrictions then use saveSettings to
                // write to file and close this window
                restrictions.setRestrictions(startTime, endTime, isEnabled);
                restrictions.saveSettings();
                JOptionPane.showMessageDialog(null, "Parental restrictions updated."); // message to show it worked
                SwingUtilities.getWindowAncestor((Component) e.getSource()).dispose();
            }
        });

        // add components
        add(startTimeLabel);
        add(startTimeSpinner);
        add(endTimeLabel);
        add(endTimeSpinner);
        add(enableRestrictionsCheckBox);
        add(saveButton);

        setVisible(true);
    }
}
