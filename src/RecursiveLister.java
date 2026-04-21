import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RecursiveLister extends JFrame {

    private JTextArea textArea;
    private JButton startButton, quitButton;

    public RecursiveLister() {
        setTitle("Recursive File Lister");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Recursive File Lister", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(titleLabel, BorderLayout.NORTH);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        startButton = new JButton("Start");
        quitButton = new JButton("Quit");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);
        add(buttonPanel, BorderLayout.SOUTH);

        startButton.addActionListener(e -> openDirectoryChooser());
        quitButton.addActionListener(e -> System.exit(0));
    }

    private void openDirectoryChooser() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select a Directory");
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedDirectory = chooser.getSelectedFile();
            textArea.setText("");
            listFilesRecursive(selectedDirectory, 0);
        }
    }

    private void listFilesRecursive(File file, int level) {
        String indent = "  ".repeat(level);

        if (file.isFile()) {
            textArea.append(indent + file.getName() + "\n");
            return;
        }

        if (file.isDirectory()) {
            textArea.append(indent + "[Folder] " + file.getName() + "\n");

            File[] files = file.listFiles();

            if (files != null) {
                for (File f : files) {
                    if (!f.getName().equals(".DS_Store")) {
                        listFilesRecursive(f, level + 1);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RecursiveLister app = new RecursiveLister();
            app.setVisible(true);
        });
    }
}