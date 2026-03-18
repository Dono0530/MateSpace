package dev.MateGroup.MateSpace.game.view.input;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

import dev.MateGroup.MateSpace.settings.Settings;

public class InputManager implements SensorEventListener
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private dev.MateGroup.MateSpace.interfaces.IInputController ctlr;
	private boolean                                             utiliserGyro;
	private SensorManager  sensorManager;

	// Swipe
	private float touchX;
	private float touchY;

	private static final float SENSIBILITE_GYRO = 12f; // rad/s → px
	private static final float VAISSEAU_RAYON    = 60f;  // rayon du vaisseau pour les limites

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public InputManager( dev.MateGroup.MateSpace.interfaces.IInputController ctlr, Context context )
	{
		this.ctlr         = ctlr;
		this.utiliserGyro = Settings.getUtiliserGyro();

		this.sensorManager = ( SensorManager ) context.getSystemService(Context.SENSOR_SERVICE);

		if ( this.utiliserGyro && this.sensorManager != null )
		{
			Sensor gyroscope = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE);
			if ( gyroscope != null ) {sensorManager.registerListener(this, gyroscope, SensorManager.SENSOR_DELAY_GAME);}
		}
	}

	/*╔════════════════════════╗*/
	/*║   Touch (swipe)        ║*/
	/*╚════════════════════════╝*/
	public boolean onTouchDown( float x, float y )
	{
		this.touchX = x;
		this.touchY = y;
		return true;
	}

	public boolean onTouchMove( float x, float y )
	{
		this.touchX = x;
		this.touchY = y;
		if ( !this.utiliserGyro ) { this.ctlr.bougerSpaceship(this.limiterPositionX(x), y); }
		return true;
	}

	/*╔════════════════════════╗*/
	/*║   Gyroscope            ║*/
	/*╚════════════════════════╝*/
	@Override
	public void onSensorChanged( SensorEvent event )
	{
		if ( !this.utiliserGyro )                              { return; }
		if ( event.sensor.getType() != Sensor.TYPE_GYROSCOPE ) { return; }

		// event.values[0] = rotation axe X (haut/bas du tel → déplace Y)
		// event.values[1] = rotation axe Y (gauche/droite du tel → déplace X)
		float deltaX = event.values[1] * InputManager.SENSIBILITE_GYRO;
		float deltaY = event.values[0] * InputManager.SENSIBILITE_GYRO;

		float newX = this.limiterPositionX(this.ctlr.getSpaceshipX() + deltaX);
		float newY = this.ctlr.getSpaceshipY() + deltaY;

		this.ctlr.bougerSpaceship(newX, newY);
	}

	@Override
	public void onAccuracyChanged( Sensor sensor, int accuracy ) {}

	/*╔════════════════════════╗*/
	/*║   Limitation positions ║*/
	/*╚════════════════════════╝*/
	private float limiterPositionX( float x )
	{
		return Math.max( InputManager.VAISSEAU_RAYON, Math.min( x, this.ctlr.getScreenWidth() - InputManager.VAISSEAU_RAYON ) );
	}


	/*╔════════════════════════╗*/
	/*║   Libération           ║*/
	/*╚════════════════════════╝*/
	public void liberer()
	{
		if ( this.sensorManager != null ) { this.sensorManager.unregisterListener(this); }
	}

	/*╔════════════════════════╗*/
	/*║   Getters              ║*/
	/*╚════════════════════════╝*/
	public float getTouchX()      { return this.touchX;      }
	public float getTouchY()      { return this.touchY;       }
}
