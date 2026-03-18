package dev.MateGroup.MateSpace.game.controller;

import android.content.Context;

import dev.MateGroup.MateSpace.activities.GameActivity;
import dev.MateGroup.MateSpace.game.view.TutoView;

public class TutoController extends BaseController
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private int  etapeTuto;
	private long tempsEtape;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public TutoController(Context context)
	{
		this.gameLogic   = new GameLogic((GameActivity) context, this);
		this.view        = new TutoView(context, this);
		this.estGameOver = false;
		this.etapeTuto   = 0;
		this.tempsEtape  = System.currentTimeMillis();
		this.gameBoucle();
	}

	/*╔════════════════════════╗*/
	/*║   Getters              ║*/
	/*╚════════════════════════╝*/
	public int getEtapeTuto() { return this.etapeTuto; }

	/*╔════════════════════════╗*/
	/*║   Méthodes spéciales   ║*/
	/*╚════════════════════════╝*/
	@Override
	public void majModelEnemies() { /* Pas d'ennemis au tutoriel */ }

	public void avancerEtape()
	{
		this.etapeTuto++;
		this.tempsEtape = System.currentTimeMillis();
	}

	public boolean estEtapeTerminee(long delaiMs)
	{
		return System.currentTimeMillis() - this.tempsEtape >= delaiMs;
	}
}
