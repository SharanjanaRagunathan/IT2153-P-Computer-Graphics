import javax.swing.*;
import java.awt.*;

public class TwentyTwentyOne extends JFrame{


	public TwentyTwentyOne(){
		setTitle("TwentyTwentyPaper");
		setSize(800,800);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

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

	public void drawCircleBresenham(Graphics g , int xc, int yc, int radius){
    	int x = 0;
    	int y = radius;
    	int d = 3-(2*radius);

    	while(x<=y){
    		plotCriclePoints(g,  xc ,  yc,  x, y);
    		x++;
    		if(d<0){
    			d = d + 4*x +6;
    		}
    		else{
    			y--;
    			d = d+ 4*(x-y) + 10;
    		}
    	}
    }

    public void plotCriclePoints(Graphics g, int xc , int yc, int x, int y){


    	g.drawLine(xc + x, yc + y, xc + x, yc + y); // Octant 1
        g.drawLine(xc - x, yc + y, xc - x, yc + y); // Octant 2
        g.drawLine(xc + x, yc - y, xc + x, yc - y); // Octant 3
        g.drawLine(xc - x, yc - y, xc - x, yc - y); // Octant 4
        g.drawLine(xc + y, yc + x, xc + y, yc + x); // Octant 5
        g.drawLine(xc - y, yc + x, xc - y, yc + x); // Octant 6
        g.drawLine(xc + y, yc - x, xc + y, yc - x); // Octant 7
        g.drawLine(xc - y, yc - x, xc - y, yc - x); // Octant 8
    }
 



	public static void main(String [] args){
		TwentyTwentyOne ob = new TwentyTwentyOne();
	}
}