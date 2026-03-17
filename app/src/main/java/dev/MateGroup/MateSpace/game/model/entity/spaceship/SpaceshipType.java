package dev.MateGroup.MateSpace.game.model.entity.spaceship;

import android.graphics.Path;
import android.graphics.Region;

public enum SpaceshipType
{
	DEFAULT 
	{
        @Override
        public Path createPath(float posX, float posY, float size) 
		{
			Path path = new Path ();
			path.moveTo(posX            , posY - size);
			path.lineTo(posX - size / 2f, posY + size);
			path.lineTo(posX + size / 2f, posY + size);
			path.close();
            return path;
        }
    };

    public abstract Path createPath (float posX, float posY, float size );
}