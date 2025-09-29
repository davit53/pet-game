import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;

/**
 * @author Davit Najaryan
 * @date March 18, 2025
 * @description This class will implement the main menu functionality; it uses
 *              java swing to create GUI
 */

public class MainMenu extends JFrame {

    // Instance Variables
    private ImageIcon rectangleIcon;
    private ImageIcon welcomeText;
    private ImageIcon newGameButtonIcon;
    private ImageIcon loadGameButtonIcon;
    private ImageIcon tutorialButtonIcon;
    private ImageIcon pcButtonIcon;
    private ImageIcon exitButtonIcon;

    private ImageIcon bluePet;
    private ImageIcon redPet;
    private ImageIcon pinkPet;

    private JLabel rectangleLabel;
    private JLabel welcomeTextLabel;
    private JLabel bluePetLabel;
    private JLabel redPetLabel;
    private JLabel pinkPetLabel;

    private JButton newGameButton;
    private JButton loadGameButton;
    private JButton tutorialButton;
    private JButton pcButton;
    private JButton exitGameButton;

    private parentalRestrictions restrictions;

    private long startTime;

    //overide constrcutor
    public MainMenu() {
        this(System.currentTimeMillis());
    }

    // constructor
    public MainMenu(long time) {

        //track time
        this.startTime = time;

        // create instance of parentalRestrictions and load restrictions from file to
        // make sure it is updated
        restrictions = new parentalRestrictions();
        restrictions.loadSettings();

        // default setup for the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        

            /// --- Load Images ---

        this.rectangleIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/defaultRectangle.png"));
        this.welcomeText = new ImageIcon(getClass().getResource("/images/balsamiqAssets/welcomeText.png"));
        this.bluePet = new ImageIcon(getClass().getResource("/images/petIcons/mainMenuPetAssets/bluePet.png"));
        this.redPet = new ImageIcon(getClass().getResource("/images/petIcons/mainMenuPetAssets/redPet.png"));
        this.pinkPet = new ImageIcon(getClass().getResource("/images/petIcons/mainMenuPetAssets/pinkPet.png"));
        this.newGameButtonIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/newGameButton.png"));
        this.loadGameButtonIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/loadGameButton.png"));
        this.tutorialButtonIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/tutorialButton.png"));
        this.pcButtonIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/pcButton.png"));
        this.exitButtonIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/exitButton.png"));

        // create labels for the images
        this.rectangleLabel = new JLabel(rectangleIcon);
        this.welcomeTextLabel = new JLabel(welcomeText);
        this.bluePetLabel = new JLabel(bluePet);
        this.redPetLabel = new JLabel(redPet);
        this.pinkPetLabel = new JLabel(pinkPet);

        // make buttons
        this.newGameButton = new JButton(this.newGameButtonIcon);
        this.loadGameButton = new JButton(this.loadGameButtonIcon);
        this.tutorialButton = new JButton(this.tutorialButtonIcon);
        this.pcButton = new JButton(this.pcButtonIcon);
        this.exitGameButton = new JButton(this.exitButtonIcon);

        // make a new panel
        JPanel mainMenuPanel = new JPanel();
        BorderLayout myLayout = new BorderLayout();
        // set the layout
        mainMenuPanel.setLayout(myLayout);


        //Text that shows out group's info
        JLabel group52Label = new JLabel("<html>Developed by: Davit Narjaryan, Dorty Ange Sanduk Makaloni, Elvis Thai, Gabriel Rovis-Palmer, Khanh Vy (Yvonne) Dao<br>Group: 52 | Winter 2025 | Created for CS2212 at Western University</html>");
        group52Label.setFont(new Font("Comic Sans MS", Font.PLAIN, 12));
        group52Label.setForeground(Color.BLACK);
        group52Label.setBorder(new EmptyBorder(10,10,0,10));
        
        //new panel for the group52Label
        JPanel labelPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        labelPanel.setOpaque(false);
        labelPanel.add(group52Label);
        
        //add panel to the bottom of main panel
        mainMenuPanel.add(labelPanel, BorderLayout.SOUTH);
        
        this.add(mainMenuPanel);
        this.setVisible(true);

        // set the rectangle to be centred
        rectangleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        // make a new layout so we can add components on it
        rectangleLabel.setLayout(new BorderLayout());

        welcomeTextLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // add a border to the label so it fits inside the rectangle
        welcomeTextLabel.setBorder(new EmptyBorder(50, 0, 0, 0));
        bluePetLabel.setBorder(new EmptyBorder(50, 0, 0, 0));
        redPetLabel.setBorder(new EmptyBorder(60, 0, 0, 0));
        pinkPetLabel.setBorder(new EmptyBorder(0, 0, 40, 900));

            /// --- TOP PANEL ---

        //make a seperate top panel for the text and 2 pet icons
        JPanel panelForTop = new JPanel();
        panelForTop.setOpaque(false); // make it transperent
        FlowLayout topLayout = new FlowLayout(FlowLayout.CENTER, 20, 0);
        panelForTop.setLayout(topLayout);

        //add to sperate top panel
        panelForTop.add(bluePetLabel);
        panelForTop.add(welcomeTextLabel);
        panelForTop.add(redPetLabel);

        //add to panel
        mainMenuPanel.add(rectangleLabel, BorderLayout.CENTER);

            /// --- BUTTONS PANEL ---

        JPanel centerdPanelForButtons = new JPanel();
        centerdPanelForButtons.setOpaque(false);
        //make a new box layout for the buttons
        BoxLayout centeredButtonLayout = new BoxLayout(centerdPanelForButtons, BoxLayout.Y_AXIS);
        centerdPanelForButtons.setLayout(centeredButtonLayout);

        this.newGameButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        //newGameButton.setBorder(new EmptyBorder(20,0,0,0)); //move the new game
        //button a bit away from title
        this.loadGameButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        this.tutorialButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        this.pcButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        this.exitGameButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        //add the buttons to the panel
        centerdPanelForButtons.add(newGameButton);
        centerdPanelForButtons.add(spacingForButtons());
        centerdPanelForButtons.add(loadGameButton);
        centerdPanelForButtons.add(spacingForButtons());
        centerdPanelForButtons.add(tutorialButton);
        centerdPanelForButtons.add(spacingForButtons());
        centerdPanelForButtons.add(pcButton);
        centerdPanelForButtons.add(spacingForButtons());
        centerdPanelForButtons.add(exitGameButton);

        //add to the rectangle asset
        rectangleLabel.add(panelForTop, BorderLayout.NORTH);
        rectangleLabel.add(pinkPetLabel, BorderLayout.SOUTH);
        rectangleLabel.add(centerdPanelForButtons, BorderLayout.CENTER);

            /// --- BUTTON ACTIONS ---

        //exit button
        exitGameButton.addActionListener(e -> {

            //track the end time when exit button pressed
            long endTime = System.currentTimeMillis();

            //calculat total 
            long totalRuntime = endTime - main.startTime;

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("runtime.txt", true))) 
            {

                //divide the total runtime by 1000 to convert it to seconds and write to file
                writer.write("" + (totalRuntime/1000));
                writer.newLine();

            } catch (IOException x) 
            {
                x.printStackTrace();
            }

            System.out.println("exiting game");
            System.exit(0);

        });

        //parental controls button
        pcButton.addActionListener(e -> {
            //make user input password whenever clicked
            String presetPassword = "1234"; // hardcode password as 1234
            String enteredPassword = JOptionPane.showInputDialog(null, "Enter Password:", "Set Restrictions",
                    JOptionPane.PLAIN_MESSAGE);

            //if entered password does not equal preset password then show error message,
            //if it is correct open parental controls
            if (enteredPassword != null && enteredPassword.equals(presetPassword)) {
                System.out.println("switching to parental controls");
                new parentalControls();
                dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Incorrect password!", "Access Denied", JOptionPane.ERROR_MESSAGE);
            }
        });

        //new game button
        newGameButton.addActionListener(e -> {
            //get current time and compare with restriction time to see if they are able to
            //play
            LocalTime currentTime = LocalTime.now();
            LocalTime restrictedStartTime = restrictions.getStartTime();
            LocalTime restrictedEndTime = restrictions.getEndTime();
            boolean isRestricted = restrictions.isEnabled();

            //if it's during the restricted time and restriction is enabled then show
            //message saying it is disabled
            if (isRestricted && (currentTime.isAfter(restrictedStartTime) && currentTime.isBefore(restrictedEndTime))) {
                JOptionPane.showMessageDialog(null, "Game access is restricted at this time!", "Access Denied",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                // if it is not during restricted time open menu normally
                new petSelect();
                dispose();
                System.out.println("Switching to new game");
            }

        });

        //load game button
        loadGameButton.addActionListener(e -> {
            //get current time and compare with restriction time to see if they are able to
            //play
            LocalTime currentTime = LocalTime.now();
            LocalTime restrictedStartTime = restrictions.getStartTime();
            LocalTime restrictedEndTime = restrictions.getEndTime();
            boolean isRestricted = restrictions.isEnabled();

            //if it's during the restricted time and restriction is enabled then show
            //message saying it is disabled
            if (isRestricted && (currentTime.isAfter(restrictedStartTime) && currentTime.isBefore(restrictedEndTime))) {
                JOptionPane.showMessageDialog(null, "Game access is restricted at this time!", "Access Denied",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                //if it is not during restricted time open menu normally
                new loadGameMenu();
                dispose();
                System.out.println("Switching to load game");
            }
        });

        //tutorial button
        tutorialButton.addActionListener(e -> {

            // make a new instance of the parental controls class
            new tutorialScreen();

            // close the main menu
            dispose();
            System.out.println("Switching to tutorial");

        });

        //add panel to frame
        this.add(mainMenuPanel);

        this.setVisible(true);

    }

    /**
     * this function returns a value for the button spacing
     * 
     * @return spacing value
     */
    private Component spacingForButtons() {

        Component verticalSpacing = Box.createVerticalStrut(10);

        return verticalSpacing;
    }

}
