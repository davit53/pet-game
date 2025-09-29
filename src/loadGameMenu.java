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
 * @description This class will implement the option to load a game
 */

public class loadGameMenu extends JFrame {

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

    /**
     * Constructor
     */
    public loadGameMenu() {
        // Create the screen size
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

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
        pinkPetLabel.setBounds(900, 400, 200, 200);
        mainPanel.add(pinkPetLabel);
        selectSavesLabel.setBounds(100, 50, 1000, 100);
        mainPanel.add(selectSavesLabel);

        // Create the save file 1 button, empty by default
        JButton save1 = new JButton("Load Game 1 - Empty");

        // IF the save isn't empty, add the pet's name
        if (!SavesScreen.isCSVEmpty("src/csvFiles/stats1.csv")) {
            save1 = new JButton("Load Game 1 - " + SavesScreen.findPetName("src/csvFiles/stats1.csv"));
        }
        // add the save button
        save1.setBounds(450, 250, 300, 60);
        save1.setBackground(Color.GREEN);
        save1.setForeground(Color.BLACK);
        save1.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(save1);

        // Create the save file 2 button, empty by default
        JButton save2 = new JButton("Load Game 2 - Empty");

        // IF the save isn't empty, add the pet's name
        if (!SavesScreen.isCSVEmpty("src/csvFiles/stats2.csv")) {
            save2 = new JButton("Load Game 2 - " + SavesScreen.findPetName("src/csvFiles/stats2.csv"));
        }

        // add the save button
        save2.setBounds(450, 350, 300, 60);
        save2.setBackground(Color.GREEN);
        save2.setForeground(Color.BLACK);
        save2.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(save2);

        // Create the save file 3 button, empty by default
        JButton save3 = new JButton("Load Game 3 - Empty");

        // IF the save isn't empty, add the pet's name
        if (!SavesScreen.isCSVEmpty("src/csvFiles/stats3.csv")) {
            save3 = new JButton("Load Game 3 - " + SavesScreen.findPetName("src/csvFiles/stats3.csv"));
        }

        // add the save button
        save3.setBounds(450, 450, 300, 60);
        save3.setBackground(Color.GREEN);
        save3.setForeground(Color.BLACK);
        save3.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(save3);

        // If the user selects to load game 1
        save1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // If there is no game data
                if (SavesScreen.isCSVEmpty("src/csvFiles/stats1.csv")) {
                    JOptionPane.showMessageDialog(frame, "Save file does not exist, chose another, or start new game.");
                } else {
                    // Load the game and start a new gamescreen
                    loadSave.loadGame("src/csvFiles/stats1.csv");
                    dispose();
                    new gameScreen("src/csvFiles/stats1.csv");
                }
            }
        });

        // if the user selects load game 2
        save2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // If save does not exist
                if (SavesScreen.isCSVEmpty("src/csvFiles/stats2.csv")) {
                    JOptionPane.showMessageDialog(frame, "Save file does not exist, chose another, or start new game.");
                } else {
                    // load the save file
                    loadSave.loadGame("src/csvFiles/stats2.csv");
                    dispose();
                    new gameScreen("src/csvFiles/stats2.csv");
                }
            }
        });

        // If the user wants to load save file 3
        save3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // if the save file is empty
                if (SavesScreen.isCSVEmpty("src/csvFiles/stats3.csv")) {
                    JOptionPane.showMessageDialog(frame, "Save file does not exist, chose another, or start new game.");
                } else {
                    // if the save file isn't empty, load the game
                    loadSave.loadGame("src/csvFiles/stats3.csv");
                    dispose();
                    new gameScreen("src/csvFiles/stats3.csv");
                }
            }
        });

        // return to main menu button
        JButton returnButton = new JButton("Return to Main Menu");
        returnButton.setBounds(880, 720, 300, 60);
        returnButton.setBackground(Color.GREEN);
        returnButton.setForeground(Color.BLACK);
        returnButton.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(returnButton);

        // add the action for returning to the main menu
        returnButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new MainMenu(0);
            }
        });

        this.add(mainPanel);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
}
