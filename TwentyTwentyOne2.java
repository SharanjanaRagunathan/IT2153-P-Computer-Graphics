import javax.swing.JFrame;
import java.awt.Graphics;
import java.awt.Color;

public class TwentyTwentyOne2 extends JFrame{
	public TwentyTwentyOne2(){
		setTitle("Circle");
		setSize(800,800);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

public void paint(Graphics g){
		super.paint(g);

int xc=400, yc=200;
		int radius=100;
		
		drawCircleBresenham(g,xc,yc,radius);
		
		
		
		
		drawLineBresenham(g,400,100,390,180);
		drawLineBresenham(g,390,180,400,200);
		drawLineBresenham(g,400,200,410,180);
		drawLineBresenham(g,410,180,400,100);
		
		for(int i = 0 ; i<5; i++){
			double[][] rotatedObject = rotateObject(drawLineBresenham, 72*i);

			drawShape(g,rotatedObject);
		}
	}
	
	
	public void drawCircleBresenham(Graphics g, int xc, int yc, int r){
		int x=0;
		int y=r;
		int d=3-2*r;
		
		while(x<=y){
			plotCirclePoints(g,xc,yc,x,y);
			x++;
			if(d<0){
				d += 4*x+6;
			}
			else{
				y--;
				d +=4*(x-y)+10;
			}
			
		}
	}
	public void plotCirclePoints(Graphics g, int xc, int yc, int x, int y){
		
		g.drawLine(xc+x, yc+y, xc+x, yc+y);
		g.drawLine(xc-x, yc+y, xc-x, yc+y);
		g.drawLine(xc+x, yc-y, xc+x, yc-y);
		g.drawLine(xc-x, yc-y, xc-x, yc-y);
		g.drawLine(xc+y, yc+x, xc+y, yc+x);
		g.drawLine(xc-y, yc+x, xc-y, yc+x);
		g.drawLine(xc+y, yc-x, xc+y, yc-x);
		g.drawLine(xc-y, yc-x, xc-y, yc-x);
		
		
	}
	private void drawLineBresenham(Graphics g, int x1, int y1, int x2, int y2) {
        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);
        int sx = (x1 < x2) ? 1 : -1;
        int sy = (y1 < y2) ? 1 : -1;
        int err = dx - dy;

        while (true) {
            g.fillRect(x1, y1, 1, 1); // Use fillRect to draw individual pixels
            if (x1 == x2 && y1 == y2) break;
            int e2 = 2 * err;
            if (e2 > -dy) {
                err -= dy;
                x1 += sx;
            }
            if (e2 < dx) {
                err += dx;
                y1 += sy;
            }
        }
    }
	
	public static void main(String[] args){
		new TwentyTwentyOne2().setVisible(true);
	}
}