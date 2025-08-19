package object;

import java.io.IOException;

import javax.imageio.ImageIO;

public class OBJ_Lala_gun extends SuperObject{
	
	public OBJ_Lala_gun() {
		
		name = "Lala gun";
		try {
			
		image = ImageIO.read(getClass().getResourceAsStream("/objects/lala_gun.png"));	
			
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
}