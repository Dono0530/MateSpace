package dev.MateGroup.MateSpace.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import dev.MateGroup.MateSpace.R;
import dev.MateGroup.MateSpace.Saves.Save;
import dev.MateGroup.MateSpace.settings.Settings;

public class SettingsActivity extends AppCompatActivity
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	private RadioButton radioMouv1;
	private RadioButton radioMouv2;
	private SeekBar     seekBarFPS;
	private TextView    txtViewFPSMax;
	private Button      btnRetour;


	@Override
	protected void onCreate( Bundle savedInstanceState )
	{
		super.onCreate( savedInstanceState );
		setContentView( R.layout.activity_settings );

		this.radioMouv1    = findViewById( R.id.RadioMouv1 );
		this.radioMouv2    = findViewById( R.id.RadioMouv2 );
		this.seekBarFPS    = findViewById( R.id.SeekBarFPS );
		this.txtViewFPSMax = findViewById( R.id.FPSMax     );
		this.btnRetour     = findViewById( R.id.btnRetour  );

		if (! Settings.getUtiliserGyro() ) { this.radioMouv1.setChecked( true ); }
		else                               { this.radioMouv2.setChecked( true ); }


		this.seekBarFPS.setProgress( Settings.getFPS()  );
		this.txtViewFPSMax.setText( getString( R.string.CategFPS, Settings.getFPS() ) );


		this.radioMouv1.setOnClickListener( v -> Save.saveGyro( this, false ) );
		this.radioMouv2.setOnClickListener( v -> Save.saveGyro( this, true ) );
		this.btnRetour .setOnClickListener( v -> this.finish() );

		this.seekBarFPS.setOnSeekBarChangeListener( new SeekBar.OnSeekBarChangeListener()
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
	}
}
