   import java.awt.*;
   import java.awt.image.BufferedImage;
   import java.util.Random;
   import javax.swing.*;
   import java.awt.event.*;
   import java.io.*;
   import javax.imageio.*;
   
   // USE images/image.jpg//
   
   
   
   public class ImagePuzzle extends JPanel {
       private BufferedImage originalImage;
       private BufferedImage[][] imageTiles;
       private Rectangle[][] grid;
       private int gridSize;
       private int blankRow, blankCol;
       private Random rnd;
       private String imagePath;
       private boolean showOriginal = true;  // Flag to indicate whether to show the original image
   
       public ImagePuzzle() {
           // Set grid size and image path
           gridSize = Integer.parseInt(JOptionPane.showInputDialog("Enter Play Level \n 3 - 3 X 3 Grid \n4 - 4 X 4 Grid\n5 - 5 X 5 Grid"));
           imagePath = JOptionPane.showInputDialog("Enter the image file path:");
   
           // Load the image
           try {
               originalImage = ImageIO.read(new File(imagePath));
               if (originalImage == null) {
                   throw new IOException("Image not found or unsupported format.");
               }
           } catch (IOException e) {
               JOptionPane.showMessageDialog(this, "Failed to load the image: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
               e.printStackTrace();
               System.exit(1);  // Exit the program if the image fails to load
           }
   
           addMouseListener(new MouseAdapter() {
               @Override
               public void mousePressed(MouseEvent evt) {
                   if (!showOriginal) {
                       handleMouseClick(evt.getX(), evt.getY());
                   }
               }
           });
   
           // Show the original image for 5 seconds, then shuffle the tiles
           Timer timer = new Timer(5000, e -> {
               showOriginal = false;  // Stop showing the original image
               splitImageIntoTiles();
               shuffleTiles();
               repaint();
           });
           timer.setRepeats(false);  // Make sure the timer only runs once
           timer.start();
       }
   
       private void splitImageIntoTiles() {
           int tileWidth = originalImage.getWidth() / gridSize;
           int tileHeight = originalImage.getHeight() / gridSize;
           imageTiles = new BufferedImage[gridSize][gridSize];
           grid = new Rectangle[gridSize][gridSize];
   
           for (int r = 0; r < gridSize; r++) {
               for (int c = 0; c < gridSize; c++) {
                   if (!(r == gridSize - 1 && c == gridSize - 1)) {
                       imageTiles[r][c] = originalImage.getSubimage(c * tileWidth, r * tileHeight, tileWidth, tileHeight);
                   }
                   grid[r][c] = new Rectangle(c * tileWidth, r * tileHeight, tileWidth, tileHeight);
               }
           }
   
           // Set the blank tile
           blankRow = gridSize - 1;
           blankCol = gridSize - 1;
       }
   
       private void shuffleTiles() {
           rnd = new Random();
           for (int i = 0; i < gridSize * gridSize * 10; i++) {
               int r = rnd.nextInt(gridSize);
               int c = rnd.nextInt(gridSize);
               swapTiles(r, c);
           }
       }
   
       private void swapTiles(int r, int c) {
           if (isValidMove(r, c)) {
               BufferedImage temp = imageTiles[blankRow][blankCol];
               imageTiles[blankRow][blankCol] = imageTiles[r][c];
               imageTiles[r][c] = temp;
               blankRow = r;
               blankCol = c;
               repaint();
           }
       }
   
       private boolean isValidMove(int r, int c) {
           return (Math.abs(r - blankRow) + Math.abs(c - blankCol)) == 1;
       }
   
       private void handleMouseClick(int x, int y) {
           for (int r = 0; r < gridSize; r++) {
               for (int c = 0; c < gridSize; c++) {
                   if (grid[r][c].contains(x, y)) {
                       swapTiles(r, c);
                       return;
                   }
               }
           }
       }
   
       @Override
       protected void paintComponent(Graphics g) {
           super.paintComponent(g);
   
           if (showOriginal && originalImage != null) {
               // Draw the original image
               g.drawImage(originalImage, 0, 0, getWidth(), getHeight(), this);
           } else if (originalImage != null) {
               // Draw the shuffled tiles
               for (int r = 0; r < gridSize; r++) {
                   for (int c = 0; c < gridSize; c++) {
                       if (imageTiles[r][c] != null) {
                           g.drawImage(imageTiles[r][c], grid[r][c].x, grid[r][c].y, this);
                       } else {
                           g.setColor(Color.WHITE);
                           g.fillRect(grid[r][c].x, grid[r][c].y, grid[r][c].width, grid[r][c].height);
                       }
                   }
               }
           }
       }
   
       public static void main(String[] args) {
           JFrame frame = new JFrame("Image Puzzle");
           ImagePuzzle puzzle = new ImagePuzzle();
           frame.add(puzzle);
           frame.setSize(800, 800);  
           frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
           frame.setVisible(true);
       }
   }