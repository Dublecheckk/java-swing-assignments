import java.awt.Color;
import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BlockCreationAndDraggingFrame extends JFrame {
    public BlockCreationAndDraggingFrame() {
        super("블록 생성 및 드래깅 배치");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        MyPanel contentPane = new MyPanel();
        setContentPane(contentPane);
        setVisible(true);

        contentPane.setFocusable(true);
        contentPane.requestFocus();
    }

    class MyPanel extends JPanel {
        private MyMouse ml = new MyMouse();

        public MyPanel() {
            setLayout(null);
            enableInputMethods(false); // 한글 조합 대신 키 누름을 바로 처리한다.
            this.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() != KeyEvent.VK_M && e.getKeyChar() != 'ㅡ') // M 자리 키가 아닌 경우
                        return;

                    // m 키가 눌러진 경우, 레이블을 하나 생성하고 배경색을 랜덤하게 선택하여 패널에 부착
                    // 레이블에는 마우스 리스너와 마우스모션 리스너 부착
                    JLabel la = new JLabel(); // 라벨 la를 생성한다.
                    la.setSize(80, 80); // 라벨 la 크기를 (80, 80)으로 설정한다.
                    la.setLocation(100, 100); // 라벨 la 생성 위치를 (100, 100)으로 설정한다.
                    la.setOpaque(true); // 라벨 la를 불투명하게 한다.
                    int r = (int) (Math.random() * 256);
                    int g = (int) (Math.random() * 256);
                    int b = (int) (Math.random() * 256);
                    la.setBackground(new Color(r, g, b));
                    la.addMouseListener(ml); // 라벨 la에 마우스 리스너를 단다.
                    la.addMouseMotionListener(ml); // 라벨 la에 모션 리스너를 단다.

                    MyPanel.this.add(la); // 현재 패널에 레이블 부착
                    MyPanel.this.repaint(); // 패널 다시 그리기
                }
            });
        }

        class MyMouse extends MouseAdapter { // 마우스 리스너
            private Point pressedP = null;

            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON1 && e.getClickCount() == 2) {
                    int r = (int) (Math.random() * 256);
                    int g = (int) (Math.random() * 256);
                    int b = (int) (Math.random() * 256);
                    JLabel la = (JLabel) e.getSource();
                    la.setBackground(new Color(r, g, b));
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                MyPanel.this.requestFocus(); // 마우스 사용 후에도 m 키 입력을 받도록 한다.
                if (e.getButton() == MouseEvent.BUTTON3) { // 추가 기능: 우클릭한 블록 삭제
                    MyPanel.this.remove((JLabel) e.getSource());
                    MyPanel.this.repaint();
                    pressedP = null;
                    return;
                }
                pressedP = e.getPoint(); // 마우스가 눌러진 위치 저장
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (pressedP == null) // 삭제된 블록 등 이동할 기준점이 없는 경우
                    return;
                Point draggedP = e.getPoint();
                int distX = draggedP.x - pressedP.x; // 마우스 드래그된 거리 x
                int distY = draggedP.y - pressedP.y; // 마우스 드래그된 거리 y
                JLabel la = (JLabel) e.getSource(); // 마우스가 드래그된 JLabel 컴포넌트
                la.setLocation(la.getX() + distX, la.getY() + distY);
                // 마우스가 드래그되는 거리만큼 la 이동
            }
        }
    }

    public static void main(String[] args) {
        new BlockCreationAndDraggingFrame();
    }
}
