package dev.MateGroup.MateSpace.game.model.thread;

import dev.MateGroup.MateSpace.game.controller.GameController;
import dev.MateGroup.MateSpace.interfaces.IControllerForThread;
import dev.MateGroup.MateSpace.settings.Settings;

public class ThreadGame extends Thread
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	private IControllerForThread     ctrl;
	private boolean            estLancee;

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
		long lastTime = System.currentTimeMillis();

		while (estLancee && !isInterrupted())
		{
			long currentTime = System.currentTimeMillis();

			if (currentTime - lastTime >= (1000 / Settings.getFPS()) )
			{
				lastTime = currentTime;

				this.ctrl.majView();
			}
		}
	}
}
