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
	/* Fichier : ThreadGame.java */
	public void run()
	{
		// On calcule le délai cible entre deux frames (ex: 1000ms / 60fps = 16ms)
		long targetDelay = 1000 / Settings.getFPS();
		long lastTime = System.currentTimeMillis();

		while (estLancee && !isInterrupted())
		{
			long startTime = System.currentTimeMillis();

			// 1. Exécuter la logique
			this.ctrl.majView();

			// 2. Calculer le temps écoulé pour cette exécution
			long processTime = System.currentTimeMillis() - startTime;

			// 3. Calculer le temps restant à dormir pour respecter le FPS
			long timeToSleep = targetDelay - processTime;

			// 4. Si on a fini en avance, on dort le temps restant (C'est ÇA qui sauve le CPU)
			if (timeToSleep > 0)
			{
				try {
					Thread.sleep(timeToSleep);
				} catch (InterruptedException e) {
					this.interrupt();
				}
			}
		}
	}

}
