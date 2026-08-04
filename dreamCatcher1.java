
import javax.swing.JFrame;
import java.awt.Graphics;
import java.awt.Color;

public class dreamCatcher1 extends JFrame{
	public dreamCatcher1(){
		setTitle("Circle");
		setSize(800,800);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	public void paint(Graphics g){
		super.paint(g);
		
		int xc=250, yc=250;
		int radius=30;
		
		
		
			g.setColor(Color.BLUE);
		drawCircleBresenham(g,xc,yc,radius);
		drawCircleBresenham(g,xc-110,yc,radius);
		drawCircleBresenham(g,xc+110,yc,radius);
		drawCircleBresenham(g,xc,yc+110,radius);
		drawCircleBresenham(g,xc,yc-110,radius);
		
		
		g.setColor(Color.RED);
		drawCircleBresenham(g,xc-110,yc,radius+50);
		drawCircleBresenham(g,xc+110,yc,radius+50);
		drawCircleBresenham(g,xc,yc+110,radius+50);
		drawCircleBresenham(g,xc,yc-110,radius+50);
		
		
		g.setColor(Color.black);
		drawCircleBresenham(g,xc,yc,radius+160);
		drawCircleBresenham(g,xc,yc,radius+170);
		
		g.setColor(Color.GREEN);
		drawLineBresenham(g,250,50,250,450);
		drawLineBresenham(g,50,250,450,250);
		drawLineBresenham(g,110,110,390,390);
		drawLineBresenham(g,110,390,390,110);
		
		g.setColor(Color.RED);
		drawCircleBresenham(g,xc-140,yc+390,radius+20);
		
		g.setColor(Color.BLUE);
		drawLineBresenham(g,250,450,250,650);
		drawLineBresenham(g,110,390,110,590);
		drawLineBresenham(g,390,390,390,590);
		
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
		new dreamCatcher1().setVisible(true);
	}
}