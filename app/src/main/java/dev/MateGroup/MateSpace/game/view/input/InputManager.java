package dev.MateGroup.MateSpace.game.view.input;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

import dev.MateGroup.MateSpace.interfaces.IControllerForInput;
import dev.MateGroup.MateSpace.settings.Settings;

public class InputManager implements SensorEventListener
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private IControllerForInput ctlr;
	private boolean        utiliserGyro;
	private SensorManager  sensorManager;
	private Sensor         gyroscope;
	private boolean        gyroEnregistre;

	// Swipe
	private float touchX;
	private float touchY;

	private static final float SENSIBILITE_GYRO = 12f; // rad/s → px
	private static final float VAISSEAU_RAYON    = 60f;  // rayon du vaisseau pour les limites

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public InputManager( IControllerForInput ctlr, Context context )
	{
		this.ctlr         = ctlr;
		this.utiliserGyro = Settings.getUtiliserGyro();

		this.sensorManager = ( SensorManager ) context.getSystemService(Context.SENSOR_SERVICE);
		this.gyroscope     = this.sensorManager == null ? null : this.sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE);
		this.gyroEnregistre = false;

		this.activerGyro();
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
		if ( !this.utiliserGyro ) { this.ctlr.bougerSpaceship(this.limiterPositionX(x), this.ctlr.getSpaceshipY()); }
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

		//this.ctlr.bougerSpaceship(newX, newY);
		this.ctlr.bougerSpaceship(newX, this.ctlr.getSpaceshipY());
	}

	@Override
	public void onAccuracyChanged( Sensor sensor, int accuracy ) {}

	public void activerGyro()
	{
		this.utiliserGyro = Settings.getUtiliserGyro();
		if ( !this.utiliserGyro || this.sensorManager == null || this.gyroscope == null || this.gyroEnregistre ) { return; }

		this.gyroEnregistre = this.sensorManager.registerListener(this, this.gyroscope, SensorManager.SENSOR_DELAY_GAME);
	}

	public void desactiverGyro()
	{
		if ( this.sensorManager == null || !this.gyroEnregistre ) { return; }

		this.sensorManager.unregisterListener(this);
		this.gyroEnregistre = false;
	}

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
	public void liberer() { this.desactiverGyro(); }

	/*╔════════════════════════╗*/
	/*║   Getters              ║*/
	/*╚════════════════════════╝*/
	public float getTouchX()      { return this.touchX;      }
	public float getTouchY()      { return this.touchY;       }
}
