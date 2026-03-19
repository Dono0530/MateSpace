package dev.MateGroup.MateSpace.game.model.thread;

import dev.MateGroup.MateSpace.interfaces.IControllerForThread;

public class ThreadProjectile extends Thread
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	public static final long  FPS        = 7;
	private static final long DUREE_TICK =  1000 / FPS;

	private IControllerForThread     ctrl;
	private boolean            estLancee;

	/*╔════════════════════════╗*/
	/*║   Constructeur         ║*/
	/*╚════════════════════════╝*/
	public ThreadProjectile( IControllerForThread ctrl)
	{
		this.ctrl      = ctrl;
		this.estLancee = true;
	}

	/*╔════════════════════════╗*/
	/*║   Run : Thread         ║*/
	/*╚════════════════════════╝*/
	public void run()
	{
		long lastTime = System.currentTimeMillis();

		while (estLancee && !isInterrupted())
		{
			long currentTime = System.currentTimeMillis();

			if (currentTime - lastTime >= DUREE_TICK)
			{
				lastTime = currentTime;

				this.ctrl.majModelProjectile();
			}
		}
	}
}
