package dev.MateGroup.MateSpace.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import dev.MateGroup.MateSpace.R;
import dev.MateGroup.MateSpace.Saves.Save;
import dev.MateGroup.MateSpace.settings.Settings;

public class SettingsActivity extends AppCompatActivity
{
	private TextView    txtViewFPSMax;


	@Override
	protected void onCreate( Bundle savedInstanceState )
	{
		super.onCreate      ( savedInstanceState         );
		EdgeToEdge.enable   ( this   );
		super.setContentView( R.layout.activity_settings );

		/*╔════════════════════════╗*/
		/*║   Attributs            ║*/
		/*╚════════════════════════╝*/
		RadioButton radioMouv1 = findViewById( R.id.RadioMouv1 );
		RadioButton radioMouv2 = findViewById( R.id.RadioMouv2 );
		SeekBar     seekBarFPS = findViewById( R.id.SeekBarFPS );
		Button      btnRetour  = findViewById( R.id.btnRetour  );

		this.txtViewFPSMax     = findViewById( R.id.FPSMax     );

		if (! Settings.getUtiliserGyro() ) { radioMouv1.setChecked( true ); }
		else                               { radioMouv2.setChecked( true ); }


		seekBarFPS.setProgress( Settings.getFPS() );
		this.txtViewFPSMax.setText( getString( R.string.CategFPS, Settings.getFPS() ) );


		radioMouv1.setOnClickListener( v -> Save.saveGyro( this, false ) );
		radioMouv2.setOnClickListener( v -> Save.saveGyro( this, true )  );
		btnRetour.setOnClickListener ( v -> this.finish()                             );

		seekBarFPS.setOnSeekBarChangeListener( new SeekBar.OnSeekBarChangeListener()
		{
			@Override
			public void onProgressChanged( SeekBar seekBar, int progress, boolean fromUser )
			{
				SettingsActivity.this.txtViewFPSMax.setText( getString( R.string.CategFPS, progress ) );
				Save.saveFPS( SettingsActivity.this, progress );
			}
			@Override
			public void onStartTrackingTouch( SeekBar seekBar ) {}

			@Override
			public void onStopTrackingTouch( SeekBar seekBar ) {}
		} );

		/*╔════════════════════════╗*/
		/*║   Gestion Padding      ║*/
		/*╚════════════════════════╝*/
		ViewCompat.setOnApplyWindowInsetsListener( findViewById( R.id.bottom_sheet ), ( v, insets) ->
		{
			Insets systemBars = insets.getInsets( WindowInsetsCompat.Type.systemBars() );
			v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), systemBars.bottom);
			return insets;
		} );
	}
}
