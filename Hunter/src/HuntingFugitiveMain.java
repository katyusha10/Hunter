import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HuntingFugitiveMain extends JFrame {
    private static final String gametitle = "Hunting Game";
    private static final int size = 3;
    private static final int[] boardsizes = {3, 5, 7};

    private static final Color lavender_background = new Color(245, 240, 255);  
    private static final Color purple_text = new Color(120, 80, 140);   

    private GameModel gameModel;
    private GameViewGUI gameView;
    private ManageTheGame gameController;

    /**
 * Creates the main game window with its menu and start screen,
 * configuring all window properties and displaying the main menu.
 */

    public HuntingFugitiveMain() {
        setTitle(gametitle);
        setResizable(false);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        getContentPane().setBackground(lavender_background);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                confirmAndExit();
            }
        });
        
       buildMenuSystem();
       switchGameView(false, 0);
       setLocationRelativeTo(null);
       setVisible(true);
    }

    /**
 * Creates the menu bar with new-game options and an exit button,
 * including board size choices (3×3, 5×5, 7×7).
 */

    private void buildMenuSystem() {
    JMenuBar menuBar = new JMenuBar();
    menuBar.setBackground(lavender_background);
    
    JMenu gameMenu = new JMenu("Game");
    gameMenu.setForeground(purple_text);
    gameMenu.setFont(new Font("Verdana", Font.BOLD, 13));

    for (int i = boardsizes.length - 1; i >= 0; i--) {
        int size = boardsizes[i];
        JMenuItem item = new JMenuItem(" New " + size + "x" + size + " (" + (size * 4) + " turns)");
        item.setForeground(purple_text);
        item.addActionListener(e -> switchGameView(true, size));
        gameMenu.add(item);
    }

    gameMenu.addSeparator();

                JMenuItem exitItem = new JMenuItem("Exit");
            exitItem.setForeground(purple_text);
            exitItem.addActionListener(e -> confirmAndExit());
            gameMenu.add(exitItem);

    menuBar.add(gameMenu);
    setJMenuBar(menuBar);
}

    /**
 * Shows an exit confirmation dialog and closes the application if confirmed.
 */

    private void confirmAndExit() {
        if (JOptionPane.showConfirmDialog(this, "Do you really want to leave?", 
            "Exit Confirmation", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
            System.exit(0);
    }

   /**
 * Switches between the start menu and the game view.
 * @param isGame true to show the game view, false for the start menu
 * @param boardSize the board size when starting a game
 */

    private void switchGameView(boolean isGame, int boardSize) {
        getContentPane().removeAll();
        
                    if (!isGame) {
                 add(new StartMenuPanel());
             } else {
                 gameModel = new GameModel(boardSize);
                 gameView = new GameViewGUI(gameModel);
                 gameController = new ManageTheGame(gameModel, gameView, this);
                 add(gameView);
             }
        
        pack();
        revalidate();
        repaint();
    }

/**
 * Inner class that builds the start menu screen,
 * showing the title, board-size options, and start/exit buttons.
 */

    private class StartMenuPanel extends JPanel {
        private final JRadioButton[] buttons;

        /**
         * Creates the start menu panel with all components.
         */
        StartMenuPanel() {
            setLayout(new BorderLayout());
            setBackground(lavender_background);

            JLabel title = new JLabel(gametitle, SwingConstants.CENTER);
            title.setFont(new Font("Georgia", Font.BOLD, 28));
            title.setForeground(purple_text);
            title.setBorder(BorderFactory.createEmptyBorder(18, 12, 10, 12));
            add(title, BorderLayout.NORTH);

            JPanel c = new JPanel();
            c.setOpaque(false);
            c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS));
            c.setBorder(BorderFactory.createEmptyBorder(10, 35, 10, 35));

            JLabel subtitle = new JLabel("Choose a board size, and help the fugitive escape!", SwingConstants.CENTER);
            subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
            subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            subtitle.setForeground(purple_text);
            subtitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 14, 0));
            c.add(subtitle);

            ButtonGroup g = new ButtonGroup();
            buttons = new JRadioButton[boardsizes.length];
            for (int i = 0; i < boardsizes.length; i++) {
                int size = boardsizes[i];
                buttons[i] = new JRadioButton(size + " by " + size + " board");
                buttons[i].setOpaque(false);
                buttons[i].setForeground(purple_text);
                buttons[i].setFont(new Font("Trebuchet MS", Font.PLAIN, 14));  // i added this for styling!
                buttons[i].setAlignmentX(Component.CENTER_ALIGNMENT);
                buttons[i].setSelected(size == HuntingFugitiveMain.size);
                g.add(buttons[i]);
                c.add(buttons[i]);
            }
             c.add(Box.createVerticalGlue());  
             add(c, BorderLayout.CENTER);

            JPanel buttons = new JPanel();
            buttons.setOpaque(false);
            buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));
            buttons.setBorder(BorderFactory.createEmptyBorder(10, 12, 18, 12));
              JButton startgame = new JButton("Start game");
                startgame.setAlignmentX(Component.CENTER_ALIGNMENT);
                startgame.setFont(new Font("Century Gothic", Font.BOLD, 15));
                startgame.setBackground(Color.WHITE);
                startgame.setForeground(purple_text);
                startgame.setBorder(BorderFactory.createLineBorder(purple_text, 3));  
                startgame.addActionListener(e -> switchGameView(true, getSelectedSizeOrDefault()));
            JButton exit = new JButton("Exit");
            exit.setAlignmentX(Component.CENTER_ALIGNMENT);
            exit.setFont(new Font("Tahoma", Font.PLAIN, 13));
            exit.setBackground(Color.WHITE);
            exit.setForeground(purple_text);
            exit.addActionListener(e -> confirmAndExit());

            buttons.add(startgame);
            buttons.add(Box.createRigidArea(new Dimension(0, 10)));
            buttons.add(exit);
            add(buttons, BorderLayout.SOUTH);
        }

        /**
 * Returns the board size selected by the radio buttons,
 * or the default size if none is selected.
 */

        private int getSelectedSizeOrDefault() {
            for (int i = 0; i < boardsizes.length; i++) {
                if (buttons[i].isSelected()) return boardsizes[i];
            }
            return size;
        }
    }

    /**
     * Main method to start the application.
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(HuntingFugitiveMain::new);
    }
}