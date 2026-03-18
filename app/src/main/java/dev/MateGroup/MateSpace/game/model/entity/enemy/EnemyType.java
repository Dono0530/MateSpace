package dev.MateGroup.MateSpace.game.model.entity.enemy;

import android.graphics.Path;
import android.graphics.Region;

public enum EnemyType
{
	SPACESHIP_1
	{
		@Override
		public Path createPath( float posX, float posY, float size )
		{
			Path path = new Path();
			path.moveTo( posX            , posY - size );
			path.lineTo( posX - size / 2f, posY + size );
			path.lineTo( posX + size / 2f, posY + size );
			path.close();

			return path;
		}
	},

	ASTEROIDE
	{
		@Override
		public Path createPath( float posX, float posY, float size )
		{
			Path path = new Path();
            path.addCircle(posX, posY, size, Path.Direction.CW);
            return path;
		}
	};

	public abstract Path createPath ( float posX, float posY, float size );
}
