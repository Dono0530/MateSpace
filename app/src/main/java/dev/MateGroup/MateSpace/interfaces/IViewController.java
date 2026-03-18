package dev.MateGroup.MateSpace.interfaces;

import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.spaceship.Spaceship;
import android.content.Context;
import java.util.List;

public interface IViewController
{
	public List<Enemy     > getLstEnemies();
	public List<Projectile> getLstProjectiles();
	public Spaceship        getSpaceship();
	public boolean          estGameOver();
	public int              getScore();
	public int              getScreenWidth();
	public int              getScreenHeight();
	public Context          getContext();
	public void             setScreenDimensions(int width, int height);
}

