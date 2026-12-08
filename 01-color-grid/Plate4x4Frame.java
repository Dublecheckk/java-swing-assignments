import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Plate4x4Frame extends JFrame {
    private Color[] color = {
        Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN,
        Color.CYAN, Color.BLUE, Color.MAGENTA, Color.GRAY,
        Color.PINK, Color.LIGHT_GRAY, Color.WHITE, Color.DARK_GRAY,
        Color.BLACK, Color.ORANGE, Color.BLUE, Color.MAGENTA
    };

    private String[] colorName = {
        "빨강", "주황", "노랑", "초록",
        "청록", "파랑", "자홍", "회색",
        "분홍", "밝은 회색", "하양", "어두운 회색",
        "검정", "주황", "파랑", "자홍"
    };

    private JFrame colorFrame = new JFrame("선택한 색상 확대");
    private JLabel colorLabel = new JLabel("", SwingConstants.CENTER);

    public Plate4x4Frame() {
        super("4x4 Color 프레임");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ToolTipManager.sharedInstance().setInitialDelay(100); // 0.1초 후 툴팁 표시

        Container c = getContentPane(); // 컨텐트팬 알아내기
        c.setLayout(new GridLayout(4, 4)); // 컨텐트팬에 4x4 격자의 GridLayout 배치관리자 지정

        JLabel[] label = new JLabel[16]; // 16개의 JLabel 객체에 대한 레퍼런스 배열 생성
        for (int i = 0; i < label.length; i++) {
            label[i] = new JLabel(Integer.toString(i)); // JLabel 객체 생성
            label[i].setOpaque(true); // JLabel 객체의 배경색이 불투명하게 출력되도록 지정
            label[i].setBackground(color[i]); // JLabel 객체에 배경색 설정

            // 어두운 배경에서도 칸 번호가 보이도록 한다.
            if (color[i].equals(Color.BLUE) || color[i].equals(Color.DARK_GRAY)
                    || color[i].equals(Color.BLACK)) {
                label[i].setForeground(Color.WHITE);
            } else {
                label[i].setForeground(Color.BLACK);
            }

            // 추가 기능: 마우스를 올리면 색상 이름과 위치를 알려 준다.
            label[i].setToolTipText(colorName[i] + " / "
                    + (i / 4 + 1) + "행 " + (i % 4 + 1) + "열");
            label[i].addMouseListener(new MyMouseAdapter()); // 클릭한 칸의 색상만 크게 표시
            c.add(label[i]); // JLabel 객체를 컨텐트팬에 부착
        }

        colorFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        colorLabel.setOpaque(true);
        colorFrame.add(colorLabel);
        colorFrame.setSize(320, 320);

        setSize(640, 320);
        setVisible(true);
    }

    class MyMouseAdapter extends MouseAdapter {
        public void mouseClicked(MouseEvent e) {
            JLabel selected = (JLabel) e.getSource();
            colorLabel.setText(selected.getText() + "번: " + selected.getToolTipText());
            colorLabel.setBackground(selected.getBackground());
            colorLabel.setForeground(selected.getForeground());
            colorFrame.setLocationRelativeTo(Plate4x4Frame.this);
            colorFrame.setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Plate4x4Frame();
    }
}
