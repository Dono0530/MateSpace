package dev.MateGroup.MateSpace.game.model.entity;


import android.graphics.Color;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Region;

public abstract class Entity
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	protected float posX;
	protected float posY;
	protected float size;
	protected int   color;

	/*╔════════════════════════╗*/
	/*║   Constrcuteur         ║*/
	/*╚════════════════════════╝*/
	public Entity( float posX, float posY, float size, int color )
	{
		this.posX  = posX;
		this.posY  = posY;
		this.size  = size;
		this.color = color;
	}

	/*╔════════════════════════╗*/
	/*║   Accesseurs/Setters   ║*/
	/*╚════════════════════════╝*/
	public synchronized  float getPosX () { return this.posX ; }
	public synchronized  float getPosY () { return this.posY ; }
	public synchronized  float getSize () { return this.size ; }
	public synchronized  int   getColor() { return this.color; }


	public synchronized   void setPosX( float posX  ) { this.posX = posX; }
	public synchronized   void setPosY( float posY  ) { this.posY = posY; }

	/*╔════════════════════════╗*/
	/*║   Abstract méthodes    ║*/
	/*╚════════════════════════╝*/
    public abstract Path    getPath();

	public boolean containsPoint(float x, float y)
	{
		Path   path   = this.getPath();
		Region region = new Region  ();
		region.setPath (path, new Region ((int) (posX - size), (int) (posY - size), (int) (posX + size), (int) (posY + size)));

		return region.contains ((int) x, (int) y);
	}
	public boolean containsPointByPath(Path strangerPath)
	{
		PathMeasure pathMeasure = new PathMeasure(strangerPath, false);
		float[]     coords      = new float[2];
		float       step        = 5f          ;

		do
		{
			float length = pathMeasure.getLength();

			for (float distance = 0; distance <= length; distance += step)
			{
				pathMeasure.getPosTan(distance, coords, null);
				if (containsPoint(coords[0], coords[1])) { return true; }
			}
		}
		while (pathMeasure.nextContour());

		return false;
	}

}
