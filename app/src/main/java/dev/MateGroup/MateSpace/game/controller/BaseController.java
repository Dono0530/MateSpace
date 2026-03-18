package dev.MateGroup.MateSpace.game.controller;

import android.content.Context;

import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.spaceship.Spaceship;
import dev.MateGroup.MateSpace.interfaces.IView;
import dev.MateGroup.MateSpace.interfaces.IGameController;
import dev.MateGroup.MateSpace.interfaces.IInputController;
import dev.MateGroup.MateSpace.interfaces.IViewController;

import java.util.List;

public class BaseController implements IGameController, IViewController, IInputController
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	protected GameLogic gameLogic;
	protected IView     view;
	protected boolean   estGameOver;

	/*╔════════════════════════╗*/
	/*║   Getters              ║*/
	/*╚════════════════════════╝*/
	public IView            getView          () { return this.view; }
	public List<Enemy     > getLstEnemies    () { return this.gameLogic.getLstEnemies(); }
	public List<Projectile> getLstProjectiles() { return this.gameLogic.getLstProjectiles(); }
	public Spaceship        getSpaceship     () { return this.gameLogic.getSpaceship(); }
	public float            getSpaceshipX    () { return this.gameLogic.getSpaceshipX(); }
	public float            getSpaceshipY    () { return this.gameLogic.getSpaceshipY(); }
	public int              getScreenWidth   () { return this.gameLogic.getScreenWidth(); }
	public int              getScreenHeight  () { return this.gameLogic.getScreenHeight(); }
	public boolean          estGameOver      () { return this.estGameOver; }
	public int              getScore         () { return this.gameLogic.getScore(); }
	public Context          getContext       () { return this.view.getContext(); }

	/*╔════════════════════════╗*/
	/*║   Setters              ║*/
	/*╚════════════════════════╝*/
	public void setGameOver(boolean b) { this.estGameOver = b; }
	public void setScreenDimensions(int width, int height) { this.gameLogic.setScreenDimensions(width, height); }

	/*╔════════════════════════╗*/
	/*║   Méthodes principales ║*/
	/*╚════════════════════════╝*/
	public void gameBoucle() { this.gameLogic.startThreads(); }
	public void bougerSpaceship(float x, float y) { this.gameLogic.bougerSpaceship(x, y); }
	public void maj() { this.gameLogic.maj(); }
	public void majIhm() { this.view.invalidate(); }
	public void majModelProjectile() { this.gameLogic.majModelProjectile(); }
	public void majModelEnemies() { this.gameLogic.majModelEnemies(); }
	public void stop() { this.gameLogic.stopThreads(); }
}
