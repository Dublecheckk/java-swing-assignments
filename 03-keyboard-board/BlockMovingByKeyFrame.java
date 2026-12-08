import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class BlockMovingByKeyFrame extends JFrame {
    public BlockMovingByKeyFrame() {
        super("스윙 바둑판");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container c = getContentPane();
        c.add(new JLabel("<html>상하좌우 키로 블록을 이동할 수 있습니다.<br>"
                + "스페이스바로 중앙 복귀 | 클릭으로 색 변경</html>"), BorderLayout.NORTH);
        MyPanel gridPanel = new MyPanel();
        c.add(gridPanel, BorderLayout.CENTER);
        gridPanel.setFocusable(true);
        setVisible(true);
        gridPanel.requestFocusInWindow();
    }

    static class MyPanel extends JPanel {
        private static final int ROWS = 5, COLS = 5; // 5x5 그리드
        private JLabel[][] labels = new JLabel[ROWS][COLS];
        private int curCol = COLS / 2, curRow = ROWS / 2; // 현재 블록의 위치
        private Color blockColor = Color.BLUE;
        private static final Color LINECOLOR = Color.PINK;
        private static final Color BASECOLOR = Color.WHITE;

        public MyPanel() {
            setLayout(new GridLayout(ROWS, COLS, 1, 1)); // 셀 사이 간격 1픽셀
            setBackground(LINECOLOR); // 셀 사이로 보이는 패널 배경이 격자선이 된다.
            MouseAdapter colorListener = new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    JLabel current = labels[curRow][curCol];
                    if (e.getSource() != current || e.getButton() != MouseEvent.BUTTON1)
                        return;

                    if (Color.BLUE.equals(blockColor))
                        blockColor = Color.PINK;
                    else
                        blockColor = Color.BLUE;
                    current.setBackground(blockColor);
                    requestFocusInWindow();
                }
            };
            for (int i = 0; i < labels.length; i++) {
                for (int j = 0; j < labels[i].length; j++) {
                    labels[i][j] = new JLabel();
                    labels[i][j].setOpaque(true);
                    labels[i][j].setBackground(BASECOLOR);
                    labels[i][j].addMouseListener(colorListener);
                    add(labels[i][j]);
                }
            }
            labels[curRow][curCol].setBackground(blockColor);

            this.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    int key = e.getKeyCode();
                    switch (key) {
                        case KeyEvent.VK_LEFT:
                            if (curCol == 0) // 맨 왼쪽이면 멈춤
                                break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curCol--;
                            break;
                        case KeyEvent.VK_RIGHT:
                            if (curCol == COLS - 1) // 맨 오른쪽이면 멈춤
                                break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curCol++;
                            break;
                        case KeyEvent.VK_UP:
                            if (curRow == 0)
                                break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curRow--;
                            break;
                        case KeyEvent.VK_DOWN:
                            if (curRow == ROWS - 1)
                                break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curRow++;
                            break;
                        case KeyEvent.VK_SPACE: // 추가 기능: 중앙 복귀
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curRow = ROWS / 2;
                            curCol = COLS / 2;
                            break;
                        default:
                            return;
                    }
                    labels[curRow][curCol].setBackground(blockColor);
                    repaint();
                }
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BlockMovingByKeyFrame::new);
    }
}
