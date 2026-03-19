package dev.MateGroup.MateSpace.game.model.thread;

import dev.MateGroup.MateSpace.interfaces.IControllerForThread;

public class ThreadProjectile extends Thread
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	public static final long     FPS        = 7;
	private static final long    DUREE_TICK =  1000 / FPS;

	private IControllerForThread ctrl;
	private boolean              estLancee;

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
		long targetDelay = 1000 / FPS;
		long lastTime    = System.currentTimeMillis();

		while (estLancee && !isInterrupted())
		{
			long startTime = System.currentTimeMillis();

			this.ctrl.majModelProjectile();

			long processTime = System.currentTimeMillis() - startTime;
			long timeToSleep = targetDelay                - processTime;

			if (timeToSleep > 0)
			{
				try { Thread.sleep(timeToSleep); } catch (InterruptedException e) { this.interrupt(); }
			}
		}
	}

}
