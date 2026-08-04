import javax.swing.*;
import java.awt.*;

public class j extends JFrame{

	public TwentyTwentyPaper(){

		setTitle("TwentyTwentyPaper");
		setSize(800,800);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);


	}

	public double[][] originalTriangle = {
								            {400, 500, 425},  
								            {200, 200, 175},   
								            {1, 1, 1}         
    };

	public void paint(Graphics g){

		super.paint(g);

		for(int i = 0; i<6; i++ ){

			double[][] triangleWithoutReflectionOrScaling = triangleWithoutReflectionOrScaling(originalTriangle, 60*i);
			drawTriangle(g,triangleWithoutReflectionOrScaling);

			double[][] triangleWithReflectionWithoutScaling = triangleWithReflectionWithoutScaling(originalTriangle, 60*i);
			drawTriangle(g,triangleWithReflectionWithoutScaling);

			double[][] triangleWithScalingWithoutReflecting = triangleWithScalingWithoutReflecting(originalTriangle, 60*i);
			drawTriangle(g,triangleWithScalingWithoutReflecting);
			
			double[][] fullyTransformedTriangle = fullyTransformedTriangle(originalTriangle, 60*i);
			drawTriangle(g,fullyTransformedTriangle);

		}

	}


	public double[][] triangleWithoutReflectionOrScaling(double[][] originalTriangle, double angle){

		double angleInRadians = Math.toRadians(angle);

		double[][] transformationMatrix = {
											{Math.cos(angleInRadians), -0.5 * Math.sin(angleInRadians),0},
											{Math.sin(angleInRadians), Math.cos(angleInRadians),0},
											{0,0,1}

										};

		double xc = originalTriangle[0][0];
		double yc = originalTriangle[1][0];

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


		double[][] intermediateTransformationMatrix = multiplyMatrix(transformationMatrix,translateToOrigin);
		double[][] compositeTransformationMatrix = multiplyMatrix(translateBack,intermediateTransformationMatrix);
		
		double[][] transformedTriangle = multiplyMatrix(compositeTransformationMatrix,originalTriangle);

		return transformedTriangle;




	}

	public double[][] triangleWithReflectionWithoutScaling(double[][] originalTriangle, double angle){

		double angleInRadians = Math.toRadians(angle);

		double[][] transformationMatrix = {
											{Math.cos(angleInRadians), -Math.sin(angleInRadians),0},
											{-Math.sin(angleInRadians), -Math.cos(angleInRadians),0},
											{0,0,1}

										};

		double xc = originalTriangle[0][0];
		double yc = originalTriangle[1][0];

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


		double[][] intermediateTransformationMatrix = multiplyMatrix(transformationMatrix,translateToOrigin);
		double[][] compositeTransformationMatrix = multiplyMatrix(translateBack,intermediateTransformationMatrix);
		
		double[][] transformedTriangle = multiplyMatrix(compositeTransformationMatrix,originalTriangle);

		return transformedTriangle;




	}

	public double[][] triangleWithScalingWithoutReflecting(double[][] originalTriangle, double angle){

		double angleInRadians = Math.toRadians(angle);

		double[][] transformationMatrix = {
											{0.5 * Math.cos(angleInRadians), 0.5 * Math.sin(angleInRadians),0},
											{-0.5 * Math.sin(angleInRadians), 0.5 * Math.cos(angleInRadians),0},
											{0,0,1}

										};

		double xc = originalTriangle[0][0];
		double yc = originalTriangle[1][0];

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


		double[][] intermediateTransformationMatrix = multiplyMatrix(transformationMatrix,translateToOrigin);
		double[][] compositeTransformationMatrix = multiplyMatrix(translateBack,intermediateTransformationMatrix);
		
		double[][] transformedTriangle = multiplyMatrix(compositeTransformationMatrix,originalTriangle);

		return transformedTriangle;




	}

	public double[][] fullyTransformedTriangle(double[][] originalTriangle, double angle){

		double angleInRadians = Math.toRadians(angle);

		double[][] transformationMatrix = {
											{0.5 * Math.cos(angleInRadians), -0.5 * Math.sin(angleInRadians),0},
											{-0.5 * Math.sin(angleInRadians), -0.5 * Math.cos(angleInRadians),0},
											{0,0,1}

										};

		double xc = originalTriangle[0][0];
		double yc = originalTriangle[1][0];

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


		double[][] intermediateTransformationMatrix = multiplyMatrix(transformationMatrix,translateToOrigin);
		double[][] compositeTransformationMatrix = multiplyMatrix(translateBack,intermediateTransformationMatrix);
		
		double[][] transformedTriangle = multiplyMatrix(compositeTransformationMatrix,originalTriangle);

		return transformedTriangle;




	}

	public double[][] multiplyMatrix(double [][] a, double [][] b ){

		double[][] multipliedMatrix = new double[3][3];


		for(int i = 0; i<3; i++){
			for(int j = 0; j<3; j++){
				for(int k = 0; k<3; k++){

					multipliedMatrix[i][j] += a[i][k] * b[k][j]; 
			
				}
			}
		}

		return multipliedMatrix;

	}

	public void drawTriangle(Graphics g, double[][] triangle){

		for(int i = 0; i<3; i++){
			g.drawLine((int)triangle[0][i],(int)triangle[1][i],(int)triangle[0][(i+1)%3],(int)triangle[1][(i+1)%3]);
		}

	}

	public static void main(String args[]){

		TwentyTwentyPaper ob = new TwentyTwentyPaper();
	}
	
}