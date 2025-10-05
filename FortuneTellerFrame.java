import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class FortuneTellerFrame extends javax.swing.JFrame
{
    JPanel mainPnl;
    JPanel iconPnl;
    JPanel displayPnl;
    JPanel controlPnl;

    JLabel fortuneLbl;
    JLabel iconLbl;
    ImageIcon tellerIcon;

    JScrollPane scroller;
    JTextArea fortuneDisplay;

    JButton fortuneBtn;
    JButton quitBtn;

    java.util.Random rnd = new java.util.Random();

    int curDex = -1;

    String[] fortunes = {"You will receive a gift in the next coming days!",
                         "The best days are ahead of you!",
                          "Your hard work is about to pay off",
                           "A fun adventure is coming your way",
                            "You will make a best friend",
                             "You will discover a hidden talent",
                              "The fortune you seek is in another cookie",
                               "Someone will make you smile today",
                                "Run!",
                                 "Look how far you've come",
                                  "Your lucky color is red",
                                   "Your hands will taste of orange in the near future"};

    public FortuneTellerFrame()
    {
        super("Fortune Teller");
        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());
        add(mainPnl);
        createIconPanel();
        createDisplayPanel();
        createControlPanel();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,600);
        setVisible(true);
    }

    private void createControlPanel()
    {
        controlPnl = new JPanel();
        mainPnl.add(controlPnl, BorderLayout.SOUTH);
        controlPnl.setLayout(new GridLayout(1,2));
        fortuneBtn = new JButton("Read my Fortune");
        quitBtn = new JButton("Quit");
        controlPnl.add(fortuneBtn);
        controlPnl.add(quitBtn);

        fortuneBtn.addActionListener(e ->
        {
            int newDex = -1;
            do {
                newDex = rnd.nextInt(fortunes.length);
            }while (newDex == curDex);

            fortuneDisplay.append(fortunes[newDex] + "\n");
            curDex = newDex;
        });
        quitBtn.addActionListener(e -> System.exit(0));
    }

    private void createDisplayPanel()
    {
        displayPnl = new JPanel();
        fortuneDisplay = new JTextArea(10, 30);
        fortuneDisplay.setEditable(false);
        scroller = new JScrollPane(fortuneDisplay);
        displayPnl.add(scroller);
        mainPnl.add(displayPnl, BorderLayout.CENTER);
    }

    private void createIconPanel()
    {
        iconPnl = new JPanel();
        tellerIcon = new ImageIcon("src/fortuneTeller.png");
        //iconLbl = new JLabel(tellerIcon);
        iconLbl = new JLabel("Fortune Teller", tellerIcon, JLabel.CENTER);
        iconLbl.setVerticalTextPosition(JLabel.BOTTOM);
        iconLbl.setHorizontalTextPosition(JLabel.CENTER);

        iconPnl.add(iconLbl);
        mainPnl.add(iconPnl, BorderLayout.NORTH);
    }
}
