import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class FortuneTellerFrame extends JFrame {
    private final JTextArea textArea;
    private final String[] fortunes = {
            "You will soon find a forgotten snack you love.",
            "Your next cup of coffee will be perfectly warm.",
            "Somebody will like your joke more than you expect.",
            "A small, pleasant surprise is on the horizon.",
            "You will avoid one awkward conversation. Lucky day!",
            "An idea you ignored will suddenly seem brilliant.",
            "You will discover a new route that saves time.",
            "A pet (or plant) will unexpectedly improve your mood.",
            "You will be praised for doing something you thought was small.",
            "Your socks will match when you need them to.",
            "You will find the perfect playlist for your next mood.",
            "An old song will pop up and make your day better."
    };

    private final Random rand = new Random();
    private int lastIndex = -1;

    public FortuneTellerFrame() {
        super("Fortune Teller");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screen = toolkit.getScreenSize();
        int width = (int) (screen.width * 0.75);
        int height = (int) (screen.height * 0.60);
        setBounds((screen.width - width) / 2, (screen.height - height) / 2, width, height);

        setLayout(new BorderLayout(10, 10));

        Font titleFont = new Font("Serif", Font.BOLD, 48);
        Font fortuneFont = new Font("Monospaced", Font.PLAIN, 16);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 18);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel titleLabel;

        ImageIcon icon = null;
        try {
            java.net.URL imgUrl = getClass().getResource("/fortune.png");
            if (imgUrl != null) {
                icon = new ImageIcon(imgUrl);
                Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
                icon = new ImageIcon(img);
            }
        } catch (Exception ex) {
        }

        if (icon != null) {
            titleLabel = new JLabel("Fortune Teller", icon, SwingConstants.CENTER);
            titleLabel.setHorizontalTextPosition(SwingConstants.CENTER);
            titleLabel.setVerticalTextPosition(SwingConstants.BOTTOM);
        } else {
            titleLabel = new JLabel("Fortune Teller");
        }
        titleLabel.setFont(titleFont);
        topPanel.add(titleLabel);
        add(topPanel, BorderLayout.NORTH);

        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(fortuneFont);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton readButton = new JButton("Read My Fortune!");
        JButton quitButton = new JButton("Quit");
        readButton.setFont(buttonFont);
        quitButton.setFont(buttonFont);
        bottomPanel.add(readButton);
        bottomPanel.add(quitButton);
        add(bottomPanel, BorderLayout.SOUTH);

        readButton.addActionListener(e -> readFortune());
        quitButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to quit?", "Quit", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }

    private void readFortune() {
        int idx;

        do {
            idx = rand.nextInt(fortunes.length);
        } while (idx == lastIndex);
        lastIndex = idx;

        textArea.append(fortunes[idx] + System.lineSeparator());
        textArea.setCaretPosition(textArea.getDocument().getLength());
    }
}
