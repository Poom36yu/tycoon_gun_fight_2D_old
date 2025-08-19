package Main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import entity.Player;
import object.SuperObject;
import tile.TileManager;

public class GamePanel extends JPanel implements Runnable{

	//Screen settings
	final int originalTileSize = 32; //32x32 pix/tile
	final int scale = 2; // scale up pix
	
	public final int tileSize = originalTileSize * scale; //64x64 pix
	public final int maxScreenCol = 16; //Right
	public final int maxScreenRow = 12; //Down
	public final int screenWidth = tileSize * maxScreenCol; //896 pix
	public final int screenHeight = tileSize * maxScreenRow; //640 pix
	
	//world setting
	public final int maxWorldCol = 129;
	public final int maxWorldRow = 73;
	public final int worldWidth = tileSize * maxWorldCol;
	public final int worldHight = tileSize * maxWorldRow;
	
	//FPS
	int FPS = 60;
	
	TileManager tileM = new TileManager(this);
	KeyHandler keyH = new KeyHandler();
	Thread gameThread;
	public Bonk cChecker = new Bonk(this);
	public AssetSetter aSetter = new AssetSetter(this);
	public Player player = new Player(this, keyH);
	public SuperObject obj[] = new SuperObject[5];
	
	public GamePanel() {
	
		this.setPreferredSize(new Dimension(screenWidth, screenHeight));
		this.setBackground(Color.darkGray);
		this.setDoubleBuffered(true);
		this.addKeyListener(keyH);
		this.setFocusable(true);
	}
	
	public void setupGame() {
		
		aSetter.setObject();
		
	}
	
	public void startGameThread() {
		
		gameThread = new Thread(this);
		gameThread.start();
		
	}

	@Override
	public void run() {
	
		double drawInterval = 1000000000/FPS;
		double delta = 0;
		long lastTime = System.nanoTime();
		long currentTime;
		long timer = 0;
		int drawCount = 0;
		
		while(gameThread != null) {
			
			currentTime = System.nanoTime();
			
			delta += (currentTime - lastTime) / drawInterval;
			timer += (currentTime - lastTime);
			lastTime = currentTime;
			
			if(delta >= 1) {
				
				//1 update info and pos
				update();
				//2 update pos on sceen
				repaint();
				delta --;
				drawCount++;
				
			}	
			
			if(timer >= 1000000000) {
			
				System.out.println("FPS:" + drawCount);
				drawCount = 0;
				timer = 0;
				
			}
			
		}
	}
	
	public void update() {
		
		player.update();
	}
	
	public void paintComponent(Graphics g) {
		
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D)g;
		
		tileM.draw(g2);
		
		for(int i = 0; i < obj.length; i++) {
			
			if(obj[i] != null) {
				
				obj[i].draw(g2, this);
				
			}
		}
		
		player.draw(g2);
		
		g2.dispose();
		
	}
}
