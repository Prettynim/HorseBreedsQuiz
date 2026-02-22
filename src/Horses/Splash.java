package Horses;

import java.awt.*;
import javax.swing.*;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Class         Splash.java
 * Description   A splash screen with a progress bar for the Horse Breeds Quiz 
 *               application. Displays branding and copyright during startup.
 * Project       Horse Breeds Quiz
 * Platform      jdk 25; NetBeans IDE 28; PC Windows 11
 * Course        CS 142--Project 2, Edmonds College
 * @author       <!>Young Min Kim<!>
 * Date          2/16/2026      
 * History log   1/20/2026, 2/11/2026
 * </pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class Splash extends JWindow
{
    private final int duration;
    private JProgressBar loading = null; // Progress bar component
    private int progress;
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor  Splash() 
     * Description  Sets the splash visibility duration and initializes the 
     *              JProgressBar component with custom UI colors.
     * @param       dur int 
     * @author      <i>Young Min Kim</i>
     * Date         2/11/2026
     * History Log  2/11/2026  
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/  
    public Splash(int dur)
    {
        duration = dur;
        // Customize the progress bar appearance
        UIManager.put("ProgressBar.selectionForeground", Color.white);
        UIManager.put("ProgressBar.selectionBackground", Color.black);
        
        loading = new JProgressBar(0, 100);
        loading.setStringPainted(true);
        loading.setForeground(new Color(0, 102, 102));
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       showSplash()
     * Description  Displays the splash screen centered on the screen with 
     *              a theme image and a moving progress bar.
     * @author      <i>Young Min Kim</i>
     * Date         2/11/2026
     * History Log  2/11/2026  
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/  
    public void showSplash()
    {
        JPanel content = (JPanel)getContentPane();
        content.setBackground(Color.white);

        // Set the window's bounds, centering the window
        int width = 1024;
        int height = 1024;
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screen.width - width) / 2;
        int y = (screen.height - height) / 2;
        setBounds(x, y, width, height);

        // Build the splash screen components
        JLabel label = new JLabel(new ImageIcon(getClass().getResource
                ("/Horses/img/Splash.jpg")));
        JLabel copyrt = new JLabel("Copyright Young Min Kim, "
                + "2026, Horse Breeds Quiz", JLabel.CENTER);
        copyrt.setFont(new Font("Sans-Serif", Font.BOLD, 12));
        
        // Add components to layout
        content.add(label, BorderLayout.CENTER);
        
        // Create a bottom panel to hold copyright and progress bar
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(copyrt, BorderLayout.NORTH);
        southPanel.add(loading, BorderLayout.SOUTH);
        content.add(southPanel, BorderLayout.SOUTH);

        // Set a stylish border as seen in your reference code
        Color border = new Color(0, 153, 153);
        content.setBorder(BorderFactory.createLineBorder(border, 5));

        // Display the window
        setVisible(true);

        try 
        {
            // Start the progress bar animation
            incProgress(20);
            // Wait for the specified duration before closing
            Thread.sleep(duration);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        
        setVisible(false);
        dispose();
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       incProgress()
     * Description  Instantiates the ProgressThread inner class and starts the 
     *              thread to move the progress bar.
     * @param       amount int 
     * @author      <i>Young Min Kim</i>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void incProgress(int amount)
    {
        ProgressThread up = new ProgressThread(amount);
        up.thread.start();
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Class        ProgressThread
     * Description  Nested class that handles the background threading of 
     *              the progress bar increments for visual feedback.
     * @author      <i>Young Min Kim</i>
     * Date         2/11/2026
     * History Log  2/11/2026
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    class ProgressThread 
    {
        private int amount;
        /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
        *<pre>
        * Constructor  ProgressThread()
        * Description  Sets the amount value for the progress bar.
        * @param       amount int
        * @author      <i>Young Min Kim</i>
        * Date         2/11/2026
        * History Log  2/11/2026 
        *</pre>
        *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
        public ProgressThread(int amount)
        {
            this.amount = amount;
        }

        private Thread thread = new Thread(new Runnable()
        {
            @Override
            public void run()
            {
                progress = amount;
                // Increment the progress bar until it reaches 100%
                while (progress < 100) 
                {
                    progress++;
                    loading.setString(String.valueOf(progress + "%"));
                    try 
                    {
                        // Control the speed based on duration
                        Thread.sleep(duration / 100);
                    } 
                    catch (InterruptedException ex) 
                    {
                        // Silently catch interruption
                        Thread.currentThread().interrupt();
                    }
                    loading.setValue(progress);
                }
            }
        });
    }
}