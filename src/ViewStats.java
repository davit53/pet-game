import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * @author Davit Najaryan
 * @date March 30, 2025
 * @description This class will displays that the current statistics to the user
 *  
 */

public class ViewStats extends JFrame
{

    //Instance Variables
    private ImageIcon rectangleIcon;
    private ImageIcon backToMenuIcon;
    private ImageIcon statsText;

    private JLabel rectangleLabel;
    private JLabel statsLabel;

    private JButton backToMenuButton;


    /**
     * Consructor that will display the gui widow for the stats of avarage playtime and total playtime
     */
    public ViewStats()
    {

        //default setup for the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);  
        this.setLocationRelativeTo(null);
        this.setResizable(false);

            /// --- Load Images ---
                    
        this.rectangleIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/defaultRectangle.png"));
        this.backToMenuIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/backToMain.png"));
        this.statsText = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/stats.png"));

        this.rectangleLabel = new JLabel(rectangleIcon);
        this.statsLabel = new JLabel(statsText);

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

        this.statsLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //add a border to the label so it fits inside the rectangle
        this.statsLabel.setBorder(new EmptyBorder(60, 0, 0, 0));

            /// --- TOP PANEL ---

        //make a seperate top panel for the parental controls text
        JPanel panelForTop = new JPanel();
        panelForTop.setOpaque(false); 

        //set the layout
        FlowLayout topLayout = new FlowLayout(FlowLayout.CENTER, 20, 0);
        panelForTop.setLayout(topLayout);

        panelForTop.add(this.statsLabel);
        
        //add it to the rectangle label
        this.rectangleLabel.add(panelForTop, BorderLayout.NORTH);

            /// --- TEXT PANEL

        int totalPlaytime = 0;
        String currLine;
        int totalSessions = 0;
        int avgPlaytime = 0;

        //read the total playime from runtime.txt
        try {

            BufferedReader reader = new BufferedReader(new FileReader("runtime.txt"));

            //loop while the next line exists
            while ((currLine = reader.readLine()) != null) 
            {
                //track the number of sessions
                totalSessions++;

                //add to total playitme
                totalPlaytime = totalPlaytime + Integer.parseInt(currLine.trim());

            }

            //make sure stats have not been reset
            if(totalPlaytime != 0)
            {
                avgPlaytime = totalPlaytime / totalSessions;
            }
            else
            {
                avgPlaytime = 0;
            }
            
            
            reader.close();
             
        } catch (IOException e) 
        {
            e.printStackTrace();
        } 

        JLabel group52Label = new JLabel("<html>Total Playtime: " + totalPlaytime + " seconds" + "<br>Average per session: " + avgPlaytime + " seconds</html>");
        group52Label.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
        group52Label.setForeground(Color.BLACK);
        group52Label.setBorder(new EmptyBorder(100,100,0,10));
        
        //new panel for the group52Label
        JPanel labelPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        labelPanel.setOpaque(false);
        labelPanel.add(group52Label);
        
        //add panel to the bottom of main panel
        rectangleLabel.add(labelPanel, BorderLayout.NORTH);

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
