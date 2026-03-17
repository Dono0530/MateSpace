package dev.MateGroup.MateSpace.game.model.entity.projectile;

import android.graphics.Path;
import android.graphics.Region;

public enum ProjectileType
{
    DEFAULT
	{
        @Override
        public Path createPath(float posX, float posY, float size)
		{
            Path path = new Path();
            path.addRect(posX - size / 2, posY - size, posX + size / 2, posY, Path.Direction.CW);
            return path;
        }
    };

    public abstract Path    createPath   (float posX, float posY, float size                  );
}