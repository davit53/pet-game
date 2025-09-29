
/**
 * @author Davit Najaryan
 * @date March 30, 2025
 * @description This class will implment the screen and functionality for when the user slects revive pet form the parental controls menu
 *  
 */

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.io.*;
import java.util.List;
import java.util.ArrayList;

public class RevivePet extends JFrame {

    // Instance Variables
    private ImageIcon rectangleIcon;
    private ImageIcon backIcon;
    private ImageIcon selectSaveText;
    private ImageIcon save1Image;
    private ImageIcon save2Image;
    private ImageIcon save3Image;

    private JLabel rectangleLabel;
    private JLabel selectSaveLabel;

    private JButton backButton;
    private JButton save1;
    private JButton save2;
    private JButton save3;

    /**
     * Constructor that will build and display the gui for when the pet revive
     * button is pressed
     */
    public RevivePet() {

        // default setup for the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);
        this.setLocationRelativeTo(null);

        /// --- Load Images ---

        this.rectangleIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/defaultRectangle.png"));
        this.backIcon = new ImageIcon(
                getClass().getResource("/images/balsamiqAssets/parentalControlAssets/backButton.png"));
        this.selectSaveText = new ImageIcon(
                getClass().getResource("/images/balsamiqAssets/parentalControlAssets/selectSaveText.png"));
        this.save1Image = new ImageIcon(
                getClass().getResource("/images/balsamiqAssets/parentalControlAssets/save1.png"));
        this.save2Image = new ImageIcon(
                getClass().getResource("/images/balsamiqAssets/parentalControlAssets/save2.png"));
        this.save3Image = new ImageIcon(
                getClass().getResource("/images/balsamiqAssets/parentalControlAssets/save3.png"));

        this.selectSaveLabel = new JLabel(this.selectSaveText);
        this.rectangleLabel = new JLabel(this.rectangleIcon);

        this.backButton = new JButton(this.backIcon);
        this.save1 = new JButton(save1Image);
        this.save2 = new JButton(save2Image);
        this.save3 = new JButton(save3Image);

        /// --- MAIN PANEL ---

        // make a new panel
        JPanel parentalControlsPanel = new JPanel();
        BorderLayout myLayout = new BorderLayout();
        // set the layout
        parentalControlsPanel.setLayout(myLayout);

        /// --- RECTANGLE LABEL ---

        // set the rectangle to be centred
        this.rectangleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // make a new layout (we well add components to the rectangle label)
        this.rectangleLabel.setLayout(new BorderLayout());

        this.selectSaveLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // add a border to the label so it fits inside the rectangle
        this.selectSaveLabel.setBorder(new EmptyBorder(60, 0, 0, 0));

        /// --- TOP PANEL ---

        // make a seperate top panel for the parental controls text
        JPanel panelForTop = new JPanel();
        panelForTop.setOpaque(false);

        // set the layout
        FlowLayout topLayout = new FlowLayout(FlowLayout.CENTER, 20, 0);
        panelForTop.setLayout(topLayout);

        panelForTop.add(this.selectSaveLabel);

        // add it to the rectangle label
        this.rectangleLabel.add(panelForTop, BorderLayout.NORTH);

        /// --- BUTTONS PANEL ---

        JPanel panelForButtons = new JPanel();
        panelForButtons.setOpaque(false);
        // make a new box layout for the buttons
        BoxLayout centeredButtonLayout = new BoxLayout(panelForButtons, BoxLayout.Y_AXIS);
        panelForButtons.setLayout(centeredButtonLayout);

        this.backButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        // move the panel so it fits within the rectangle
        panelForButtons.setBorder(BorderFactory.createEmptyBorder(50, 100, 0, 0));

        panelForButtons.add(this.save1);
        panelForButtons.add(spacingForButtons());
        panelForButtons.add(this.save2);
        panelForButtons.add(spacingForButtons());
        panelForButtons.add(this.save3);
        panelForButtons.add(spacingForButtons());
        panelForButtons.add(this.backButton);

        // add button panel to rectangle label
        this.rectangleLabel.add(panelForButtons, BorderLayout.CENTER);

        /// --- BUTTON ACTIONS ---

        // save1 button
        save1.addActionListener(e -> {

            // call the csv file checker function to see the pet health
            if (checkCSVFile("src/csvFiles/stats1.csv") == 0) {
                System.out.println("PET IS DEAD");

                // call update csv function to update health
                updateCSV("src/csvFiles/stats1.csv");

                // make a new instance of pet revived screen class
                new petRevivedScreen();

                dispose();
                System.out.println("switching to pet revived screen");
            }
            // if -1 is returned, csv file is empty
            else if (checkCSVFile("src/csvFiles/stats1.csv") == -1) {
                System.out.println("EPMTY FILE");

                // show user that file is empty
                new DisplayEmptyFile();

                dispose();
                System.out.println("switching to display empty file");
            } else {
                System.out.println("PET IS ALIVE");

                // show the user that the pet is alive and unable to be revived
                new DisplayAlivePet();

                dispose();
                System.out.println("switching to display alive pet");
            }

        });

        // save2 button
        save2.addActionListener(e -> {

            // call the csv file checker function to see the pet health
            if (checkCSVFile("src/csvFiles/stats2.csv") == 0) {
                System.out.println("PET IS DEAD");

                // call update csv function to update health
                updateCSV("src/csvFiles/stats2.csv");

                // make a new instance of pet revived screen class
                new petRevivedScreen();

                dispose();
                System.out.println("switching to pet revived screen");
            }
            // if -1 is returned, csv file is empty
            else if (checkCSVFile("src/csvFiles/stats2.csv") == -1) {
                System.out.println("EPMTY FILE");

                // show user that file is empty
                new DisplayEmptyFile();

                dispose();
                System.out.println("switching to display empty file");
            } else {
                System.out.println("PET IS ALIVE");

                // show the user that the pet is alive and unable to be revived
                new DisplayAlivePet();

                dispose();
                System.out.println("switching to display alive pet");
            }

        });

        // save3 button
        save3.addActionListener(e -> {

            // call the csv file checker function to see the pet health
            if (checkCSVFile("src/csvFiles/stats3.csv") == 0) {
                System.out.println("PET IS DEAD");

                // call update csv function to update health
                updateCSV("src/csvFiles/stats3.csv");

                // make a new instance of pet revived screen class
                new petRevivedScreen();

                dispose();
                System.out.println("switching to pet revived screen");
            }
            // if -1 is returned, csv file is empty
            else if (checkCSVFile("src/csvFiles/stats3.csv") == -1) {
                System.out.println("EPMTY FILE");

                // show user that file is empty
                new DisplayEmptyFile();

                dispose();
                System.out.println("switching to display empty file");
            } else {
                System.out.println("PET IS ALIVE");

                // show the user that the pet is alive and unable to be revived
                new DisplayAlivePet();

                dispose();
                System.out.println("switching to display alive pet");
            }

        });

        // back button logic
        backButton.addActionListener(e -> {

            // make a new instance of the parental controls
            new parentalControls();

            // close the parental controls
            dispose();
            System.out.println("switching to parental controls");

        });

        // add all attributes to the main panel
        parentalControlsPanel.add(this.rectangleLabel, BorderLayout.CENTER);

        // add panel to frame
        this.add(parentalControlsPanel);
        this.setVisible(true);

    }

    /**
     * 
     * @return the health of the pet from the corrspoding csv file
     * @return -1 if the csv file is empty
     * @return 0 if pet health is 0
     * @return 2 if pet health is not 0
     * 
     * @param file the csv file name in type string
     * 
     */
    private int checkCSVFile(String file) {

        String currentLine;
        String seperator = ",";
        String skipHeader;
        int petHealth;

        // open up the csv file using buffered reader
        BufferedReader br = null;

        try {

            br = new BufferedReader(new FileReader(file));

            // skip first line
            skipHeader = br.readLine();

            // return -1 if the file is empty
            if (skipHeader == null) {
                return -1;
            }

            // get the current line
            currentLine = br.readLine();

            // parse csv line
            String[] arr = currentLine.split(seperator);

            // get the 5th column since thats where the pet health is
            petHealth = Integer.parseInt(arr[5]);

            // if the pet health is not 0, return 2
            if (petHealth <= 0) {
                return 0;
            } else {
                return 2;
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {

            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

        }

        return 0;
    }

    /**
     * this method will update the health value in the csv save file to revive the
     * pet
     * 
     * @param file the path to the csv file as a string
     */
    private void updateCSV(String file) {

        String currentLine;
        String seperator = ",";
        String skipHeader;
        String newStatsLine;

        // open up the csv file using buffered reader
        BufferedReader br = null;
        BufferedWriter bw = null;

        // Read the CSV file
        try {

            br = new BufferedReader(new FileReader(file));

            // skip first line
            skipHeader = br.readLine();

            // get the current line
            currentLine = br.readLine();

            // Split the line into fields using the delimiter
            String[] arr = currentLine.split(seperator);

            // get the 5th column since thats where the pet health is
            int petHealth = Integer.parseInt(arr[5]);

            // If petHealth is 0, update it to 100
            if (petHealth <= 0) {
                arr[5] = "100";
            }

            // make a new line with the updated health
            newStatsLine = String.join(seperator, arr);

            // updat the csv file by writing back
            try {
                bw = new BufferedWriter(new FileWriter(file));

                bw.write(skipHeader);
                bw.newLine();
                bw.write(newStatsLine);

                bw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {

            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

        }

    }

    /**
     * this function returns a value for the button spacing
     * 
     * @return spacing value
     */
    private Component spacingForButtons() {

        Component verticalSpacing = Box.createVerticalStrut(20);

        return verticalSpacing;
    }

}
