package pl.superdarco.paneltv;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/** Panel TV v1.3 - z ekranu glownego: uruchamia usluge i od razu otwiera mape rodziny na calym ekranie. */
public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        startForegroundService(new Intent(this, PanelService.class).putExtra("mapa", true));
        finish();
    }
}
