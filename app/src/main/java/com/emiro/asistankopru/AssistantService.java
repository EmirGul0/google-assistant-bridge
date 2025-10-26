package com.emiro.asistankopru;

import android.app.Service;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

import com.huawei.hms.wearable.MessageClient;
import com.huawei.hms.wearable.MessageEvent;
import com.huawei.hms.wearable.Wearable;

// Arka planda çalışacak servis
public class AssistantService extends Service implements MessageClient.OnMessageReceivedListener {

    private static final String TAG = "AssistantService";
    // Saat uygulamasında göndereceğimiz mesajla AYNI olmalı
    private static final String START_ASSISTANT_PATH = "/start_assistant";

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "Servis oluşturuldu, saat dinleyicisi ekleniyor...");
        // Servis oluştuğunda, Huawei Wearable API'ye "mesajları dinle" komutu ver
        Wearable.getMessageClient(this).addMessageListener(this);
    }

    @Override
    public void onMessageReceived(MessageEvent messageEvent) {
        Log.d(TAG, "Saat'ten mesaj alındı: " + messageEvent.getPath());
        
        // Gelen mesaj, bizim belirlediğimiz "asistanı başlat" mesajı mı?
        if (START_ASSISTANT_PATH.equals(messageEvent.getPath())) {
            // Evet, o mesaj gelmiş. Google Asistan'ı tetikle.
            Log.d(TAG, "Asistan tetikleniyor...");
            
            // Google Asistan'ı sesli komut modunda başlatan standart Intent
            Intent intent = new Intent(Intent.ACTION_VOICE_COMMAND);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            
            try {
                // Servis içinden bir aktivite başlatırken FLAG_ACTIVITY_NEW_TASK bayrağı şarttır
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                // Telefonda Google Asistan kurulu değilse veya devre dışıysa
                Log.e(TAG, "Google Asistan başlatılamadı.", e);
            }
        }
    }

    @Override
    public void onDestroy() {
        // Servis bir nedenle durdurulursa, dinleyiciyi de kaldıralım
        Wearable.getMessageClient(this).removeMessageListener(this);
        super.onDestroy();
    }

    // Bu servis bir "bound" servis olmadığından null dönebiliriz
    @Override
    public IBinder onBind(Intent intent) {
        return null; 
    }
}