import javax.swing.*;
import java.util.List;

public class Zadanie5_SwingWorker extends JFrame {

    private JButton startBtn;
    private JLabel statusLabel;

    public Zadanie5_SwingWorker() {
        setTitle("Zadanie 5 - Wersja z SwingWorker");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        startBtn = new JButton("Start");
        startBtn.setBounds(30, 20, 80, 30);
        add(startBtn);

        statusLabel = new JLabel("Status...");
        statusLabel.setBounds(30, 70, 200, 30);
        add(statusLabel);

        startBtn.addActionListener(e -> startPraca());
    }

    private void startPraca() {

        new SwingWorker<Void, String>() {

            @Override
            protected Void doInBackground() throws Exception {
                for (int i = 0; i < 5; i++) {
                    Thread.sleep(1000);
                    publish("Pracuję... " + (i + 1) + "s");
                }
                return null;
            }

            @Override
            protected void process(List<String> chunks) {
                statusLabel.setText(chunks.get(chunks.size() - 1));
            }

            @Override
            protected void done() {
                statusLabel.setText("Zakończono pomyślnie!");
            }

        }.execute();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Zadanie5_SwingWorker().setVisible(true));
    }
}
