import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TwentyTwentyTwo extends JFrame implements MouseListener {

    private boolean isOriginSet = false; // Flag to check if the origin is set
    private double originX = 0; // X-coordinate of the origin (set after mouse click)
    private double originY = 0; // Y-coordinate of the origin (set after mouse click)

    // Shape without origin offsets
    private double[][] shape = new double[3][10];

    public TwentyTwentyTwo() {
        setTitle("TwentyTwentyPaper");
        setSize(800, 800);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        addMouseListener(this); // Add mouse listener to capture clicks
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        drawCircleBresenham(g,(int)originX,(int)originY,75);

        if (isOriginSet) {
            // Transform and draw the shape using the clicked point as the origin
            for(int i=0 ; i <4; i++){
                double[][] transformedShape = transformObject(shape, i*90);
                drawShape(g, transformedShape);
            }
        }


        if (isOriginSet) {
            // Transform and draw the shape using the clicked point as the origin
            for(int i=0 ; i <4; i++){
                double[][] transformObjectWithoutReflection = transformObjectWithoutReflection(shape, i*90);
                drawShape(g, transformObjectWithoutReflection);
            }
        }
    }

    public void drawShape(Graphics g, double[][] a) {
        for (int i = 0; i < a[0].length; i++) {
            g.drawLine(
                (int) a[0][i], (int) a[1][i],
                (int) a[0][(i + 1) % a[0].length], (int) a[1][(i + 1) % a[0].length]
            );
        }
    }

    public double[][] transformObject(double[][] objectMatrix, double angle){

        double angleInRadians = Math.toRadians(angle);

        double[][] rotationMatrix = {
                                        {Math.cos(angleInRadians), -Math.sin(angleInRadians), 0},
                                        {-Math.sin(angleInRadians), -Math.cos(angleInRadians), 0},
                                        // {1, 0, 0},
                                        // {0, -1, 0},
                                        {0,0,1}
                                    };


        double[][] translateToOrigin = {
                                        {1,0,-originX},
                                        {0,1,-originY},
                                        {0,0,1}
                                    };

        double[][] translateBack = {
                                        {1,0,originX},
                                        {0,1,originY},
                                        {0,0,1}
                                    };      

       double[][] intermediateMatrix = multiplyMatrix(rotationMatrix,translateToOrigin);                
       double[][] compositeMatrix = multiplyMatrix(translateBack,intermediateMatrix);       

       double[][] transformedObject =   multiplyMatrix(compositeMatrix,objectMatrix);

       return transformedObject;


    }


     public double[][] transformObjectWithoutReflection(double[][] objectMatrix, double angle){

        double angleInRadians = Math.toRadians(angle);

        double[][] rotationMatrix = {
                                        {Math.cos(angleInRadians), -Math.sin(angleInRadians), 0},
                                        {Math.sin(angleInRadians), Math.cos(angleInRadians), 0},
                                        {0,0,1}
                                    };


        double[][] translateToOrigin = {
                                        {1,0,-originX},
                                        {0,1,-originY},
                                        {0,0,1}
                                    };

        double[][] translateBack = {
                                        {1,0,originX},
                                        {0,1,originY},
                                        {0,0,1}
                                    };      

       double[][] intermediateMatrix = multiplyMatrix(rotationMatrix,translateToOrigin);                
       double[][] compositeMatrix = multiplyMatrix(translateBack,intermediateMatrix);       

       double[][] transformedObject =   multiplyMatrix(compositeMatrix,objectMatrix);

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

    // MouseListener methods
    @Override
    public void mouseClicked(MouseEvent e) {
        originX = e.getX(); // Update origin X
        originY = e.getY(); // Update origin Y
        isOriginSet = true; // Flag to indicate that the origin is set

       shape = new double[][] {
        {originX+75, originX+125, originX+285, originX+75, originX+125, originX+195, originX+145, originX+255, originX+335, originX+285}, // X-coordinates
        {originY+0, originY-50, originY+0, originY+0, originY-50, originY-100, originY-45, originY-8, originY-50, originY+0}, // Y-coordinates
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}                    // Homogeneous
        };
        repaint(); // Redraw the shapes with the new origin
    }

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}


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

    public static void main(String[] args) {
        new TwentyTwentyTwo();
    }
}
