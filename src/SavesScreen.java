import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * @author Gabriel Rovis-Palmer
 * @date March 27, 2025
 * @description This class will implement the saving function
 */

public class SavesScreen extends JFrame {
    // Instance variables
    private ImageIcon bluePet;
    private ImageIcon redPet;
    private ImageIcon pinkPet;
    private ImageIcon selectSaves;
    private ImageIcon background;

    private JLabel selectSavesLabel;
    private JLabel bluePetLabel;
    private JLabel redPetLabel;
    private JLabel pinkPetLabel;

    private Pet pet;

    /**
     * Constructor
     */
    public SavesScreen(Pet pet) {
        // Create the screen size
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        // pet variable to save
        this.pet = pet;

        // create the frame
        JFrame frame = new JFrame("PixelPals");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 900);
        frame.setLayout(new BorderLayout());

        // Initialize images
        this.bluePet = new ImageIcon(getClass().getResource("/images/petIcons/loadSaveIcons/bluePet.png"));
        this.redPet = new ImageIcon(getClass().getResource("/images/petIcons/loadSaveIcons/redPet.png"));
        this.pinkPet = new ImageIcon(getClass().getResource("/images/petIcons/loadSaveIcons/pinkPet.png"));
        this.selectSaves = new ImageIcon(getClass().getResource("/images/petIcons/loadSaveIcons/selectSaves.png"));
        this.background = new ImageIcon(getClass().getResource("/images/bkg.png"));

        // initialize labels
        this.selectSavesLabel = new JLabel(selectSaves);
        this.bluePetLabel = new JLabel(bluePet);
        this.redPetLabel = new JLabel(redPet);
        this.pinkPetLabel = new JLabel(pinkPet);

        // background
        JPanel mainPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        mainPanel.setLayout(null);

        // Add all the icons to the screen
        redPetLabel.setBounds(20, 200, 200, 200);
        mainPanel.add(redPetLabel);
        bluePetLabel.setBounds(20, 600, 200, 200);
        mainPanel.add(bluePetLabel);
        pinkPetLabel.setBounds(900, 600, 200, 200);
        mainPanel.add(pinkPetLabel);
        selectSavesLabel.setBounds(100, 50, 1000, 100);
        mainPanel.add(selectSavesLabel);

        mainPanel.setLayout(null);
        mainPanel.setOpaque(false);

        // Create the save file 1 button, empty by default
        JButton save1 = new JButton("Save 1 - Empty");

        // IF the save isn't empty, add the pet's name
        if (!isCSVEmpty("src/csvFiles/stats1.csv")) {
            save1 = new JButton("Save 1 - " + findPetName("src/csvFiles/stats1.csv"));
        }
        // add the save button
        save1.setBounds(450, 250, 300, 60);
        save1.setBackground(Color.GREEN);
        save1.setForeground(Color.BLACK);
        save1.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(save1);

        // Create the save file 2 button, empty by default
        JButton save2 = new JButton("Save 2 - Empty");

        // IF the save isn't empty, add the pet's name
        if (!isCSVEmpty("src/csvFiles/stats2.csv")) {
            save2 = new JButton("Save 2 - " + findPetName("src/csvFiles/stats2.csv"));
        }

        // add the save button
        save2.setBounds(450, 350, 300, 60);
        save2.setBackground(Color.GREEN);
        save2.setForeground(Color.BLACK);
        save2.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(save2);

        // Create the save file 3 button, empty by default
        JButton save3 = new JButton("Save 3 - Empty");

        // IF the save isn't empty, add the pet's name
        if (!isCSVEmpty("src/csvFiles/stats3.csv")) {
            save3 = new JButton("Save 3 - " + findPetName("src/csvFiles/stats3.csv"));
        }

        // add the save button
        save3.setBounds(450, 450, 300, 60);
        save3.setBackground(Color.GREEN);
        save3.setForeground(Color.BLACK);
        save3.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(save3);

        // If save slot 1 is chose
        save1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // load the current pet into save file 1
                loadSave.saveGame(pet, "src/csvFiles/stats1.csv");
                JOptionPane.showMessageDialog(frame, "Progress Saved to Save 1");
                dispose();
                new gameScreen("src/csvFiles/stats1.csv");
            }
        });

        // If save slot 2 is chosen
        save2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // load the current pet into save file 2
                loadSave.saveGame(pet, "src/csvFiles/stats2.csv");
                JOptionPane.showMessageDialog(frame, "Progress Saved to Save 2");
                dispose();
                new gameScreen("src/csvFiles/stats2.csv");
            }
        });

        // If save 3 is chosen
        save3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // load the curret pet into save file 3
                loadSave.saveGame(pet, "src/csvFiles/stats3.csv");
                JOptionPane.showMessageDialog(frame, "Progress Saved to Save 3");
                dispose();
                new gameScreen("src/csvFiles/stats3.csv");

            }
        });

        this.add(mainPanel);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    // method to determine if a csv is empty
    // @return Boolean to determine id the CSV file is empty or not
    public static boolean isCSVEmpty(String fileName) {
        // create new buffered reader
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            // if line is null, csv is empty
            return br.readLine() == null;
        } catch (IOException exception) {
            return true;
        }
    }

    /*
     * method that looks through the csv file for the pet's name
     * 
     * @return The name of the pet saved in the save screen
     */
    public static String findPetName(String fileName) {
        BufferedReader br = null;
        String petStats = null;
        try {
            // create new buffered reader
            br = new BufferedReader(new FileReader(fileName));
            br.readLine();

            // read the 2nd line
            petStats = br.readLine();
            if (petStats != null) {
                String[] items = petStats.split(",");

                // return the pet's name
                return items[0];
            }
        } catch (IOException e) {
        } finally {
            try {
                // close the file
                if (br != null) {
                    br.close();
                }
            } catch (IOException e) {
            }
        }
        return null;
    }
}
