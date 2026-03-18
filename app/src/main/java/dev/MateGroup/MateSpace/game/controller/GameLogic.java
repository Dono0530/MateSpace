package dev.MateGroup.MateSpace.game.controller;

import dev.MateGroup.MateSpace.game.model.Model;
import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.spaceship.Spaceship;
import dev.MateGroup.MateSpace.game.model.thread.ThreadEnemies;
import dev.MateGroup.MateSpace.game.model.thread.ThreadGame;
import dev.MateGroup.MateSpace.game.model.thread.ThreadMouvement;
import dev.MateGroup.MateSpace.game.model.thread.ThreadProjectile;
import dev.MateGroup.MateSpace.interfaces.IGameActivity;
import dev.MateGroup.MateSpace.interfaces.IGameController;

import java.util.List;

public class GameLogic
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private Model            model;
	private ThreadGame       threadGame;
	private ThreadProjectile threadProjectile;
	private ThreadEnemies    threadEnemies;
	private ThreadMouvement  threadMouvement;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public GameLogic(IGameActivity iGameActivity, IGameController iGameController)
	{
		this.model            = new Model(iGameActivity);
		this.threadGame       = new ThreadGame(iGameController);
		this.threadProjectile = new ThreadProjectile(iGameController);
		this.threadEnemies    = new ThreadEnemies(iGameController);
		this.threadMouvement  = new ThreadMouvement(iGameController);
	}

	/*╔════════════════════════╗*/
	/*║   Getters              ║*/
	/*╚════════════════════════╝*/
	public List<Enemy     > getLstEnemies    () { return this.model.getLstEnemies(); }
	public List<Projectile> getLstProjectiles() { return this.model.getLstProjectiles(); }
	public Spaceship        getSpaceship     () { return this.model.getSpaceship(); }
	public float            getSpaceshipX    () { return this.model.getSpaceship().getPosX(); }
	public float            getSpaceshipY    () { return this.model.getSpaceship().getPosY(); }
	public int              getScreenWidth   () { return this.model.getScreenWidth(); }
	public int              getScreenHeight  () { return this.model.getScreenHeight(); }
	public int              getScore         () { return this.model.getScore(); }

	/*╔════════════════════════╗*/
	/*║   Setters              ║*/
	/*╚════════════════════════╝*/
	public void setScreenDimensions(int width, int height) { this.model.setScreenDimensions(width, height); }
	public void bougerSpaceship(float x, float y) { this.model.bougerSpaceship(x, y); }

	/*╔════════════════════════╗*/
	/*║   Méthodes principales ║*/
	/*╚════════════════════════╝*/
	public void startThreads()
	{
		this.threadGame.start();
		this.threadProjectile.start();
		this.threadEnemies.start();
		this.threadMouvement.start();
	}

	public void stopThreads()
	{
		this.threadGame.interrupt();
		this.threadProjectile.interrupt();
		this.threadEnemies.interrupt();
		this.threadMouvement.interrupt();
	}

	public void maj() { this.model.maj(); }
	public void majModelProjectile() { this.model.createProjectile(); }
	public void majModelEnemies() { this.model.createEnemies(); }
}
