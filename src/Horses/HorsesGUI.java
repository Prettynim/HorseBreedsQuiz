package Horses;

import java.awt.HeadlessException;
import java.awt.Image;
import java.awt.Toolkit;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.StringTokenizer;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Class         HorsesGUI.java
 * Description   Main GUI class for the Horse Breeds Quiz. Manages the horse
 *               database and quiz logic.
 * Project       Horse Breeds Quiz
 * Platform      jdk 25; NetBeans IDE 28; PC Windows 11
 * Course        CS 142--Project 2, Winter 2026, Edmonds College
 * @author       <!>Young Min Kim<!>
 * Date          2/11/2026
 * History Log   2/11/2026 (Refactored from Footballers project)
 * @see          javax.swing.JFrame
 *</pre>
 ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public final class HorsesGUI extends javax.swing.JFrame 
{
    private String fileName = "src/Horses/data/Horse1.txt";
    private int count = 0; 
    private final ArrayList<Horse> horses = new ArrayList<>();
    private final ArrayList<Boolean> horsesUsed = new ArrayList<>();
    private int currentIndex = 0; 
    private int countCorrect = 0; 
    private int numberOfHorses = 0;
    private int numberOfQuestions = 0;
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor  HorsesGUI()
     * Description  Initializes components, loads initial horse data, and sets
     *              initial button states.
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public HorsesGUI() 
    {
        initComponents();
        this.setIconImage(Toolkit.getDefaultToolkit().
                getImage("src/Horses/img/Main_Small.jpg"));
        setLocationRelativeTo(null);
        
        // Load the external database and reset session variables
        readHorsesFromFile(fileName);
        resetQuiz();
    }
        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       readHorsesFromFile
     * Description  Reads horse data from text file.
     * @param       file String 
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void readHorsesFromFile(String file) 
    {
        horses.clear();
        try (Scanner input = new Scanner(new File(file))) 
        {
            while (input.hasNextLine()) 
            {
                String line = input.nextLine().trim();
                if (line.isEmpty()) continue;

                StringTokenizer st = new StringTokenizer(line, "|");
                if (st.countTokens() == 6) 
                {
                    try {
                        Horse tempHorse = new Horse();
                        tempHorse.setBreed(st.nextToken().trim());
                        tempHorse.setAge(Integer.parseInt(st.nextToken().trim()));
                        tempHorse.setWeight(Double.parseDouble(st.nextToken().trim()));
                        tempHorse.setRacing(Boolean.parseBoolean(st.nextToken().trim()));
                        tempHorse.setDescription(st.nextToken().trim());
                        
                        st.nextToken(); 
                        
                        horses.add(tempHorse);
                    } catch (NumberFormatException nfe) {
                        System.out.println("Line parsing failure: " + line);
                    }
                }
            }
            selectionSort(horses);
            numberOfHorses = horses.size();
            fillComboBox(); 
        } 
        catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Database file not found: " + file);
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        enableDatabaseMenu
     * Description   Helper method to toggle the Database Operations menu items.
     * @param        enable boolean
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * histroy log   2/13/2026
     * </pre>     
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void enableDatabaseMenu(boolean enable) 
    {
        // Set state for all core database management components
        addJMenuItem.setEnabled(enable);
        editJMenuItem.setEnabled(enable);
        deleteJMenuItem.setEnabled(enable);
        searchJMenuItem.setEnabled(enable);
        detailsJMenuItem.setEnabled(enable);
        printdetailsJMenuItem.setEnabled(enable);
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       fillComboBox
     * Description  Populates the JComboBox with only the names of the horses.
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * Histroy log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void fillComboBox() 
    {
        horsesJComboBox.removeAllItems();
        for (Horse h : horses) 
        {
            horsesJComboBox.addItem(h.getBreed());
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       resetQuiz
     * Description  Resets all quiz counters and synchronization variables to 
     *              return the application to its initial state.
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * Histroy log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void resetQuiz() 
    {
        // Reset counters and synchronization variables
        count = 0;
        countCorrect = 0;
        
        // Clear and rebuild the tracking list to match current database size
        numberOfHorses = horses.size();
        horsesUsed.clear();
        for (int i = 0; i < numberOfHorses; i++) 
        {
            horsesUsed.add(false);
        }
        
        // Restore input fields and display labels
        resultsJLabel.setText("");
        numberJFormattedTextField.setText("");
        numberJFormattedTextField.setEditable(true);
        numberJFormattedTextField.setEnabled(true);
        
        // Configure button states for initial non-playing mode 
        submitJButton.setEnabled(false);
        nextJButton.setEnabled(false);
        playAgainJButton.setEnabled(false);
        
        // Reset the main display to the default splash image
        horseJLabel.setIcon(new ImageIcon("src/Horses/img/Main.jpg"));
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       getUniqueRandomNumber
     * Description  Generates a random index that hasn't been used yet 
     * @return      int 
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * Histroy log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private int getUniqueRandomNumber() 
    {
        Random generator = new Random();
        int randomNumber = 0;
        
        // Iterate until an unused horse index is identified
        do 
        {
            randomNumber = generator.nextInt(horses.size());
        } 
        while (horsesUsed.get(randomNumber)); 

        // Update tracking list for chosen index
        horsesUsed.set(randomNumber, true);
        return randomNumber;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       displayHorse()
     * Description  Generates a unique random index and calls the overloaded 
     *              displayHorse(int index) method to update the UI. 
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * Histroy log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void displayHorse() 
    {
        // Select an unused horse index for the current quiz round
        currentIndex = getUniqueRandomNumber();
        displayHorse(currentIndex);
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       displayHorse (Overloaded)
     * Description  Updates the GUI with the horse data and image at the 
     *              specified index. 
     * @param       index int 
     * @author      <!>Young Min Kim<!>
     * Date         2/13/2026
     * Histroy log  2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void displayHorse(int index) 
    {
        if (index >= 0 && index < horses.size()) 
        {
            Horse tempHorse = horses.get(index);
            
            String breedImage = tempHorse.getBreed() + ".jpg";
            java.net.URL imgURL = getClass().getResource("/Horses/img/" + breedImage);
            
            if (imgURL == null) 
            {
                imgURL = getClass().getResource("/Horses/img/default.jpg");
            }
            
            if (imgURL != null) 
            {
                ImageIcon icon = new ImageIcon(imgURL);
                Image img = icon.getImage();
                
                Image scaledImg = img.getScaledInstance(horseJLabel.getWidth(), 
                                                       horseJLabel.getHeight(), 
                                                       Image.SCALE_SMOOTH);
                horseJLabel.setIcon(new ImageIcon(scaledImg));
            }
            
            resultsJLabel.setText("Selected Breed: " + tempHorse.getBreed());
            resultsJLabel.setForeground(java.awt.Color.BLACK);
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       selectionSort
     * Description  Sorts the ArrayList of Horse objects alphabetically by 
     *              name (breed) using the selection sort algorithm.
     *              This ensures the JComboBox and ArrayList indices match.
     * @param       list ArrayList<Horse>
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void selectionSort(ArrayList<Horse> list) 
    {
        for (int i = 0; i < list.size() - 1; i++) 
        {
            // Find minimal alphabetical index in unsorted partition
            int minIndex = findMinimumBreedIndex(list, i);
            
            // Swap discovered minimum with the current partition start
            swap(list, i, minIndex);
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       findMinimumBreedIndex
     * Description  Finds the index of the horse with the first alphabetical 
     *              name starting from a specific point.
     * @param       list ArrayList<Horse>
     * @param       startIndex int
     * @return      int index of the minimum value
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public int findMinimumBreedIndex(ArrayList<Horse> list, int startIndex) 
    {
        int minIndex = startIndex;
        for (int j = startIndex + 1; j < list.size(); j++) 
        {
            // Vertical Alignment check
            if (list.get(j).getBreed().compareToIgnoreCase(list.get(minIndex).getBreed()) < 0) 
            {
                minIndex = j;
            }
        }
        return minIndex;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       swap
     * Description  Swaps two Horse objects in the ArrayList.
     * @param       list ArrayList<Horse>
     * @param       i int first index
     * @param       j int second index
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void swap(ArrayList<Horse> list, int i, int j) 
    {
        Horse temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       horseExists
     * Description  Determines if the horse breed passed in the parameter 
     *              already exists in the database using binary search. 
     * @param       newHorse Horse 
     * @return      boolean true if horse exists, false otherwise.
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>     
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public boolean horseExists(Horse newHorse) 
    {
        // Ensure the list is sorted for binary search compatibility
        selectionSort(horses); 
        
        String[] names = new String[horses.size()];
        for (int i = 0; i < horses.size(); i++) 
        {
            names[i] = horses.get(i).getBreed();
        } 
        
        return binarySearch(names, newHorse.getBreed()) >= 0;
    }
    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        menubuttonGroup = new javax.swing.ButtonGroup();
        titleJPanel = new javax.swing.JPanel();
        logoJLabel = new javax.swing.JLabel();
        titleJLabel = new javax.swing.JLabel();
        questionsJLabel = new javax.swing.JLabel();
        numberJFormattedTextField = new javax.swing.JFormattedTextField();
        displayJPanel = new javax.swing.JPanel();
        horseJLabel = new javax.swing.JLabel();
        selectJLabel = new javax.swing.JLabel();
        horsesJComboBox = new javax.swing.JComboBox<>();
        resultsJLabel = new javax.swing.JLabel();
        submitJButton = new javax.swing.JButton();
        nextJButton = new javax.swing.JButton();
        playAgainJButton = new javax.swing.JButton();
        horsesJMenuBar = new javax.swing.JMenuBar();
        fileJMenu = new javax.swing.JMenu();
        newJMenuItem = new javax.swing.JMenuItem();
        clearJMenuItem = new javax.swing.JMenuItem();
        printformJMenuItem = new javax.swing.JMenuItem();
        printdetailsJMenuItem = new javax.swing.JMenuItem();
        fileJSeparator = new javax.swing.JPopupMenu.Separator();
        exitJMenuItem = new javax.swing.JMenuItem();
        actionJMenu = new javax.swing.JMenu();
        addJMenuItem = new javax.swing.JMenuItem();
        editJMenuItem = new javax.swing.JMenuItem();
        deleteJMenuItem = new javax.swing.JMenuItem();
        searchJMenuItem = new javax.swing.JMenuItem();
        detailsJMenuItem = new javax.swing.JMenuItem();
        helpJMenu = new javax.swing.JMenu();
        aboutJMenuItem = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Horse Breeds Quiz");
        setIconImages(null);
        setResizable(false);

        logoJLabel.setFont(new java.awt.Font("Tahoma", 2, 24)); // NOI18N
        logoJLabel.setForeground(new java.awt.Color(51, 0, 0));
        logoJLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Horses/img/Main_Small.jpg"))); // NOI18N

        titleJLabel.setFont(new java.awt.Font("Tempus Sans ITC", 2, 36)); // NOI18N
        titleJLabel.setForeground(new java.awt.Color(0, 153, 153));
        titleJLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleJLabel.setText("Horse Breeds Quiz");
        titleJLabel.setToolTipText("Horse Breeds Quiz");

        questionsJLabel.setFont(new java.awt.Font("맑은 고딕", 0, 24)); // NOI18N
        questionsJLabel.setText("Questions:");

        numberJFormattedTextField.setToolTipText("Enter the number of questions to start the quiz (1 to 10+).");
        numberJFormattedTextField.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                numberJFormattedTextFieldActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout titleJPanelLayout = new javax.swing.GroupLayout(titleJPanel);
        titleJPanel.setLayout(titleJPanelLayout);
        titleJPanelLayout.setHorizontalGroup(
            titleJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(titleJPanelLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(logoJLabel)
                .addGap(18, 18, 18)
                .addComponent(titleJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 222, Short.MAX_VALUE)
                .addComponent(questionsJLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(numberJFormattedTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );
        titleJPanelLayout.setVerticalGroup(
            titleJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(logoJLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, titleJPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleJLabel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, titleJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(numberJFormattedTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(questionsJLabel))
        );

        titleJLabel.getAccessibleContext().setAccessibleDescription("");

        getContentPane().add(titleJPanel, java.awt.BorderLayout.NORTH);

        horseJLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        horseJLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Horses/img/Main.jpg"))); // NOI18N

        selectJLabel.setFont(new java.awt.Font("맑은 고딕", 1, 18)); // NOI18N
        selectJLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        selectJLabel.setText("Select Horse Breed:");
        selectJLabel.setPreferredSize(null);

        horsesJComboBox.setToolTipText("Select the horse breed that matches the displayed image.");
        horsesJComboBox.setPreferredSize(null);
        horsesJComboBox.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                horsesJComboBoxActionPerformed(evt);
            }
        });

        resultsJLabel.setFont(new java.awt.Font("맑은 고딕", 1, 18)); // NOI18N
        resultsJLabel.setPreferredSize(null);

        submitJButton.setFont(new java.awt.Font("맑은 고딕", 1, 18)); // NOI18N
        submitJButton.setText("Submit");
        submitJButton.setToolTipText("Click to submit your answer and check if it's correct.");
        submitJButton.setPreferredSize(null);
        submitJButton.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                submitJButtonActionPerformed(evt);
            }
        });

        nextJButton.setFont(new java.awt.Font("맑은 고딕", 1, 18)); // NOI18N
        nextJButton.setText("Next Horse");
        nextJButton.setToolTipText("Click to display the next random horse image.");
        nextJButton.setPreferredSize(null);
        nextJButton.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                nextJButtonActionPerformed(evt);
            }
        });

        playAgainJButton.setFont(new java.awt.Font("맑은 고딕", 1, 18)); // NOI18N
        playAgainJButton.setText("Play Again");
        playAgainJButton.setToolTipText("Reset the quiz and scores to start a new session.");
        playAgainJButton.setPreferredSize(null);
        playAgainJButton.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                playAgainJButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout displayJPanelLayout = new javax.swing.GroupLayout(displayJPanel);
        displayJPanel.setLayout(displayJPanelLayout);
        displayJPanelLayout.setHorizontalGroup(
            displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(displayJPanelLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(horseJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, displayJPanelLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(resultsJLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(nextJButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(playAgainJButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(selectJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(horsesJComboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(submitJButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(22, 22, 22))
        );
        displayJPanelLayout.setVerticalGroup(
            displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(displayJPanelLayout.createSequentialGroup()
                .addComponent(selectJLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(15, 15, 15)
                .addComponent(horsesJComboBox, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(15, 15, 15)
                .addComponent(resultsJLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(15, 15, 15)
                .addComponent(submitJButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(15, 15, 15)
                .addComponent(nextJButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(15, 15, 15)
                .addComponent(playAgainJButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(24, 24, 24))
            .addGroup(displayJPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(horseJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 430, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(displayJPanel, java.awt.BorderLayout.LINE_START);

        fileJMenu.setMnemonic('F');
        fileJMenu.setText("File");

        newJMenuItem.setMnemonic('N');
        newJMenuItem.setText("New");
        newJMenuItem.setToolTipText("Load new Horse database");
        newJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                newJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(newJMenuItem);

        clearJMenuItem.setMnemonic('C');
        clearJMenuItem.setText("Clear");
        clearJMenuItem.setToolTipText("Reset the quiz and start a new session ");
        clearJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                clearJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(clearJMenuItem);

        printformJMenuItem.setMnemonic('P');
        printformJMenuItem.setText("Print form");
        printformJMenuItem.setToolTipText("Print form as GUI");
        printformJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                printformJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(printformJMenuItem);

        printdetailsJMenuItem.setMnemonic('P');
        printdetailsJMenuItem.setText("Print Horse Details");
        printdetailsJMenuItem.setToolTipText("Print Horse Details");
        printdetailsJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                printdetailsJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(printdetailsJMenuItem);
        fileJMenu.add(fileJSeparator);

        exitJMenuItem.setMnemonic('x');
        exitJMenuItem.setText("Exit");
        exitJMenuItem.setToolTipText("Exit");
        exitJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                exitJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(exitJMenuItem);

        horsesJMenuBar.add(fileJMenu);

        actionJMenu.setMnemonic('D');
        actionJMenu.setText("DataBase Operations");

        addJMenuItem.setMnemonic('A');
        addJMenuItem.setText("Add ");
        addJMenuItem.setToolTipText("Add ");
        addJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                addJMenuItemActionPerformed(evt);
            }
        });
        actionJMenu.add(addJMenuItem);

        editJMenuItem.setMnemonic('E');
        editJMenuItem.setText("Edit ");
        editJMenuItem.setToolTipText("Edit");
        editJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                editJMenuItemActionPerformed(evt);
            }
        });
        actionJMenu.add(editJMenuItem);

        deleteJMenuItem.setMnemonic('D');
        deleteJMenuItem.setText("Delete");
        deleteJMenuItem.setToolTipText("Delete");
        deleteJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                deleteJMenuItemActionPerformed(evt);
            }
        });
        actionJMenu.add(deleteJMenuItem);

        searchJMenuItem.setMnemonic('r');
        searchJMenuItem.setText("Search ");
        searchJMenuItem.setToolTipText("Search for horse (resets quiz)");
        searchJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                searchJMenuItemActionPerformed(evt);
            }
        });
        actionJMenu.add(searchJMenuItem);

        detailsJMenuItem.setMnemonic('t');
        detailsJMenuItem.setText("Horse Details");
        detailsJMenuItem.setToolTipText("Display information about the shown horse");
        detailsJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                detailsJMenuItemActionPerformed(evt);
            }
        });
        actionJMenu.add(detailsJMenuItem);

        horsesJMenuBar.add(actionJMenu);

        helpJMenu.setMnemonic('H');
        helpJMenu.setText("Help");

        aboutJMenuItem.setMnemonic('A');
        aboutJMenuItem.setText("About");
        aboutJMenuItem.setToolTipText("About");
        aboutJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                aboutJMenuItemActionPerformed(evt);
            }
        });
        helpJMenu.add(aboutJMenuItem);

        horsesJMenuBar.add(helpJMenu);

        setJMenuBar(horsesJMenuBar);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       clearAll
     * Description  Resets the quiz by clearing results, resetting counters, 
     *              and disabling quiz-related buttons. 
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void clearAll()
    {
        // Initialize quiz counters for a new session
        count = 0;
        countCorrect = 0;
        
        // Refresh the total horse count to sync with current database size
        numberOfHorses = horses.size();
        
        // Reset display labels and input fields
        resultsJLabel.setText("");
        numberJFormattedTextField.setText("");
        numberJFormattedTextField.setEditable(true);
        numberJFormattedTextField.setEnabled(true);
        
        // Disable game controls per initial state requirements 
        submitJButton.setEnabled(false);
        nextJButton.setEnabled(false);
        playAgainJButton.setEnabled(false);
        
        // Reset the main display image to the default splash image
        horseJLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Horses/img/Main.jpg")));
        
        // Clear and rebuild tracking list to match the current list size
        horsesUsed.clear();
        for (int i = 0; i < numberOfHorses; i++) 
        {
            horsesUsed.add(false);
        }
        
        // Return focus to the question entry field for user convenience
        numberJFormattedTextField.requestFocus();
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       newJMenuItemActionPerformed
     * Description  Displays JFileChooser to load a new Horse database text file.
     *              Resets the quiz state and score upon successful loading.
     * @param       evt java.awt.event.ActionEvent
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void newJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_newJMenuItemActionPerformed
    {//GEN-HEADEREND:event_newJMenuItemActionPerformed
        // Configure JFileChooser to focus on local data directory
        JFileChooser chooser = new JFileChooser("src/Horses/data");
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Txt Files", "txt");
        chooser.setFileFilter(filter);
        
        int choice = chooser.showOpenDialog(null);
        if (choice == JFileChooser.APPROVE_OPTION) 
        {
            // Flush existing data buffers
            horses.clear();
            horsesUsed.clear();
            
            // Capture chosen path and reload database
            File chosenFile = chooser.getSelectedFile();
            fileName = chosenFile.getPath();
            readHorsesFromFile(fileName); 
            
            // Maintain alphabetical order for searching
            selectionSort(horses);
            
            // Refresh UI components and reset session state
            fillComboBox();
            resetQuiz(); 
            
            JOptionPane.showMessageDialog(this, "New database loaded successfully: " + 
                    chosenFile.getName(), "Database Loaded", JOptionPane.INFORMATION_MESSAGE);
        }
}//GEN-LAST:event_newJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       printformJMenuItemActionPerformed
     * Description  Event handler for printformJMenuItem to print the current 
     *              GUI form as an image. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     * @see         Horses.PrintUtilities
     *</pre>     
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void printformJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_printformJMenuItemActionPerformed
    {//GEN-HEADEREND:event_printformJMenuItemActionPerformed
        // Use the PrintUtilities class to print the current JFrame
        PrintUtilities.printComponent(this);
}//GEN-LAST:event_printformJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       exitJMenuItemActionPerformed
     * Description  Event handler for the exit menu item. It calls the 
     *              exitJButtonActionPerformed method to terminate the application.
     * @param       evt java.awt.event.ActionEvent
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void exitJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_exitJMenuItemActionPerformed
    {//GEN-HEADEREND:event_exitJMenuItemActionPerformed
        System.exit(0);
}//GEN-LAST:event_exitJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       addJMenuItemActionPerformed
     * Description  Opens the AddHorse dialog. If a new horse is successfully 
     *              added and is not a duplicate, it is added to the database 
     *              and saved.
     * @param       evt java.awt.event.ActionEvent 
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     * </pre>     
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void addJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_addJMenuItemActionPerformed
    {//GEN-HEADEREND:event_addJMenuItemActionPerformed
        AddHorse addHorse = new AddHorse(this, true); // Create modal dialog
        addHorse.setVisible(true);

        Horse newHorse = addHorse.getHorse(); // Retrieve the new horse object

        if (newHorse != null) 
        {
            // Ensure the list is sorted for binary search
            selectionSort(horses); 

            // Create a temporary array of breed names for binary search
            String[] breedNames = new String[horses.size()];
            for (int i = 0; i < horses.size(); i++) {
                breedNames[i] = horses.get(i).getBreed();
            }
            
            // Perform binary search for duplicates
            if (binarySearch(breedNames, newHorse.getBreed()) == -1) 
            {
                horses.add(newHorse); // Add if not a duplicate
                saveHorses(fileName);
                readHorsesFromFile(fileName); // Reload and refresh GUI 
            } 
            else 
            {
                // Duplicate found, inform the user
                getToolkit().beep(); // Audible alert
                JOptionPane.showMessageDialog(this, 
                    "Error: A horse with the breed '" + newHorse.getBreed() + "' already exists.", 
                    "Duplicate Breed", JOptionPane.WARNING_MESSAGE);
            }
        }
}//GEN-LAST:event_addJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       deleteJMenuItemActionPerformed
     * Description  Event handler for deleting the selected horse. It removes the 
     *              horse from the ArrayList, updates the JComboBox, and saves 
     *              the changes to the text file after user confirmation.
     * @param       evt java.awt.event.ActionEvent
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void deleteJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_deleteJMenuItemActionPerformed
    {//GEN-HEADEREND:event_deleteJMenuItemActionPerformed
        // Identify index from JComboBox selection
        int index = horsesJComboBox.getSelectedIndex();
        
        if (index != -1) 
        {   
            String name = horses.get(index).getBreed();
            
            // Require user confirmation before removal
            int result = JOptionPane.showConfirmDialog(this, 
                    "Are you sure you wish to delete " + name + "?", "Delete Horse",
                    JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
            if (result == JOptionPane.YES_OPTION) 
            {
                // Remove from primary collection and tracking list
                horses.remove(index);
                if (index < horsesUsed.size()) 
                {
                    horsesUsed.remove(index);
                }
                
                // Persist changes and reset UI display
                fillComboBox();
                saveHorses(fileName); 
                
                horseJLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Horses/img/Main.jpg")));
                
                JOptionPane.showMessageDialog(this, name + " deleted successfully.", 
                        "Delete Success", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        else 
        {
            JOptionPane.showMessageDialog(this, "Please select a horse to delete.",
                    "Selection Required", JOptionPane.WARNING_MESSAGE);
        }
}//GEN-LAST:event_deleteJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       editJMenuItemActionPerformed
     * Description  Event handler for the "Edit" menu item. It retrieves the 
     *              selected horse, invokes the EditHorse modal JDialog, and 
     *              updates the ArrayList and text file with the modified data.
     * @param       evt java.awt.event.ActionEvent
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>     
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void editJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_editJMenuItemActionPerformed
    {//GEN-HEADEREND:event_editJMenuItemActionPerformed
        try
        {
            int index = horsesJComboBox.getSelectedIndex();

            if (index != -1) 
            {
                // Pass a deep copy/clone to prevent accidental live edits
                Horse horseToEdit = new Horse(horses.get(index));

                EditHorse editForm = new EditHorse(this, true, horseToEdit);
                editForm.setVisible(true);

                // Extract modified result
                Horse editedHorse = editForm.getHorse();

                // Check if the user clicked 'Save'
                if (editedHorse != null)
                {
                    // Update the ArrayList at the current position
                    horses.set(index, editedHorse);

                    // Maintain alphabetical integrity 
                    selectionSort(horses);

                    // Persist the changes to Horse1.txt
                    saveHorses(fileName);                   

                    // Update the JComboBox UI
                    fillComboBox();

                    // Re-select the horse at its NEW alphabetical index
                    int newIndex = horses.indexOf(editedHorse);
                    horsesJComboBox.setSelectedIndex(newIndex); 

                    JOptionPane.showMessageDialog(this, editedHorse.getBreed() + " updated successfully.",
                            "Edit Success", JOptionPane.INFORMATION_MESSAGE);
                    
                    // Move focus back to a functional button
                    nextJButton.requestFocus();
                }
            }
            else 
            {
                getToolkit().beep();
                JOptionPane.showMessageDialog(this, "Please select a horse to edit.",
                        "Selection Required", JOptionPane.WARNING_MESSAGE);
            }
        }
        catch (HeadlessException ex)
        {
            JOptionPane.showMessageDialog(this, "Error updating horse: " + ex.getMessage(),
                    "Edit Error", JOptionPane.ERROR_MESSAGE);
        }
}//GEN-LAST:event_editJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       aboutJMenuItemActionPerformed
     * Description  Event handler for aboutJMenuItem to show the About form.
     *              The About form is a Utility JDialog providing detailed 
     *              information about the project. (Guideline 1.e, 2.a, #40)
     * @param       evt java.awt.event.ActionEvent
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>     
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void aboutJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_aboutJMenuItemActionPerformed
    {//GEN-HEADEREND:event_aboutJMenuItemActionPerformed
        // Display the About form as a non-modal Utility JDialog
        About aboutWindow = new About(this, false);
        aboutWindow.setVisible(true);
}//GEN-LAST:event_aboutJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       searchJMenuItemActionPerformed
     * Description  Event handler for the search menu item. Prompts the user 
     *              for a breed name and performs a linear search. If found, 
     *              the breed is selected in the horsesJComboBox. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>     
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void searchJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_searchJMenuItemActionPerformed
    {//GEN-HEADEREND:event_searchJMenuItemActionPerformed
        //Prompt user for input via JOptionPane with a custom title and icon.
        String searchName = JOptionPane.showInputDialog(this, 
                "Enter name of horse:", 
                "Search horse by name", 
                JOptionPane.QUESTION_MESSAGE);
        
        // Execute the search using the helper method if input is valid
        if (searchName != null && !searchName.trim().isEmpty()) 
        {
            searchHorse(searchName);
        }
    }//GEN-LAST:event_searchJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       searchHorse()
     * Description  Search for a horse breed by name. Sorts the list, 
     *              performs a search, and highlights the breed if found.
     * @param       horseName String
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>     
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void searchHorse(String horseName)
    {
        if ((horseName != null) && (horseName.trim().length() > 0))
        {
            selectionSort(horses);
            fillComboBox();
            
            // Generate a temporary array of lowercase names for the search algorithm
            String[] horseArray = new String[horses.size()];
            for (int i = 0; i < horseArray.length; i++)
            {
                horseArray[i] = horses.get(i).getBreed();
            }
            
            // Execute linear search with partial match support
            int index = linearSearch(horseArray, horseName);
            
            if (index < 0)
            {
                getToolkit().beep(); // Audible alert for missing records
                JOptionPane.showMessageDialog(this, "Horse breed '" + horseName +
                    "' not found.", "Search Result", JOptionPane.WARNING_MESSAGE);
            }
            else
            {
                horsesJComboBox.setSelectedIndex(index);
                JOptionPane.showMessageDialog(this, horses.get(index).getBreed() + 
                        " found and selected!", "Search Result", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       linearSearch()
     * Description  Search for a horse breed by name using the linear search 
     *              algorithm. Returns the index if found, or -1 if not found.
     * @param       horseArray String[] 
     * @param       horseName String 
     * @return      int 
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>     
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private int linearSearch(String[] horseArray, String horseName)
    {
        int index = -1;
        boolean found = false;
        
        // Loop through the array to identify a potential match
        for (int i = 0; i < horseArray.length && !found; i++)
        {
            // Execute case-insensitive check for partial string match
            if(horseArray[i].toLowerCase().contains(horseName.toLowerCase()))
            {
                index = i;
                found = true;
            }
        }
        return index;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        binarySearch
     * Description   Performs a binary search on a sorted String array to find 
     *               a target string. Returns the index if found, -1 otherwise.
     * @param        array String[] 
     * @param        key String 
     * @return       int 
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     * </pre>     
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private static int binarySearch(String[] horseArray, String horseName)
    {
        int low = 0;
        // Use horseArray.length instead of array.length
        int high = horseArray.length - 1;

        while (high >= low) 
        {
            int mid = (low + high) / 2;
            
            // Compare horseName with horseArray
            int cmp = horseName.compareToIgnoreCase(horseArray[mid]);

            if (cmp < 0) 
            {
                high = mid - 1;
            } 
            else if (cmp == 0) 
            {
                return mid;
            } 
            else 
            {
                low = mid + 1;
            }
        }
        return -1;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       findHorse()
     * Description  Search for a horse breed by name and return the Horse 
     *              object if found. 
     * @param       horseName String 
     * @return      Horse 
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>     
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Horse findHorse(String horseName)
    {
        int index = -1;
        
        // Ensure the ArrayList is sorted alphabetically 
        selectionSort(horses);
        
        // Linear search for the horse name using case-insensitive comparison
        for (int i = 0; i < horses.size(); i++)
        {
            if (horseName.equalsIgnoreCase(horses.get(i).getBreed()))
            {
                index = i;
                break;
            }
        }
        
        // If found, update the JComboBox selection and return the horse object
        if (index >= 0)
        {
            horsesJComboBox.setSelectedIndex(index);
            return horses.get(index);
        }
        else
        {
            return null; 
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       saveHorses
     * Description  Saves the current horses ArrayList back to the external 
     *              text file using a pipe (|) delimiter.
     * @param       file String 
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void saveHorses(String file)
    {
        try (PrintWriter output = new PrintWriter(new FileWriter(file, false))) 
        {
            for (int index = 0; index < horses.size(); index++) 
            {
                Horse tempHorse = horses.get(index);
                
                // Try to use the breed name for the image first
                String breedImage = tempHorse.getBreed() + ".jpg";
                
                // Check if that specific image actually exists in your img folder
                java.net.URL imgURL = getClass().getResource("/Horses/img/" + breedImage);
                
                // If it doesn't exist (like for a new entry), force it to default.jpg
                if (imgURL == null) 
                {
                    breedImage = "default.jpg";
                }

                // Construct the line with the verified image name
                StringBuilder line = new StringBuilder();
                line.append(tempHorse.getBreed()).append("|")
                    .append(tempHorse.getAge()).append("|")
                    .append(tempHorse.getWeight()).append("|")
                    .append(tempHorse.getRacing()).append("|")
                    .append(tempHorse.getDescription()).append("|")
                    .append(breedImage); 

                if (index == horses.size() - 1) 
                    output.print(line.toString());
                else 
                    output.println(line.toString());
            }
        } 
        catch (IOException ex) 
        {
            getToolkit().beep();
            JOptionPane.showMessageDialog(this, "Error saving the database.", 
                    "Save Error", JOptionPane.WARNING_MESSAGE);
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       clearJMenuItemActionPerformed
     * Description  Resets the entire quiz state, including scores, counters, 
     *              and the GUI display. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void clearJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearJMenuItemActionPerformed
        // Call the centralized clear method to reset variables and UI
        clearAll();
        
        // Provide visual feedback to the user via the status label
        resultsJLabel.setText("<html>Quiz Reset.<br>Enter number of questions to start.</html>");
        
        // Reset the main display image to the default splash image
        horseJLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Horses/img/Main.jpg")));
    }//GEN-LAST:event_clearJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        printdetailsJMenuItemActionPerformed
     * Description   Formats the selected horse's attributes into a professional 
     *               report using monospaced font and sends it to the system printer.
     * @param        evt java.awt.event.ActionEvent 
     * @author      <!>Young Min Kim<!>
     * Date          2/11/2026
     * History Log   2/11/2026
     * </pre>     
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void printdetailsJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_printdetailsJMenuItemActionPerformed
    {//GEN-HEADEREND:event_printdetailsJMenuItemActionPerformed
        int index = horsesJComboBox.getSelectedIndex();
        
        if (index >= 0 && index < horses.size()) 
        {
            javax.swing.JTextArea printArea = new javax.swing.JTextArea();
            Horse temp = horses.get(index);
            
            // Construct the report string
            StringBuilder sb = new StringBuilder();
            sb.append("                   HORSE BREED DETAILED REPORT\n");
            sb.append("                   ===========================\n\n");
            sb.append(String.format("%-15s: %s\n", "Breed Name", temp.getBreed()));
            sb.append(String.format("%-15s: %d years\n", "Average Age", temp.getAge()));
            sb.append(String.format("%-15s: %.1f lbs\n", "Max Weight", temp.getWeight()));
            sb.append(String.format("%-15s: %s\n\n", "Race Horse", temp.getRacing() ? "Yes" : "No"));
            
            sb.append("Description:\n");
            sb.append("--------------------------------------------------------------\n");
            sb.append(temp.getDescription()).append("\n");
            sb.append("--------------------------------------------------------------\n");
            sb.append("\nReport Generated: ").append(new java.util.Date());
            
            printArea.setText(sb.toString());
            printArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
            
            // Enable line wrapping so the full description prints
            printArea.setLineWrap(true);
            printArea.setWrapStyleWord(true);
            
            try 
            {
                // Use the print dialog to ensure settings are correct
                printArea.print(); 
            } 
            catch (java.awt.print.PrinterException ex) 
            {
                javax.swing.JOptionPane.showMessageDialog(this, "Print job failed: " + ex.getMessage(),
                        "Print Error", javax.swing.JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_printdetailsJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       detailsJMenuItemActionPerformed
     * Description  Event handler to display the HorseDetails JDialog for the 
     *              selected breed. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void detailsJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_detailsJMenuItemActionPerformed
    {//GEN-HEADEREND:event_detailsJMenuItemActionPerformed
        // Identify the index of the selected horse from the JComboBox
        int index = horsesJComboBox.getSelectedIndex();
        
        if (index >= 0 && index < horses.size()) 
        {
            // Retrieve the selected Horse object from the collection
            Horse selectedHorse = horses.get(index);
            
            // Initialize and display the modal Details dialog
            Details detailsDialog = new Details(this, true, selectedHorse);
            detailsDialog.setVisible(true);
        }
        else
        {
            // Prompt the user to make a selection if none is currently active
            JOptionPane.showMessageDialog(this, "Please select a horse breed first.", 
                    "Selection Required", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_detailsJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       horsesJComboBoxActionPerformed
     * Description  Event handler for horsesJComboBox. It retrieves the index 
     *              of the selected horse and updates the display or prepares 
     *              data for viewing/editing. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>     
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void horsesJComboBoxActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_horsesJComboBoxActionPerformed
    {//GEN-HEADEREND:event_horsesJComboBoxActionPerformed
        // Block manual image updates if the quiz is running and a question is active
        if (count > 0 && count <= numberOfQuestions && submitJButton.isEnabled()) 
        {
            return; 
        }

        // Identify the chosen breed index from the JComboBox
        int index = horsesJComboBox.getSelectedIndex();
        
        // Only update the display if a valid horse is selected outside of quiz mode
        if (index >= 0 && index < horses.size()) 
        {
            displayHorse(index); 
        }
    }//GEN-LAST:event_horsesJComboBoxActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       submitJButtonActionPerformed
     * Description  Event handler for the Submit button. It checks if the 
     *              selected horse matches the displayed image, updates the 
     *              score, and enables the Next button. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>     
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void submitJButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_submitJButtonActionPerformed
    {//GEN-HEADEREND:event_submitJButtonActionPerformed
        int selectedIndex = horsesJComboBox.getSelectedIndex();
        
        if (selectedIndex == currentIndex) 
        {
            countCorrect++;
            // Display score in dark green
            resultsJLabel.setText("Correct! " + countCorrect + "/" + count);
            resultsJLabel.setForeground(new java.awt.Color(0, 102, 0));
        } 
        else 
        {
            resultsJLabel.setText("Incorrect. It was the " + horses.get(currentIndex).getBreed());
            resultsJLabel.setForeground(java.awt.Color.RED);  
        }
        
        // Enable details only after answer is locked
        detailsJMenuItem.setEnabled(true);
        printdetailsJMenuItem.setEnabled(true);
        
        submitJButton.setEnabled(false);
        nextJButton.setEnabled(true);
        nextJButton.requestFocus(); 
        this.getRootPane().setDefaultButton(nextJButton);
    }//GEN-LAST:event_submitJButtonActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       nextJButtonActionPerformed
     * Description  Selects a unique random horse, updates the image display,
     *              and manages the question counter. Handles quiz termination.
     * @param       evt java.awt.event.ActionEvent
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void nextJButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_nextJButtonActionPerformed
    {//GEN-HEADEREND:event_nextJButtonActionPerformed
        if (count < numberOfQuestions) 
        {
            displayHorse(); // Shows the next image
            
            resultsJLabel.setText("Question " + (count + 1) + " of " + numberOfQuestions);
            resultsJLabel.setForeground(java.awt.Color.BLACK);
            
            submitJButton.setEnabled(true);
            nextJButton.setEnabled(false);
            count++; 
            
            submitJButton.requestFocus();
            this.getRootPane().setDefaultButton(submitJButton); 
        } 
        else 
        {
            double percent = (double)countCorrect / numberOfQuestions * 100;
            resultsJLabel.setText(String.format("Final Score: %d/%d (%.1f%%)", 
                    countCorrect, numberOfQuestions, percent));
            
            playAgainJButton.setEnabled(true);
            playAgainJButton.requestFocus();
            this.getRootPane().setDefaultButton(playAgainJButton);
        }
    }//GEN-LAST:event_nextJButtonActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       playAgainJButtonActionPerformed
     * Description  Resets the quiz session by calling clearAll to allow the 
     *              user to start over with new settings.
     * @param       evt java.awt.event.ActionEvent
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void playAgainJButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_playAgainJButtonActionPerformed
    {//GEN-HEADEREND:event_playAgainJButtonActionPerformed
        // Reset everything to the initial state
        clearAll();
    }//GEN-LAST:event_playAgainJButtonActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       numberJFormattedTextFieldActionPerformed()
     * Description  Validates the question count input against the total number 
     *              of horses and starts the quiz
     * @param       evt java.awt.event.ActionEvent 
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     * </pre>
     * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void numberJFormattedTextFieldActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_numberJFormattedTextFieldActionPerformed
    {//GEN-HEADEREND:event_numberJFormattedTextFieldActionPerformed
        try 
        {
            numberOfHorses = horses.size(); 
            String input = numberJFormattedTextField.getText().trim();
            
            if (!Validation.isInteger(input, 1, numberOfHorses)) 
            {
                throw new NumberFormatException();
            }
            
            numberOfQuestions = Integer.parseInt(input);
            
            // Disable components to start quiz
            numberJFormattedTextField.setEnabled(false);
            enableDatabaseMenu(false);
            
            submitJButton.setEnabled(true);
            nextJButtonActionPerformed(null); 
            submitJButton.requestFocus(); 
        } 
        catch (NumberFormatException e) 
        {
            getToolkit().beep();
            JOptionPane.showMessageDialog(this, 
                "Please enter a number between 1 and " + horses.size(), 
                "Input Error", JOptionPane.WARNING_MESSAGE);
            
            // Explicitly ensure the field is enabled and editable after an error
            numberJFormattedTextField.setEnabled(true);
            numberJFormattedTextField.setEditable(true);
            enableDatabaseMenu(true); // Allow DB ops again if quiz didn't start
            
            numberJFormattedTextField.selectAll();
            numberJFormattedTextField.requestFocus();
        }
    }//GEN-LAST:event_numberJFormattedTextFieldActionPerformed

   /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       main()
     * Description  Standard application entry point. Displays splash screen 
     *              for 3 seconds before launching primary GUI thread.
     * @param       args String[] 
     * @author      <!>Young Min Kim<!>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>     
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static void main(String args[])
    {      
        // show splash screen
        Splash mySplash = new Splash(3000);
        mySplash.showSplash();

        // Create and display the form //
        java.awt.EventQueue.invokeLater(() ->
        {
            new HorsesGUI().setVisible(true);
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem aboutJMenuItem;
    private javax.swing.JMenu actionJMenu;
    private javax.swing.JMenuItem addJMenuItem;
    private javax.swing.JMenuItem clearJMenuItem;
    private javax.swing.JMenuItem deleteJMenuItem;
    private javax.swing.JMenuItem detailsJMenuItem;
    private javax.swing.JPanel displayJPanel;
    private javax.swing.JMenuItem editJMenuItem;
    private javax.swing.JMenuItem exitJMenuItem;
    private javax.swing.JMenu fileJMenu;
    private javax.swing.JPopupMenu.Separator fileJSeparator;
    private javax.swing.JMenu helpJMenu;
    private javax.swing.JLabel horseJLabel;
    private javax.swing.JComboBox<String> horsesJComboBox;
    private javax.swing.JMenuBar horsesJMenuBar;
    private javax.swing.JLabel logoJLabel;
    private javax.swing.ButtonGroup menubuttonGroup;
    private javax.swing.JMenuItem newJMenuItem;
    private javax.swing.JButton nextJButton;
    private javax.swing.JFormattedTextField numberJFormattedTextField;
    private javax.swing.JButton playAgainJButton;
    private javax.swing.JMenuItem printdetailsJMenuItem;
    private javax.swing.JMenuItem printformJMenuItem;
    private javax.swing.JLabel questionsJLabel;
    private javax.swing.JLabel resultsJLabel;
    private javax.swing.JMenuItem searchJMenuItem;
    private javax.swing.JLabel selectJLabel;
    private javax.swing.JButton submitJButton;
    private javax.swing.JLabel titleJLabel;
    private javax.swing.JPanel titleJPanel;
    // End of variables declaration//GEN-END:variables
}