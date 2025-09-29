import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * @author Davit Najaryan
 * @date March 30, 2025
 * @description This class will displays that the save file is empty and allows the user to return to menu
 *  
 */

public class DisplayEmptyFile extends JFrame
{

    //Instance Variables
    private ImageIcon rectangleIcon;
    private ImageIcon backToMenuIcon;
    private ImageIcon emptyFileText;

    private JLabel rectangleLabel;
    private JLabel emptyFileLabel;

    private JButton backToMenuButton;


    /**
     * Consructor that will display the gui widow for an empty file when user slects revive pet on empty file
     */
    public DisplayEmptyFile()
    {

        //default setup for the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);  
        this.setLocationRelativeTo(null);
        this.setResizable(false);

            /// --- Load Images ---
                    
        this.rectangleIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/defaultRectangle.png"));
        this.backToMenuIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/backToMain.png"));
        this.emptyFileText = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/emptyFile.png"));

        this.rectangleLabel = new JLabel(rectangleIcon);
        this.emptyFileLabel = new JLabel(emptyFileText);

        this.backToMenuButton = new JButton(backToMenuIcon);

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

        this.emptyFileLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //add a border to the label so it fits inside the rectangle
        this.emptyFileLabel.setBorder(new EmptyBorder(60, 0, 0, 0));

            /// --- TOP PANEL ---

        //make a seperate top panel for the parental controls text
        JPanel panelForTop = new JPanel();
        panelForTop.setOpaque(false); 

        //set the layout
        FlowLayout topLayout = new FlowLayout(FlowLayout.CENTER, 20, 0);
        panelForTop.setLayout(topLayout);

        panelForTop.add(this.emptyFileLabel);
        
        //add it to the rectangle label
        this.rectangleLabel.add(panelForTop, BorderLayout.NORTH);

            /// --- BUTTONS PANEL ---

        JPanel panelForButtons = new JPanel();
        panelForButtons.setOpaque(false);
        //make a new box layout for the buttons
        BoxLayout centeredButtonLayout = new BoxLayout(panelForButtons, BoxLayout.Y_AXIS);
        panelForButtons.setLayout(centeredButtonLayout);

        this.backToMenuButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        // move the panel so it fits within the rectangle
        panelForButtons.setBorder(BorderFactory.createEmptyBorder(50, 100, 0, 0));

        panelForButtons.add(this.backToMenuButton); 

            /// --- BUTTON ACTIONS ---

        //back button logic
        backToMenuButton.addActionListener(e -> {

            //make a new instance of the main menu
            new MainMenu(0);

            //close the parental controls
            dispose();
            System.out.println("switching to main menu");

        });

        //add button panel to rectangle label
        this.rectangleLabel.add(panelForButtons, BorderLayout.CENTER);

        // add all attributes to the main panel
        parentalControlsPanel.add(this.rectangleLabel, BorderLayout.CENTER);

        //add panel to frame
        this.add(parentalControlsPanel);
        this.setVisible(true);


    }


}
