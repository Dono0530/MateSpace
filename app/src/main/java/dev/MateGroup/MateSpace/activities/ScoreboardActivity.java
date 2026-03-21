package dev.MateGroup.MateSpace.activities;

import android.os.Bundle;

import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import dev.MateGroup.MateSpace.R;
import dev.MateGroup.MateSpace.Saves.Save;

public class ScoreboardActivity extends AppCompatActivity
{

	private TextView txtScoreMax;
	private TextView txtScoreMoy;
	private TextView txtLastScore;

	private TextView txtNbPlayed;
	private TextView txtTimePlayed;

	private Button   btnRetour;

	@Override
	protected void onCreate( Bundle savedInstanceState )
	{
		super.onCreate( savedInstanceState           );
		setContentView( R.layout.activity_scoreboard );

		/*╔════════════════════════╗*/
		/*║   Catégorie Scores     ║*/
		/*╚════════════════════════╝*/
		this.txtScoreMax   = findViewById( R.id.txtScoreMax   );
		this.txtScoreMoy   = findViewById( R.id.txtScoreMoy   );
		this.txtLastScore  = findViewById( R.id.txtLastScore  );

		/*╔════════════════════════╗*/
		/*║   Catégorie Parties    ║*/
		/*╚════════════════════════╝*/
		this.txtNbPlayed   = findViewById( R.id.txtNbPlayed   );
		this.txtTimePlayed = findViewById( R.id.txtTimePlayed );

		this.btnRetour     = findViewById( R.id.btnRetour  );
		this.btnRetour .setOnClickListener( v -> this.finish() );

		this.txtScoreMax .setText( "Score Max : "     + Save.loadScoreMax(this) );
		this.txtScoreMoy .setText( "Score Moy : "     + Save.loadScoreMoy(this) );
		this.txtLastScore.setText( "Dernier Score : " + Save.loadScore   (this) );

		this.txtNbPlayed.setText( "Nombre de parties jouées : " + Save.loadNbGames(this) );

		int TempsJeux = Save.loadTimePlayed(this);
		if (TempsJeux > 60)
		{
			int heures = TempsJeux / 60;
			int minutes = TempsJeux % 60;
			this.txtTimePlayed.setText( "Temps de jeu : " + heures + "h " + minutes + "min" );
		}
		this.txtTimePlayed.setText( "Temps de jeu : " + Save.loadTimePlayed(this) + "s" );

	}
}