package dev.MateGroup.MateSpace.game.model.ui;

public class GameUI
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private int    score;
	private String message;
	private boolean afficherMessage;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public GameUI()
	{
		this.score             = 0;
		this.message           = "";
		this.afficherMessage   = false;
	}

	/*╔════════════════════════╗*/
	/*║   Getters/Setters      ║*/
	/*╚════════════════════════╝*/
	public int     getScore           () { return this.score;             }
	public String  getMessage         () { return this.message;           }
	public boolean estAfficherMessage()  { return this.afficherMessage;   }

	public void setScore            ( int     score            ) { this.score            = score;            }
	public void setMessage          ( String  message          ) { this.message          = message;          }
	public void setAfficherMessage  ( boolean afficherMessage  ) { this.afficherMessage  = afficherMessage;  }

	/*╔════════════════════════╗*/
	/*║   Méthodes             ║*/
	/*╚════════════════════════╝*/
	public void incrementerScore( int points )
	{
		this.score += points;
	}
}
