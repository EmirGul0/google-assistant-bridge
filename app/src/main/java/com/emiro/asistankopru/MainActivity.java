package com.emiro.asistankopru;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

// AppCompatActivity yerine daha hafif olan Activity'i kullanıyoruz
public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // MainActivity açıldığında, arka plan servisimizi (AssistantService) başlat
        Intent serviceIntent = new Intent(this, AssistantService.class);
        startService(serviceIntent);
        
        // Servisi başlattıktan sonra bu boş aktiviteyi hemen kapat
        finish(); 
    }
}