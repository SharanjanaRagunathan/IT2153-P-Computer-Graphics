import javax.swing.JFrame;
import java.awt.Graphics;
import java.awt.Color;

public class TwentyTwentyOne1 extends JFrame{
	public TwentyTwentyOne1(){
		setTitle("Circle");
		setSize(800,800);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	public double[][] shape = {
								{400,390,400,410},
								{200,180,100,180},
								{1,1,1,1}
							  };
	
	
		
	public void paint(Graphics g){
		super.paint(g);


		drawShape(g,shape);
		drawCircleBresenham(g,400,200,100);
		//drawCircleBresenham(g,400,400,100);

		for(int i = 0 ; i<5; i++){
			double[][] rotatedObject = rotateObject(shape, 72*i);

			drawShape(g,rotatedObject);
		}



		drawShape(g,shape);

		drawCircleBresenham(g,300,372,100);
		drawCircleBresenham(g,500,372,100);
		

		shape = new double[][]{
					{300,290,300,310},
					{372,352,272,352},
					{1,1,1,1}
				};

		for(int i = 0 ; i<5; i++){
			double[][] rotatedObject = rotateObject(shape, 72*i);

			drawShape(g,rotatedObject);
		}


		shape = new double[][]{
					{500,490,500,510},
					{372,352,272,352},
					{1,1,1,1}
				};

		for(int i = 0 ; i<5; i++){
			double[][] rotatedObject = rotateObject(shape, 72*i);

			drawShape(g,rotatedObject);
		}




	}

	public void drawShape(Graphics g,double[][] a){
		for(int i = 0; i<4; i++){
			g.drawLine((int) a[0][i], (int) a[1][i], (int) a[0][(i+1)%4], (int) a[1][(i+1)%4] );
		}

	}

	public double[][] rotateObject(double[][] originalMatrix, double angle){

		double angleInRadians = Math.toRadians(angle);

		double[][] rotationMatrix = {
										{Math.cos(angleInRadians), -Math.sin(angleInRadians), 0},
										{Math.sin(angleInRadians), Math.cos(angleInRadians), 0},
										{0,0,1}
									};

		double xc = originalMatrix[0][0];
		double yc = originalMatrix[1][0];


		double[][] translateToOrigin = {
										{1,0,-xc},
										{0,1,-yc},
										{0,0,1}
									};

		double[][] translateBack = {
										{1,0,xc},
										{0,1,yc},
										{0,0,1}
									};		

	   double[][] intermediateMatrix = multiplyMatrix(rotationMatrix,translateToOrigin);				
	   double[][] compositeMatrix = multiplyMatrix(translateBack,intermediateMatrix);		

	   double[][] transformedObject = 	multiplyMatrix(compositeMatrix,originalMatrix);

	   return transformedObject;


	}




		public double[][] multiplyMatrix(double[][] a, double[][] b) {
	    int rowsA = a.length;       // Number of rows in matrix A
	    int colsA = a[0].length;    // Number of columns in matrix A
	    int colsB = b[0].length;    // Number of columns in matrix B

	    double[][] multipliedMatrix = new double[rowsA][colsB]; // Resulting matrix size

	    for (int i = 0; i < rowsA; i++) {
	        for (int j = 0; j < colsB; j++) {
	            for (int k = 0; k < colsA; k++) { // Iterating over columns of A and rows of B
	                multipliedMatrix[i][j] += a[i][k] * b[k][j];
	            }
	        }
	    }

	    return multipliedMatrix;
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
		new TwentyTwentyOne1().setVisible(true);
	}
}