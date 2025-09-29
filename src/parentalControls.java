import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;


/**
 * @author Davit Najaryan
 * @date March 18, 2025
 * @description This class will implement the parental controls menu
 */

public class parentalControls extends JFrame
{
 
    //Instance variables
    private ImageIcon rectangleIcon;
    private ImageIcon pcText;
    private ImageIcon setRestrictionsIcon;
    private ImageIcon viewStatsIcon;
    private ImageIcon resetStatsIcon;
    private ImageIcon revivePetIcon;
    private ImageIcon backIcon;

    private JLabel pcTextLabel;
    private JLabel rectangleLabel;

    private JButton setRestrictionsButton;
    private JButton viewStatsButton;
    private JButton resetStatsButton;
    private JButton revivePetButton;
    private JButton backButton;

    //Construcor
    public parentalControls()
    {

        //default setup for the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);  
        this.setLocationRelativeTo(null);
        this.setResizable(false);

            /// --- Load Images ---
                    
        this.rectangleIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/defaultRectangle.png"));
        this.pcText = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/pcText.png"));
        this.setRestrictionsIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/setRestrictionsButton.png"));
        this.viewStatsIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/viewStatsButton.png"));
        this.resetStatsIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/resetStatsButton.png"));
        this.revivePetIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/revivePetButton.png"));
        this.backIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/backButton.png"));

        this.rectangleLabel = new JLabel(rectangleIcon);
        this.pcTextLabel = new JLabel(pcText);

        this.setRestrictionsButton = new JButton(this.setRestrictionsIcon);
        this.viewStatsButton = new JButton(this.viewStatsIcon);
        this.resetStatsButton = new JButton(this.resetStatsIcon);
        this.revivePetButton = new JButton(this.revivePetIcon);
        this.backButton = new JButton(this.backIcon);

            /// --- MAIN PANEL ---

        //make a new panel
        JPanel parentalControlsPanel = new JPanel();
        BorderLayout myLayout = new BorderLayout();
        //set the layout
        parentalControlsPanel.setLayout(myLayout);


            /// --- RECTANGLE LABEL ---

        //set the rectangle to be centred
        this.rectangleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //make a new layout (we well add components to the rectangle label)
        this.rectangleLabel.setLayout(new BorderLayout());

        this.pcTextLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //add a border to the label so it fits inside the rectangle
        this.pcTextLabel.setBorder(new EmptyBorder(60, 0, 0, 410));

            /// --- TOP PANEL ---

        //make a seperate top panel for the parental controls text
        JPanel panelForTop = new JPanel();
        panelForTop.setOpaque(false); 

        //set the layout
        FlowLayout topLayout = new FlowLayout(FlowLayout.CENTER, 20, 0);
        panelForTop.setLayout(topLayout);

        panelForTop.add(this.pcTextLabel);
        
        //add it to the rectangle label
        this.rectangleLabel.add(panelForTop, BorderLayout.NORTH);

           /// --- BUTTONS PANEL ---

        JPanel panelForButtons = new JPanel();
        panelForButtons.setOpaque(false);
        //make a new box layout for the buttons
        BoxLayout centeredButtonLayout = new BoxLayout(panelForButtons, BoxLayout.Y_AXIS);
        panelForButtons.setLayout(centeredButtonLayout);

        this.setRestrictionsButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.viewStatsButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.resetStatsButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.revivePetButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.backButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        // move the panel so it fits within the rectangle
        panelForButtons.setBorder(BorderFactory.createEmptyBorder(50, 100, 0, 0));

        //add the buttons to the panel
        panelForButtons.add(this.setRestrictionsButton);
        panelForButtons.add(spacingForButtons()); 
        panelForButtons.add(this.viewStatsButton);
        panelForButtons.add(spacingForButtons());
        panelForButtons.add(this.resetStatsButton);
        panelForButtons.add(spacingForButtons());
        panelForButtons.add(this.revivePetButton);
        panelForButtons.add(spacingForButtons());
        panelForButtons.add(this.backButton);

        //add button panel to rectangle label
        this.rectangleLabel.add(panelForButtons, BorderLayout.CENTER);


            /// --- BUTTON ACTIONS ---
        
        //back button logic
        backButton.addActionListener(e -> {

            //make a new instance of the main menu
            new MainMenu(0);

            //close the parental controls
            dispose();
            System.out.println("switching to main menu");

        });

        //set restrictions button logic
        setRestrictionsButton.addActionListener(e -> {

            //make a new instance of the parental settings screen
            new parentalRestrictScreen();

            //close the parental controls
            System.out.println("opening parental settings");

        });

        //revive pet button
        revivePetButton.addActionListener(e -> {

            //make a new instance of the parental settings screen
            new RevivePet();

            //close the parental controls
            dispose();
            System.out.println("switching to revive pet");

        });

        //reset stats button
        resetStatsButton.addActionListener(e -> {

            //clear runtime file by overwriting and writing 0
            try (FileWriter writer = new FileWriter("runtime.txt", false)) 
            {
                writer.write("0\n");
            } catch (IOException x) 
            {
                x.printStackTrace();
            }

            //make new instance of reset stats screen class
            new ResetStatsScreen();

            //close the parental controls
            dispose();
            System.out.println("switching to reset stats screen");

        });

        //view stats button
        viewStatsButton.addActionListener(e -> {

            //make a new instance of the view stats class
            new ViewStats();

            //close the parental controls
            dispose();
            System.out.println("switching to view stats screen");

        });
        


        // add all attributes to the main panel
        parentalControlsPanel.add(this.rectangleLabel, BorderLayout.CENTER);

        //add panel to frame
        this.add(parentalControlsPanel);
        this.setVisible(true);



    }

    /**
     * this function returns a value for the button spacing
     * 
     * @return spacing value
     */
    private Component spacingForButtons()
    {

        Component verticalSpacing = Box.createVerticalStrut(20);

        return verticalSpacing;
    }

}
