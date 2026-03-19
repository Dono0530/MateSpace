package dev.MateGroup.MateSpace.game.model.thread;

import dev.MateGroup.MateSpace.interfaces.IControllerForThread;

public class ThreadMouvement extends Thread
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	public static final long     FPS        =  60;
	private static final long    DUREE_TICK =  1000 / FPS;
	private IControllerForThread ctrl;
	private boolean              estLancee;

	/*╔════════════════════════╗*/
	/*║   Constructeur         ║*/
	/*╚════════════════════════╝*/
	public ThreadMouvement ( IControllerForThread ctrl )
	{
		this.ctrl      = ctrl;
		this.estLancee = true;
	}

	/*╔════════════════════════╗*/
	/*║   Run : Thread         ║*/
	/*╚════════════════════════╝*/
	public void run()
	{
		long targetDelay = 1000 /FPS;
		long lastTime    = System.currentTimeMillis();

		while (estLancee && !isInterrupted())
		{
			long startTime = System.currentTimeMillis();

			this.ctrl.majModel();

			long processTime = System.currentTimeMillis() - startTime;
			long timeToSleep = targetDelay                - processTime;

			if (timeToSleep > 0)
			{
				try { Thread.sleep(timeToSleep); } catch (InterruptedException e) { this.interrupt(); }
			}
		}
	}

}
