package dev.MateGroup.MateSpace.game.model.thread;

import dev.MateGroup.MateSpace.game.controller.GameController;
import dev.MateGroup.MateSpace.interfaces.IControllerForThread;
import dev.MateGroup.MateSpace.settings.Settings;

public class ThreadGame extends Thread
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	private IControllerForThread ctrl;
	private boolean              estLancee;

	/*╔════════════════════════╗*/
	/*║   Constructeur         ║*/
	/*╚════════════════════════╝*/
	public ThreadGame( IControllerForThread ctrl)
	{
		this.ctrl      = ctrl;
		this.estLancee = true;
	}

	/*╔════════════════════════╗*/
	/*║   Run : Thread         ║*/
	/*╚════════════════════════╝*/
	public void run()
	{
		long targetDelay = 1000 / Settings.getFPS();
		long lastTime    = System.currentTimeMillis();

		while (estLancee && !isInterrupted())
		{
			long startTime = System.currentTimeMillis();

			this.ctrl.majView();

			long processTime = System.currentTimeMillis() - startTime;
			long timeToSleep = targetDelay                - processTime;

			if (timeToSleep > 0)
			{
				try { Thread.sleep(timeToSleep); } catch (InterruptedException e) { this.interrupt(); }
			}
		}
	}

}
