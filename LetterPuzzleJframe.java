import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import javax.imageio.*;
import java.io.*;
import java.util.Random;

public class LetterPuzzleJframe
{
	public static void main(String...args)
	{
      //r size = javax.swing.JOptionPane.showInputDialog("Enter Play Level \n 3 - 3 X 3 Grid \n4 - 4 X 4 Grid\n5 - 5 X 5 Grid");
   
		JFrame j = new JFrame();  //JFrame is the window; window is a depricated class
		MyPanelb m = new MyPanelb();
		j.setSize(m.getSize());
		j.add(m); //adds the panel to the frame so that the picture will be drawn
			      //use setContentPane() sometimes works better then just add b/c of greater efficiency.
        j.addMouseListener(m);
		j.setVisible(true); //allows the frame to be shown.

		j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //makes the dialog box exit when you click the "x" button.
	}

}

class MyPanelb extends JPanel implements MouseListener
{
   Rectangle[][] board;
	boolean scramble[];
	String matrix[][];
	Random rnd;
	int blankR;
	int blankC;
	int playLevel;
   char asciiCHAR;
   int BoxSize = 200;
   String sizeInput = javax.swing.JOptionPane.showInputDialog("Enter Play Level \n 3 - 3 X 3 Grid \n4 - 4 X 4 Grid\n5 - 5 X 5 Grid");
	int boardSize;
   String finalLetter;
   
	MyPanelb()
	{

		setSize(2000, 1500);
	   
      
      boardSize = Integer.parseInt(sizeInput);
      
      asciiCHAR = (char) (64 + (boardSize * boardSize));
      
      finalLetter = asciiCHAR + "";
   
      board = new Rectangle[boardSize][boardSize];
      
      for ( int i = 0; i <= boardSize - 1; i++ ) {
         for ( int g = 0; g <= boardSize - 1; g++ ) {
            board[i][g] = new Rectangle(100 + g * 200, 100 + i * 200,BoxSize,BoxSize);
         }
      }
      
		
		matrix = new String[boardSize + 2][boardSize + 2];
		scramble = new boolean[boardSize * boardSize + 1];
		for (int k = 1; k <= boardSize * boardSize; k++)
			scramble[k] = false;
		rnd = new Random();
		
		for (int r = 0; r <= boardSize + 1; r++)
			for (int c = 0; c <= boardSize + 1; c++)
				matrix[r][c] = "#";	
		
		for (int r = 1; r <= boardSize; r++)
			for (int c = 1; c <= boardSize; c++)
			{
				matrix[r][c] = getLetter();
				if (matrix[r][c].equals(finalLetter))
				{
					blankR = r;
					blankC = c;
				}
			}
		setVisible(true); //it's like calling the repaint method.
	
	
	}
	
	public String getLetter()
	{
		String letter = "";
		boolean Done = false;
		while(!Done)
		{
			int rndNum = rnd.nextInt(boardSize * boardSize) + 1;
			if (scramble[rndNum] == false)
			{
				letter = String.valueOf((char) (rndNum+64));
				scramble[rndNum] = true;
				Done = true;
			}
		}
		return letter;		
	}
	
	public void paintComponent(Graphics g)
	{
	   drawGrid(g);
      
      for (int i = 1; i <= boardSize; i++) {
         for (int k = 1; k <= boardSize; k++) {
            drawLetter(g, matrix[i][k], 100 + (k-1) * 200, 100 + (i-1) * 200);
         }
      }
	}
	
	public void drawGrid(Graphics g)
	{
		g.drawRect(100,100,boardSize * BoxSize,boardSize * BoxSize);
      
      for ( int i = 0; i < boardSize; i++) {
         g.drawLine(300 + i * 200,100,300 + i * 200,100 + 200 * boardSize);
      }
      for ( int i = 0; i < boardSize; i++) {
         g.drawLine(100,300 + i * 200,100 + 200 * boardSize,300 + i * 200);
      }
	}
	
	
	public void drawLetter(Graphics g, String letter, int x, int y)
	{
		int offSetX = x + 15;
		int offSetY = y + 175;
		g.setFont(new Font("Arial",Font.BOLD,175));
		if (letter.equals(finalLetter))
		{
			g.setColor(Color.white);
			g.fillRect(x+1,y+1,198,198);
		}
		else
		{
            g.setColor(Color.black);
			   g.drawString(letter,offSetX,offSetY);			
      }
	}
	

	public void mousePressed(MouseEvent e){}
	public void mouseReleased(MouseEvent e){}
	public void mouseEntered(MouseEvent e){}
	public void mouseExited(MouseEvent e){}
	
	public void mouseClicked(MouseEvent e)
	{
		int x = e.getX();
		int y = e.getY();
      
      for ( int column = 0; column < boardSize; column++ ) {
         for ( int row = 0; row < boardSize; row++) {
            if (board[column][row].inside(x,y) && okSquare(column + 1, row + 1))
               swap(column+1,row+1);
         }
      }
         
      
         
      
      					
		//return true;
	}
	
	
	public boolean okSquare(int r, int c)
	{
		boolean temp = false;
		if (matrix[r-1][c].equals(finalLetter))
			temp = true;
		else if (matrix[r+1][c].equals(finalLetter))
			temp = true;
		else if (matrix[r][c-1].equals(finalLetter))
			temp = true;
		else if (matrix[r][c+1].equals(finalLetter))
			temp = true;
		return temp;	
	}
	
	
	public void swap(int r, int c)
	{
		matrix[blankR][blankC] = matrix[r][c];
		matrix[r][c] = finalLetter;
		blankR = r;
		blankC = c;
		repaint();
	}
	
			
	public void update(Graphics g)
	{
		paint(g);
	}
   
   
}