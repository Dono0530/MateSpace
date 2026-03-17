package dev.MateGroup.MateSpace.game.model.thread;

import dev.MateGroup.MateSpace.game.controller.GameController;

public class ThreadGame extends Thread
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	public static final long  FPS        = 120;
	private static final long DUREE_TICK =  1000 / FPS;
	private GameController     ctrl;
	private boolean            estLancee;

	/*╔════════════════════════╗*/
	/*║   Constructeur         ║*/
	/*╚════════════════════════╝*/
	public ThreadGame ( GameController ctrl )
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

		while (estLancee)
		{
			long currentTime = System.currentTimeMillis();

			if (currentTime - lastTime >= DUREE_TICK)
			{
				lastTime = currentTime;

				this.ctrl.majIhm();
			}
		}
	}
}
