package Main;

import object.OBJ_Axe;
import object.OBJ_Door;
import object.OBJ_Key;
import object.OBJ_Lala_gun;

public class AssetSetter {

	GamePanel gp;
	
	public AssetSetter (GamePanel gp) {
		
		this.gp = gp;
		
	}
	
	public void setObject() {
		
		gp.obj[0] = new OBJ_Key();
		gp.obj[0] .worldX = 0 * gp.tileSize;
		gp.obj[0] .worldY = 7 * gp.tileSize;
		
		gp.obj[1] = new OBJ_Axe();
		gp.obj[1] .worldX = 1 * gp.tileSize;
		gp.obj[1] .worldY = 7 * gp.tileSize;
		
		gp.obj[2] = new OBJ_Lala_gun();
		gp.obj[2] .worldX = 1 * gp.tileSize;
		gp.obj[2] .worldY = 8 * gp.tileSize;
		
		gp.obj[3] = new OBJ_Door();
		gp.obj[3] .worldX = 1 * gp.tileSize;
		gp.obj[3] .worldY = 9 * gp.tileSize;
		
	}
}