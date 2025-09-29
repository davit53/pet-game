import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * @author Davit Najaryan
 * @author Gabriel Rovis-Palmer
 * @date March 18, 2025
 * @description This class will implement the menu for pet selection
 */

public class petSelect extends JFrame 
{
    
    //Instance Variables
    private ImageIcon rectangleIcon;
    private ImageIcon petSelectText;
    private ImageIcon bluePet;
    private ImageIcon redPet;
    private ImageIcon pinkPet;
    private ImageIcon blueAttributesIcon;
    private ImageIcon redAttributesIcon;
    private ImageIcon pinkAttributesIcon;
    private ImageIcon bottomText;

    private JLabel rectangleLabel;
    private JLabel petSelectLabel;
    private JLabel blueAttributesLabel;
    private JLabel redAttributesLabel;
    private JLabel pinkAttributesLabel;
    private JLabel bottomTextLabel;

    private JButton redButton;
    private JButton blueButton;
    private JButton pinkButton;

    private Pet redPetDefault;
    private Pet bluePetDefault;
    private Pet pinkPetDefault;


    /**
     * Constructor to initialize ths pet select screen and its functionality.
     */
    public petSelect()
    {
        //Initialize the default values of the 3 types of pets
        redPetDefault = new Pet1("Sung Jinwoo", "images/petIcons/pet1/normal_Red.png", 100, 100, 100, 100, 100, 1, 0);
        bluePetDefault = new Pet2("Sung Jinwoo", "images/petIcons/pet2/normal_Blue.png", 100, 100, 100, 100, 100, 2, 0);
        pinkPetDefault = new Pet3("Sung Jinwoo", "images/petIcons/pet3/normal_Pink.png", 100, 100, 100, 100, 100, 3, 0);

        //default setup for the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);  
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        

            /// --- Load Images ---

        this.rectangleIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/defaultRectangle.png"));
        this.petSelectText = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/petSelectText.png"));
        this.bluePet = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/blueGuy.png"));
        this.redPet = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/redGuy.png"));
        this.pinkPet = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/pinkGuy.png"));
        this.blueAttributesIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/blueAttributes.png"));
        this.redAttributesIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/redAttributes.png"));
        this.pinkAttributesIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/pinkAttributes.png"));
        this.bottomText = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/clickText.png"));

        //make labels
        this.rectangleLabel = new JLabel(rectangleIcon);
        this.petSelectLabel = new JLabel(petSelectText);
        this.blueAttributesLabel = new JLabel(blueAttributesIcon);
        this.redAttributesLabel = new JLabel(redAttributesIcon);
        this.pinkAttributesLabel = new JLabel(pinkAttributesIcon);
        this.bottomTextLabel = new JLabel(bottomText);

        //make buttons
        this.redButton = new JButton(this.redPet);
        this.blueButton = new JButton(this.bluePet);
        this.pinkButton = new JButton(this.pinkPet);


            /// --- MAIN PANEL ---

        //make a new panel
        JPanel petSelectPanel = new JPanel();
        BorderLayout myLayout = new BorderLayout();
        //set the layout
        petSelectPanel.setLayout(myLayout);

            /// --- RECTANGLE LABEL ---

        //set the rectangle to be centred
        this.rectangleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //make a new layout (we well add components to the rectangle label)
        this.rectangleLabel.setLayout(new BorderLayout());

        this.petSelectLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //add a border to the label so it fits inside the rectangle
        this.petSelectLabel.setBorder(new EmptyBorder(60, 0, 0, 0));

            /// --- TOP PANEL ---

        //make a seperate top panel for the parental controls text
        JPanel panelForTop = new JPanel();
        panelForTop.setOpaque(false); 

        //set the layout
        FlowLayout topLayout = new FlowLayout(FlowLayout.CENTER, 50, 10);
        panelForTop.setLayout(topLayout);
        panelForTop.add(this.petSelectLabel);

        //add it to the rectangle label
        this.rectangleLabel.add(panelForTop, BorderLayout.NORTH);

        //Create a bottom panel
        JPanel panelForBottom = new JPanel();
        panelForBottom.setOpaque(false);
        panelForBottom.setLayout(new FlowLayout(FlowLayout.CENTER, 100, 90));

        //Create sub-panels
        JPanel panelForBottom1 = new JPanel();
        panelForBottom1.setOpaque(false);
        panelForBottom1.setLayout(new FlowLayout(FlowLayout.LEFT));
        panelForBottom1.add(this.redAttributesLabel);
        panelForBottom.add(panelForBottom1);

        //Sub-panel 2
        JPanel panelForBottom2 = new JPanel();
        panelForBottom2.setOpaque(false);
        panelForBottom2.setLayout(new FlowLayout(FlowLayout.CENTER));
        panelForBottom2.add(this.blueAttributesLabel);
        panelForBottom.add(panelForBottom2);
        
        //Sub-panel 3
        JPanel panelForBottom3 = new JPanel();
        panelForBottom3.setOpaque(false);
        panelForBottom3.setLayout(new FlowLayout(FlowLayout.RIGHT));
        panelForBottom3.add(this.pinkAttributesLabel);
        panelForBottom3.add(this.pinkAttributesLabel);
        panelForBottom.add(panelForBottom3);

        //Add the bottom panel to rectangleLabel
        this.rectangleLabel.add(panelForBottom, BorderLayout.SOUTH);
        
        //Show the red pet icon 
        ImageIcon petIcon1 = this.redPet;
        Image petImage1 = petIcon1.getImage();
        Image scaledImage = petImage1.getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        ImageIcon newIcon = new ImageIcon(scaledImage);
        JLabel petImage = new JLabel(newIcon);
        petImage.setBounds(100, 150, 250, 250);
        petSelectPanel.add(petImage);

        //Red pet's button
        JLabel petImageLabel1 = new JLabel(new ImageIcon(petImage1));
        petImageLabel1.setBounds(100, 150, 250, 250);
        petImageLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
        
        //Method to handle mouse input
        public void mouseClicked(java.awt.event.MouseEvent e) {
            //Prompt the user to name their pet, no input sets the default value of "Sung Jinwoo"
            JFrame frame = new JFrame();
            String petName = JOptionPane.showInputDialog(frame, "Enter a name for your new pet:");

            if (petName ==null || petName.trim().isEmpty()) {
                petName = "Sung Jinwoo";
            }
            redPetDefault.setName(petName);

            //Find an empty save file to store the data
            if (isCSVEmpty("src/csvFiles/stats1.csv")){
                loadSave.saveGame(redPetDefault, "src/csvFiles/stats1.csv");
                new gameScreen("src/csvFiles/stats1.csv");
                dispose();
            } else if (!isCSVEmpty("src/csvFiles/stats1.csv") && isCSVEmpty("src/csvFiles/stats2.csv")){
                loadSave.saveGame(redPetDefault, "src/csvFiles/stats2.csv");
                new gameScreen("src/csvFiles/stats2.csv");
                dispose();
            } else if (!isCSVEmpty("src/csvFiles/stats1.csv") && !isCSVEmpty("src/csvFiles/stats2.csv") && isCSVEmpty("src/csvFiles/stats3.csv")){
                loadSave.saveGame(redPetDefault, "src/csvFiles/stats3.csv");
                new gameScreen("src/csvFiles/stats3.csv");
                dispose();
            } else{
                //If all saves are full
                JOptionPane.showMessageDialog(petSelectPanel, "All save files are currently used, either delete one or load an existing game.");
            }
        }
        });
        petSelectPanel.add(petImageLabel1);

        //Show the blue pet's icon
        ImageIcon petIcon2 = this.bluePet;
        Image petImage2 = petIcon2.getImage();
        Image scaledImage2 = petImage2.getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        ImageIcon newIcon2 = new ImageIcon(scaledImage2);
        JLabel petImag = new JLabel(newIcon2);
        petImag.setBounds(450, 150, 250, 250);
        petSelectPanel.add(petImag);

        //Create the button for the blue pet
        JLabel petImageLabel2 = new JLabel(new ImageIcon(petImage2));
        petImageLabel2.setBounds(450, 150, 250, 250);
        petImageLabel2.addMouseListener(new java.awt.event.MouseAdapter() {

        //Method to handle mouse input
        public void mouseClicked(java.awt.event.MouseEvent e) {
            //Get the name of the pet from the user - default = "Sung Jinwoo"
            JFrame frame = new JFrame();
            String petName = JOptionPane.showInputDialog(frame, "Enter a name for your new pet:");
            if (petName ==null || petName.trim().isEmpty()) {
                petName = "Sung Jinwoo";
            }
            bluePetDefault.setName(petName);

            //Find an empty save file
            if (isCSVEmpty("src/csvFiles/stats1.csv")){
                loadSave.saveGame(bluePetDefault, "src/csvFiles/stats1.csv");
                new gameScreen("src/csvFiles/stats1.csv");
                dispose();
            } else if (!isCSVEmpty("src/csvFiles/stats1.csv") && isCSVEmpty("src/csvFiles/stats2.csv")){
                loadSave.saveGame(bluePetDefault, "src/csvFiles/stats2.csv");
                new gameScreen("src/csvFiles/stats2.csv");
                dispose();
            } else if (!isCSVEmpty("src/csvFiles/stats1.csv") && !isCSVEmpty("src/csvFiles/stats2.csv") && isCSVEmpty("src/csvFiles/stats3.csv")){
                loadSave.saveGame(bluePetDefault, "src/csvFiles/stats3.csv");
                new gameScreen("src/csvFiles/stats3.csv");
                dispose();
            } else{
                //if there are no empty save files
                JOptionPane.showMessageDialog(petSelectPanel, "All save files are currently used, either delete one or load an existing game.");
            }
        }
        });
        petSelectPanel.add(petImageLabel2);

        //Add the pink pet's icon
        ImageIcon petIcon3 = this.pinkPet;
        Image petImage3 = petIcon3.getImage();
        Image scaledImage3 = petImage3.getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        ImageIcon newIcon3 = new ImageIcon(scaledImage3);
        JLabel petIma = new JLabel(newIcon3);
        petIma.setBounds(800, 150, 250, 250);
        petSelectPanel.add(petIma);

        //Add the button to the pink pet
        JLabel petImageLabel3 = new JLabel(new ImageIcon(petImage3));
        petImageLabel3.setBounds(800, 150, 250, 250);
        petImageLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
        
        //Method to handle mouse input
        public void mouseClicked(java.awt.event.MouseEvent e) {
            //Get the name from the user
            JFrame frame = new JFrame();
            String petName = JOptionPane.showInputDialog(frame, "Enter a name for your new pet:");
            if (petName == null || petName.trim().isEmpty()) {
                petName = "Sung Jinwoo";
            }
            pinkPetDefault.setName(petName);

            //Find an empty save file
            if (isCSVEmpty("src/csvFiles/stats1.csv")){
                loadSave.saveGame(pinkPetDefault, "src/csvFiles/stats1.csv");
                new gameScreen("src/csvFiles/stats1.csv");
                dispose();
            } else if (!isCSVEmpty("src/csvFiles/stats1.csv") && isCSVEmpty("src/csvFiles/stats2.csv")){
                loadSave.saveGame(pinkPetDefault, "src/csvFiles/stats2.csv");
                new gameScreen("src/csvFiles/stats2.csv");
                dispose();
            } else if (!isCSVEmpty("src/csvFiles/stats1.csv") && !isCSVEmpty("src/csvFiles/stats2.csv") && isCSVEmpty("src/csvFiles/stats3.csv")){
                loadSave.saveGame(pinkPetDefault, "src/csvFiles/stats3.csv");
                new gameScreen("src/csvFiles/stats3.csv");
                dispose();
            } else{
                //If no empty files exist
                JOptionPane.showMessageDialog(petSelectPanel, "All save files are currently used, either delete one or load an existing game.");
            }
        }
        });
        petSelectPanel.add(petImageLabel3);

        //Add the return to main menu button
        JButton returnButton = new JButton("Return to Main Menu");
        returnButton.setBounds(100, 820, 300, 30);
        returnButton.setBackground(Color.GREEN);
        returnButton.setForeground(Color.BLACK);
        returnButton.setFont(new Font("Arial", Font.BOLD, 18));
        petSelectPanel.add(returnButton);
        
        //Add the delete a saved game button
        JButton deleteButton = new JButton("Delete a Saved Game");
        deleteButton.setBounds(800, 820, 300, 30);
        deleteButton.setBackground(Color.GREEN);
        deleteButton.setForeground(Color.BLACK);
        deleteButton.setFont(new Font("Arial", Font.BOLD, 18));
        petSelectPanel.add(deleteButton);
    
        //Add the action to the delete the save button
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame frame = new JFrame();
                String saveDeleteChoice = JOptionPane.showInputDialog(frame, "Which save to delete 1,2, or 3:");
                try {
                    //if the user entered a valid input, deleted the corresponding save file
                    int choice = Integer.parseInt(saveDeleteChoice);
        
                    if (choice == 1 || choice == 2 || choice == 3) {
                        clearCSVFile("src/csvFiles/stats" + choice + ".csv");
                    } else {
                        //if the user entered an invalid input
                        JOptionPane.showMessageDialog(petSelectPanel, "Please enter 1, 2, or 3.");
                    }
                } catch (NumberFormatException ex) {
                }
            }
        });
        
        //If the main menu button is pressed, go back to the main menu
        returnButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new MainMenu(); 
            }
        });

        // add all attributes to the main panel
        petSelectPanel.add(this.rectangleLabel, BorderLayout.CENTER);

        //add panel to frame
        this.add(petSelectPanel);

        this.setVisible(true);

    }
    //Method for checking is a CSV file empty
    // @param fileName The name of the file to check 
    public boolean isCSVEmpty(String fileName) {
        //Create a new buffered reader 
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            //Try to read a line
            return br.readLine() == null;
        //If the line is null, then the file is empty, and can return true
        } catch (IOException exception) {
            return true;
        }
    }

    //method for clearing a CSV file
    //@param fileName The name of the file to clear
    public static void clearCSVFile(String fileName) {
        //Create a new fileWriter
        try (FileWriter writer = new FileWriter(fileName)) {
            //Override all text with blank string
            writer.write(""); 
        //If file doesn't exist
        } catch (IOException e) {
        }
    }
}
