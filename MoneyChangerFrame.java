import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MoneyChangerFrame extends JFrame {
    public MoneyChangerFrame() {
        setTitle("Money Changer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(new MyPanel());
        setSize(300, 300);
        setVisible(true);
    }

    class MyPanel extends JPanel {
        private int[] unit = {50000, 10000, 1000, 500, 100, 50, 10, 1};
        private String[] text = {"오만원", "만원", "천원", "500원", "100원", "50원", "10원", "1원"};
        private JTextField source;
        private JTextField[] tf = new JTextField[8];

        public MyPanel() {
            setBackground(Color.YELLOW);
            setLayout(null);
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (e.getButton() != MouseEvent.BUTTON1 || e.getClickCount() != 2)
                        return;

                    Color nextColor;
                    do {
                        nextColor = new Color(210 + (int) (Math.random() * 46),
                                210 + (int) (Math.random() * 46), 210 + (int) (Math.random() * 46));
                    } while (nextColor.equals(getBackground()));
                    setBackground(nextColor);
                }
            });

            JLabel la = new JLabel("금액");
            la.setHorizontalAlignment(JLabel.RIGHT);
            la.setSize(50, 20);
            la.setLocation(20, 20);
            add(la);

            source = new JTextField(30);
            source.setSize(100, 20);
            source.setLocation(100, 20);
            add(source);

            JButton calcBtn = new JButton("계산");
            calcBtn.setSize(70, 20);
            calcBtn.setLocation(210, 20);
            add(calcBtn);

            for (int i = 0; i < text.length; i++) {
                la = new JLabel(text[i]);
                la.setHorizontalAlignment(JLabel.RIGHT);
                la.setSize(50, 20);
                la.setLocation(50, 50 + i * 20);
                add(la);
                tf[i] = new JTextField(30);
                tf[i].setHorizontalAlignment(JTextField.CENTER);
                tf[i].setSize(70, 20);
                tf[i].setLocation(120, 50 + i * 20);
                tf[i].setEditable(false);
                add(tf[i]);
            }

            JLabel message = new JLabel();
            message.setForeground(Color.RED.darker());
            message.setBounds(20, 220, 260, 20);
            add(message);

            calcBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String str = source.getText().trim();
                    int money;
                    try {
                        money = Integer.parseInt(str);
                        if (money < 0)
                            throw new NumberFormatException();
                    } catch (NumberFormatException ex) {
                        for (JTextField result : tf)
                            result.setText("");
                        message.setText("0부터 2147483647까지 정수를 입력하세요.");
                        return;
                    }
                    message.setText("");

                    for (int i = 0; i < unit.length; i++) {
                        int res = money / unit[i];
                        tf[i].setText(Integer.toString(res));
                        money = money % unit[i];
                    }
                }
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MoneyChangerFrame());
    }
}
