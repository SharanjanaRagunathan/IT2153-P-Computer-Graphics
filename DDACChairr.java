import javax.swing.JFrame;
import java.awt.Graphics;

public class DDACChairr extends JFrame {

    public DDACChairr() {
        setTitle("DDA Algorithm - Chair");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void paint(Graphics g) {
        super.paint(g);
        
		// Back 
		drawLineDDA(g, 100,100, 200,100);
		drawLineDDA(g, 100,100, 100,200);
		drawLineDDA(g, 100,200, 200,200);
		drawLineDDA(g, 200,100, 200,200);
        
		// Seat
		drawLineDDA(g, 100,200, 180,250);
		drawLineDDA(g, 180,250, 280,250);
		drawLineDDA(g, 200,200, 280,250);
		
		// Legs
		drawLineDDA(g, 100,200, 100,300);
		drawLineDDA(g, 180,250, 180,350);
		drawLineDDA(g, 200,200, 200,300);
		drawLineDDA(g, 280,250, 280,350);
    }

    private void drawLineDDA(Graphics g, int x1, int y1, int x2, int y2) {
        int dx = x2 - x1;
        int dy = y2 - y1;
        int steps = Math.max(Math.abs(dx), Math.abs(dy));

        float xIncrement = dx / (float) steps;
        float yIncrement = dy / (float) steps;

        float x = x1;
        float y = y1;

        for (int i = 0; i <= steps; i++) {
            g.drawLine(Math.round(x), Math.round(y), Math.round(x), Math.round(y));
            x += xIncrement;
            y += yIncrement;
        }
    }

    public static void main(String[] args) {
        new DDACChairr().setVisible(true);
    }
}
