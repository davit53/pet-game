import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * @author Gabriel Rovis-Palmer
 * @author Elvis Thai
 * @date March 27, 2025
 * @description This class will implement the main screen for the game
 */

public class gameScreen extends JFrame {
    private String saveFileName;
    private ImageIcon background;

    private ImageIcon redPetNormal;
    private ImageIcon redPetAngry;
    private ImageIcon redPetHungry;
    private ImageIcon redPetSleeping;
    private ImageIcon redPetDead;

    private ImageIcon bluePetNormal;
    private ImageIcon bluePetAngry;
    private ImageIcon bluePetHungry;
    private ImageIcon bluePetSleeping;
    private ImageIcon bluePetDead;

    private ImageIcon pinkPetNormal;
    private ImageIcon pinkPetAngry;
    private ImageIcon pinkPetHungry;
    private ImageIcon pinkPetSleeping;
    private ImageIcon pinkPetDead;

    private JLabel petSpriteLabel;
    private Timer sleepTimer;
    private boolean isGameOver = false;

    /**
     * Constructor
     */
    public gameScreen(String saveFileName) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        this.saveFileName = saveFileName;

        this.redPetNormal = changeIconSize(
                new ImageIcon(getClass().getResource("/images/petIcons/pet1/normal_Red.png")), 200, 200);
        this.redPetAngry = changeIconSize(new ImageIcon(getClass().getResource("/images/petIcons/pet1/angry_Red.png")),
                200, 200);
        this.redPetHungry = changeIconSize(
                new ImageIcon(getClass().getResource("/images/petIcons/pet1/hungry_Red.png")), 200, 200);
        this.redPetSleeping = changeIconSize(
                new ImageIcon(getClass().getResource("/images/petIcons/pet1/sleeping_Red.png")), 200, 200);
        this.redPetDead = changeIconSize(new ImageIcon(getClass().getResource("/images/petIcons/pet1/dead_Red.png")),
                200, 200);

        this.bluePetNormal = changeIconSize(
                new ImageIcon(getClass().getResource("/images/petIcons/pet3/normal_Blue.png")), 150, 150);
        this.bluePetAngry = changeIconSize(
                new ImageIcon(getClass().getResource("/images/petIcons/pet3/angry_Blue.png")), 150, 150);
        this.bluePetHungry = changeIconSize(
                new ImageIcon(getClass().getResource("/images/petIcons/pet3/hungry_Blue.png")), 150, 150);
        this.bluePetSleeping = changeIconSize(
                new ImageIcon(getClass().getResource("/images/petIcons/pet3/sleeping_Blue.png")), 150, 150);
        this.bluePetDead = changeIconSize(new ImageIcon(getClass().getResource("/images/petIcons/pet3/dead_Blue.png")),
                150, 150);

        this.pinkPetNormal = changeIconSize(
                new ImageIcon(getClass().getResource("/images/petIcons/pet2/normal_Pink.png")), 150, 150);
        this.pinkPetAngry = changeIconSize(
                new ImageIcon(getClass().getResource("/images/petIcons/pet2/angry_Pink.png")), 150, 150);
        this.pinkPetHungry = changeIconSize(
                new ImageIcon(getClass().getResource("/images/petIcons/pet2/hungry_Pink.png")), 150, 150);
        this.pinkPetSleeping = changeIconSize(
                new ImageIcon(getClass().getResource("/images/petIcons/pet2/sleeping_Pink.png")), 150, 150);
        this.pinkPetDead = changeIconSize(new ImageIcon(getClass().getResource("/images/petIcons/pet2/dead_Pink.png")),
                150, 150);

        HashMap<String, String> petStats;

        this.background = new ImageIcon(getClass().getResource("/images/bkg.png"));

        switch (saveFileName) {
            case "src/csvFiles/stats1.csv":
                petStats = loadSave.loadGame("src/csvFiles/stats1.csv");
                break;
            case "src/csvFiles/stats2.csv":
                petStats = loadSave.loadGame("src/csvFiles/stats2.csv");
                break;
            default:
                petStats = loadSave.loadGame("src/csvFiles/stats3.csv");
                break;

        }
        int petType = Integer.parseInt(petStats.get("petType"));

        Pet myPet;
        if (petType == 1) {
            myPet = new Pet1(petStats.get("petName"), petStats.get("petImage"),
                    Integer.parseInt(petStats.get("petHealth")), Integer.parseInt(petStats.get("petSleep")),
                    Integer.parseInt(petStats.get("petFullness")), Integer.parseInt(petStats.get("petHappiness")),
                    Integer.parseInt(petStats.get("petSpecialStat")), Integer.parseInt(petStats.get("petType")),
                    Integer.parseInt(petStats.get("gameScore")));
        } else if (petType == 2) {
            myPet = new Pet2(petStats.get("petName"), petStats.get("petImage"),
                    Integer.parseInt(petStats.get("petHealth")), Integer.parseInt(petStats.get("petSleep")),
                    Integer.parseInt(petStats.get("petFullness")), Integer.parseInt(petStats.get("petHappiness")),
                    Integer.parseInt(petStats.get("petSpecialStat")), Integer.parseInt(petStats.get("petType")),
                    Integer.parseInt(petStats.get("gameScore")));
        } else {
            myPet = new Pet3(petStats.get("petName"), petStats.get("petImage"),
                    Integer.parseInt(petStats.get("petHealth")), Integer.parseInt(petStats.get("petSleep")),
                    Integer.parseInt(petStats.get("petFullness")), Integer.parseInt(petStats.get("petHappiness")),
                    Integer.parseInt(petStats.get("petSpecialStat")), Integer.parseInt(petStats.get("petType")),
                    Integer.parseInt(petStats.get("gameScore")));
        }

        myPet.setFullness(Integer.parseInt(petStats.get("petFullness")));
        myPet.setHappiness(Integer.parseInt(petStats.get("petHappiness")));
        myPet.setHealth(Integer.parseInt(petStats.get("petHealth")));
        myPet.setSleep(Integer.parseInt(petStats.get("petSleep")));
        myPet.setName(petStats.get("petName"));
        myPet.setSprite(petStats.get("petImage"));
        myPet.setType(Integer.parseInt(petStats.get("petType")));
        myPet.setScore(Integer.parseInt(petStats.get("gameScore")));
        myPet.setSpecialStat(Integer.parseInt(petStats.get("petSpecialStat")));

        JFrame frame = new JFrame("PixelPals");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 900);
        frame.setLayout(new BorderLayout());

        // background
        JPanel mainPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        mainPanel.setLayout(null);

        if (myPet.getType() == 1) {
            petSpriteLabel = new JLabel(redPetNormal);
        } else if (myPet.getType() == 2) {
            petSpriteLabel = new JLabel(bluePetNormal);
        } else {
            petSpriteLabel = new JLabel(pinkPetNormal);
        }

        petSpriteLabel.setBounds(30, 20, 200, 220);
        mainPanel.add(petSpriteLabel);

        // Health Bar
        JLabel healthLabel = new JLabel("Health");
        healthLabel.setFont(new Font("Arial", Font.BOLD, 16));
        healthLabel.setBounds(1000, 20, 200, 60);
        JProgressBar healthBar = new JProgressBar(0, myPet.getMaxHealth());
        healthBar.setValue(myPet.getHealth());
        healthBar.setBounds(880, 70, 300, 60);
        healthBar.setForeground(Color.GREEN);
        healthBar.setBackground(Color.WHITE);

        mainPanel.add(healthLabel);
        mainPanel.add(healthBar);

        // Hunger Bar
        JLabel hungerLabel = new JLabel("Fullness");
        hungerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        hungerLabel.setBounds(1000, 280, 200, 60);
        JProgressBar hungerBar = new JProgressBar(0, myPet.getMaxFullness());
        hungerBar.setValue(myPet.getFullness());
        hungerBar.setBounds(880, 330, 300, 60);
        hungerBar.setForeground(Color.RED);
        hungerBar.setBackground(Color.WHITE);
        mainPanel.add(hungerLabel);
        mainPanel.add(hungerBar);

        // Sleep Bar
        JLabel sleepLabel = new JLabel("Sleep");
        sleepLabel.setFont(new Font("Arial", Font.BOLD, 20));
        sleepLabel.setBounds(1000, 150, 200, 60);
        JProgressBar sleepBar = new JProgressBar(0, myPet.getMaxSleep());
        sleepBar.setValue(myPet.getSleep());
        sleepBar.setBounds(880, 200, 300, 60);
        sleepBar.setForeground(Color.BLUE);
        sleepBar.setBackground(Color.WHITE);
        mainPanel.add(sleepLabel);
        mainPanel.add(sleepBar);

        // Happiness Bar
        JLabel happinessLabel = new JLabel("Happiness");
        happinessLabel.setFont(new Font("Arial", Font.BOLD, 20));
        happinessLabel.setBounds(980, 410, 200, 60);
        JProgressBar happinessBar = new JProgressBar(0, myPet.getMaxHappiness());
        happinessBar.setValue(myPet.getHappiness());
        happinessBar.setBounds(880, 460, 300, 60);
        happinessBar.setForeground(Color.YELLOW);
        happinessBar.setBackground(Color.WHITE);
        mainPanel.add(happinessLabel);
        mainPanel.add(happinessBar);

        // Special Bar
        JLabel specialLabel = new JLabel("Special Attribute");
        specialLabel.setFont(new Font("Arial", Font.BOLD, 20));
        specialLabel.setBounds(960, 540, 200, 60);
        JProgressBar specialBar = new JProgressBar(0, myPet.getMaxSpecialStat());
        specialBar.setValue(myPet.getSpecialStat());
        specialBar.setBounds(880, 600, 300, 60);
        specialBar.setForeground(Color.ORANGE);
        specialBar.setBackground(Color.WHITE);
        mainPanel.add(specialLabel);
        mainPanel.add(specialBar);

        JLabel petLabel = new JLabel(myPet.getName());
        petLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        petLabel.setBounds(70, 200, 300, 40);
        mainPanel.add(petLabel);

        // for sleep button
        sleepTimer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // increase sleep overtime
                if (myPet.getSleep() < myPet.getMaxSleep()) {
                    myPet.setSleep(Math.min(100, myPet.getSleep() + 2));
                    // update sleep bar and image
                    sleepBar.setValue(myPet.getSleep());
                } else {
                    myPet.setSleeping(false);
                    updatePetImage(myPet);
                    System.out.println("pet waking up");
                    sleepTimer.stop(); // stop the timer once sleep is max
                }
            }
        });

        // action buttons
        String[] actions = { "Feed Pet", "Give Gift", "Increase Special Attribute", "Put Pet to Sleep",
                "Take to the Vet", "Play", "Exercise" };
        int yPos = 300;
        for (String action : actions) {
            JButton button = new JButton(action);
            button.setBounds(30, yPos, 400, 60);
            button.setBackground(Color.GREEN);
            button.setFont(new Font("Arial", Font.BOLD, 20));

            // adding functionality
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // depending on the action/name of the button it will execute that block of code
                    // feed pet logic
                    if (action.equals("Feed Pet")) {
                        if (myPet.isDead()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently dead", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else if (myPet.isSleeping()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently sleeping", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else if (myPet.isAngry()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently angry", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            myPet.setScore(myPet.getScore() + 1);
                            System.out.println("Opening Inventory to feed pet..");
                            Inventory inventoryWindow = new Inventory(myPet, "Food");
                            inventoryWindow.setVisible(true);
                        }
                        // give gift logic
                    } else if (action.equals("Give Gift")) {
                        if (myPet.isDead()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently dead", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else if (myPet.isSleeping()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently sleeping", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            myPet.setScore(myPet.getScore() + 1);
                            System.out.println("Opening Inventory to give gift..");
                            Inventory inventoryWindow = new Inventory(myPet, "Gift");
                            inventoryWindow.setVisible(true);
                        }

                        // putting pet to sleep logic
                    } else if (action.equals("Put Pet to Sleep")) {
                        // sleep only if we can
                        if (myPet.isDead()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently dead", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else if (myPet.isAngry()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently angry", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            myPet.setScore(myPet.getScore() + 1);
                            System.out.println("Pet going to sleep");
                            myPet.setSleeping(true);
                            updatePetImage(myPet);
                            sleepTimer.start();
                            JOptionPane.showMessageDialog(null, "Your pet has been put to sleep!", "Pet to Sleep",
                                    JOptionPane.INFORMATION_MESSAGE);
                        }

                        // Take to the vet logic
                    } else if (action.equals("Take to the Vet")) {
                        if (myPet.isDead()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently dead", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else if (myPet.isSleeping()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently sleeping", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else if (myPet.isAngry()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently angry", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            myPet.setScore(myPet.getScore() + 1);
                            myPet.visitVet();
                            JOptionPane.showMessageDialog(null, "Your pet has been taken to the vet!", "Vet Visit",
                                    JOptionPane.INFORMATION_MESSAGE);

                        }

                        // play logic
                    } else if (action.equals("Play")) {
                        if (myPet.isDead()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently dead", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else if (myPet.isSleeping()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently sleeping", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else if (myPet.isAngry()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently angry", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            myPet.setScore(myPet.getScore() + 1);
                            myPet.play();
                            JOptionPane.showMessageDialog(null, "You played with your pet!", "Play With Pet",
                                    JOptionPane.INFORMATION_MESSAGE);
                        }

                        // Exercise logic
                    } else if (action.equals("Exercise")) {
                        if (myPet.isDead()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently dead", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else if (myPet.isSleeping()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently sleeping", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else if (myPet.isAngry()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently angry", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            myPet.setScore(myPet.getScore() + 1);
                            myPet.exercise();
                            JOptionPane.showMessageDialog(null, "Your pet has got some exercise!", "Exercise Pet",
                                    JOptionPane.INFORMATION_MESSAGE);
                        }

                        // special attribute logic
                    } else if (action.equals("Increase Special Attribute")) {
                        if (myPet.isDead()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently dead", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else if (myPet.isSleeping()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently sleeping", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else if (myPet.isAngry()) {
                            JOptionPane.showMessageDialog(null, "Your pet is currently angry", "Error",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            System.out.println("Opening Inventory to increase special attribute..");
                            myPet.setScore(myPet.getScore() + 1);
                            // depending on special attribute of the pet we will open that inventory
                            if (myPet instanceof Pet1) {
                                Inventory inventoryWindow = new Inventory(myPet, "Med");
                                inventoryWindow.setVisible(true);
                            } else if (myPet instanceof Pet2) {
                                Inventory inventoryWindow = new Inventory(myPet, "Insulin");
                                inventoryWindow.setVisible(true);
                            } else {
                                Inventory inventoryWindow = new Inventory(myPet, "Melatonin");
                                inventoryWindow.setVisible(true);
                            }
                        }
                    }
                }
            });

            // after adding functionality to action buttons add key shortcuts
            String key = getKeyForAction(action);
            button.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(key), action + "Action");
            button.getActionMap().put(action + "Action", new AbstractAction() {
                public void actionPerformed(ActionEvent e) {
                    button.doClick();
                }
            });
            mainPanel.add(button);
            yPos += 70;
        }

        // adding stat decay logic so pet loses stats overtime
        Timer petStatDecay = new Timer(20000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // every 60 seconds the pet will lose these stats
                myPet.setFullness(Math.max(0, myPet.getFullness() - 5));
                myPet.setSleep(Math.max(0, myPet.getSleep() - 3));
                myPet.setHappiness(Math.max(0, myPet.getHappiness() - 2));
                myPet.setSpecialStat(Math.max(0, myPet.getSpecialStat() - 1));
            }
        });
        petStatDecay.start(); // start stat decay

        // adding update state so the pet's state is always accurate as well as its UI
        // bars
        Timer updateState = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // update the bars and the state of the pet every second to make sure it is
                // updated
                healthBar.setValue(myPet.getHealth());
                hungerBar.setValue(myPet.getFullness());
                sleepBar.setValue(myPet.getSleep());
                happinessBar.setValue(myPet.getHappiness());
                specialBar.setValue(myPet.getSpecialStat());
                updatePetImage(myPet);

                // check if the pet is dead and the game is not already over
                if (myPet.isDead() && !isGameOver) {
                    isGameOver = true;
                    JOptionPane.showMessageDialog(null, "Your pet has died!", "Game Over", JOptionPane.ERROR_MESSAGE);
                    dispose();
                    new MainMenu();
                } else if (!myPet.isDead()) {
                    // If the pet is not dead, make sure the game is not over
                    isGameOver = false;
                }

                if (myPet.isSleeping()) {
                    sleepTimer.start();
                }
            }
        });
        updateState.start(); // start checking for state of pet

        Timer pet25Checker = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // every second the checks are made
                if (myPet.getFullness() < 25) {
                    hungerBar.setForeground(Color.RED);
                    hungerBar.setBackground(Color.WHITE);
                } else {
                    hungerBar.setForeground(Color.PINK);
                    hungerBar.setBackground(Color.WHITE);
                }

                if (myPet.getHealth() < 25) {
                    healthBar.setForeground(Color.RED);
                    healthBar.setBackground(Color.WHITE);
                } else {
                    healthBar.setForeground(Color.GREEN);
                    healthBar.setBackground(Color.WHITE);
                }

                if (myPet.getHappiness() < 25) {
                    happinessBar.setForeground(Color.RED);
                    happinessBar.setBackground(Color.WHITE);
                } else {
                    happinessBar.setForeground(Color.YELLOW);
                    happinessBar.setBackground(Color.WHITE);
                }

                if (myPet.getSleep() < 25) {
                    sleepBar.setForeground(Color.RED);
                    sleepBar.setBackground(Color.WHITE);
                } else {
                    sleepBar.setForeground(Color.BLUE);
                    sleepBar.setBackground(Color.WHITE);
                }

                if (myPet.getSpecialStat() < 25) {
                    specialBar.setForeground(Color.RED);
                    specialBar.setBackground(Color.WHITE);
                } else {
                    specialBar.setForeground(Color.ORANGE);
                    specialBar.setBackground(Color.WHITE);
                }
            }
        });
        pet25Checker.start(); // start checker

        JLabel scoreLabel = new JLabel("Score: " + myPet.getScore());
        scoreLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        scoreLabel.setBounds(70, 220, 100, 60);
        mainPanel.add(scoreLabel);

        Timer updateScore = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // update the score every second
                int scoreTotal = myPet.getScore();
                scoreLabel.setText("Score: " + scoreTotal);
            }
        });
        updateScore.start();

        JButton returnButton = new JButton("Return to Main Menu");
        returnButton.setBounds(880, 720, 300, 60);
        returnButton.setBackground(Color.GREEN);
        returnButton.setForeground(Color.BLACK);
        returnButton.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(returnButton);

        JButton saveButton = new JButton("Save Game");
        saveButton.setBounds(880, 790, 300, 60);
        saveButton.setBackground(Color.GREEN);
        saveButton.setForeground(Color.BLACK);
        saveButton.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(saveButton);

        // save button
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new SavesScreen(myPet);
            }
        });

        // return button
        returnButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new MainMenu(0);
            }
        });

        this.add(mainPanel);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
        this.add(mainPanel);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    // method to update pet icon and state
    public void updatePetImage(Pet myPet) {
        myPet.updateState();
        if (myPet.isDead()) {
            petSpriteLabel
                    .setIcon(myPet.getType() == 1 ? redPetDead : (myPet.getType() == 2 ? bluePetDead : pinkPetDead));
        } else if (myPet.isSleeping()) {
            petSpriteLabel.setIcon(myPet.getType() == 1 ? redPetSleeping
                    : (myPet.getType() == 2 ? bluePetSleeping : pinkPetSleeping));
        } else if (myPet.isAngry()) {
            petSpriteLabel
                    .setIcon(myPet.getType() == 1 ? redPetAngry : (myPet.getType() == 2 ? bluePetAngry : pinkPetAngry));
        } else if (myPet.isHungry()) {
            petSpriteLabel.setIcon(myPet.getType() == 1 ? redPetHungry
                    : (myPet.getType() == 2 ? bluePetHungry : pinkPetHungry));
        } else {
            // Normal state
            petSpriteLabel.setIcon(myPet.getType() == 1 ? redPetNormal
                    : (myPet.getType() == 2 ? bluePetNormal : pinkPetNormal));
        }
    }

    // logic for adding key shortcut functionality depending on button command
    private String getKeyForAction(String action) {
        switch (action) {
            case "Feed Pet":
                return "F";
            case "Give Gift":
                return "G";
            case "Put Pet to Sleep":
                return "S";
            case "Take to the Vet":
                return "V";
            case "Play":
                return "P";
            case "Exercise":
                return "E";
            case "Increase Special Attribute":
                return "I";
            default:
                return "";
        }
    }

    public static ImageIcon changeIconSize(ImageIcon icon, int width, int height) {
        Image img = icon.getImage();
        Image resizedImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(resizedImg);
    }

    public static void main(String[] args) {
        new gameScreen("src/csvFiles/stats1.csv");
    }
}
