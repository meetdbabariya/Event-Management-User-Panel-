package com.example.festivehub3;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EventDetailActivity extends AppCompatActivity {
    TextView title, desc, date, location;
    Button btnJoin;
    ImageView qrImage;
    DBHelper db;
    int eventId, userId = 1; // Assume logged in user ID = 1

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_detail);
        title = findViewById(R.id.tvTitle);
        desc = findViewById(R.id.tvDesc);
        date = findViewById(R.id.tvDate);
        location = findViewById(R.id.tvLocation);
        btnJoin = findViewById(R.id.btnJoin);
        qrImage = findViewById(R.id.qrImage);

        db = new DBHelper(this);
        eventId = getIntent().getIntExtra("event_id", -1);
        EventModel event = db.getAllEvents().stream().filter(e -> e.eventId == eventId).findFirst().get();

        title.setText(event.title);
        desc.setText(event.description);
        date.setText(event.date);
        location.setText(event.location);

        btnJoin.setOnClickListener(v -> {
            db.registerUserToEvent(userId, eventId);
            generateQR();
        });

//        generateQR(); // Attempt to show QR if already joined
    }

    private void generateQR() {
        Bitmap bitmap = QRGenerator.generateQRCode("user:" + userId + "|event:" + eventId);
        if (bitmap != null) qrImage.setImageBitmap(bitmap);
    }
}
