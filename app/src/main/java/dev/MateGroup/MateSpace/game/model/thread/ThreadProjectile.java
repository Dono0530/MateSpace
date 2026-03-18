package dev.MateGroup.MateSpace.game.model.thread;

import dev.MateGroup.MateSpace.interfaces.IGameController;

public class ThreadProjectile extends Thread
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	public static final long  FPS        = 7;
	private static final long DUREE_TICK =  1000 / FPS;

	private IGameController    ctrl;
	private boolean            estLancee;

	/*╔════════════════════════╗*/
	/*║   Constructeur         ║*/
	/*╚════════════════════════╝*/
	public ThreadProjectile ( IGameController ctrl )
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
