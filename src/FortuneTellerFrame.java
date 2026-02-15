import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class FortuneTellerFrame extends JFrame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { JFrame frame = new FortuneTellerFrame();});
    }

    JPanel mainPanel;
    JPanel topPanel;
    JPanel middlePanel;
    JPanel bottomPanel;

    JLabel titleLabel;
    ImageIcon imageIcon;
    JTextArea fortuneOutputText;
    JScrollPane scroller;

    JButton fortuneButton;
    JButton quitButton;

    String[] fortunes =
            {
                    "A mysterious stranger will soon offer you a bite of their sandwich; take it.",
                    "Your socks are plotting an escape; check behind the dryer immediately.",
                    "You will soon discover that you have been holding your breath for no reason.",
                    "An unexpected pigeon will provide the clarity you seek.",
                    "The next song you hear will be the soundtrack to your trip to the grocery store.",
                    "Ignore all previous fortunes; this is the only one that actually knows what it's talking about.",
                    "You are destined to find a very cool rock within the next forty-eight hours.",
                    "Beware of refrigerators bearing gifts.",
                    "Your talent for identifying different types of pasta will finally be rewarded.",
                    "A nap is in your future, and it will be glorious.",
                    "The universe suggests you try wearing your shirt backward just to see what happens.",
                    "You will soon forget why you walked into this room."
            };
    ArrayList<String> fortuneList = new ArrayList<>(Arrays.asList(fortunes));
    int lastFortuneIndex;

    public FortuneTellerFrame() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        createTopPanel();
        mainPanel.add(topPanel, BorderLayout.NORTH);

        createMiddlePanel();
        mainPanel.add(middlePanel, BorderLayout.CENTER);

        createBottomPanel();
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        this.add(mainPanel);
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) (screen.width * .75);
        int height = (int) (screen.height * .9);
        this.setSize(width, height);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }
    private void createTopPanel() {
        titleLabel = new JLabel("Fortune Teller", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 36));
        imageIcon = new ImageIcon("src/FortuneImage.jpg");
        JLabel image = new JLabel(imageIcon);
        topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(image, BorderLayout.CENTER);
    }
    private void createMiddlePanel() {
        middlePanel = new JPanel();
        fortuneOutputText = new JTextArea(12, 50);
        fortuneOutputText.setFont(new Font("Serif", Font.ITALIC, 15));
        fortuneOutputText.setEditable(false);
        scroller = new JScrollPane(fortuneOutputText);
        middlePanel.add(scroller);
    }
    private void createBottomPanel() {
        Font buttonFont = new Font("Sans-Serif", Font.ITALIC, 25);
        bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout());

        fortuneButton = new JButton("Read My Fortune");
        fortuneButton.setFont(buttonFont);
        fortuneButton.addActionListener((ActionEvent ae) -> {
            Random r = new Random();
            int nextFortuneIndex = r.nextInt(fortuneList.size());
            while (lastFortuneIndex == nextFortuneIndex) nextFortuneIndex = r.nextInt(fortuneList.size());
            String fortune = fortuneList.get(nextFortuneIndex);
            lastFortuneIndex = nextFortuneIndex;
            fortuneOutputText.append(fortune + "\n");
        });

        quitButton = new JButton("Quit");
        quitButton.setFont(buttonFont);
        quitButton.addActionListener((ActionEvent ae) -> {System.exit(0);});
        bottomPanel.add(fortuneButton, BorderLayout.WEST);
        bottomPanel.add(quitButton, BorderLayout.EAST);
    }
}