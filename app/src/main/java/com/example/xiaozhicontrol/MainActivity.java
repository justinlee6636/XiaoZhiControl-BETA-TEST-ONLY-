package com.example.xiaozhicontrol;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    private LinearLayout root;
    private TextView status;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 32, 24, 24);
        root.setBackgroundColor(0xFFF4F6FA);

        TextView title = new TextView(this);
        title.setText("🤖 XiaoZhi Control");
        title.setTextSize(27);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(0xFF172033);
        root.addView(title);

        status = new TextView(this);
        status.setText("Status: Waiting for robot connection");
        status.setTextSize(16);
        status.setPadding(0, 22, 0, 18);
        root.addView(status);

        EditText ip = new EditText(this);
        ip.setHint("Robot IP address (example: 192.168.1.50)");
        ip.setSingleLine(true);
        root.addView(ip);

        Button check = new Button(this);
        check.setText("Save IP (demo)");
        root.addView(check);
        check.setOnClickListener(v -> {
            String value = ip.getText().toString().trim();
            status.setText(value.isEmpty()
                ? "Status: Enter an IP address first"
                : "Saved address: " + value + "\nDemo only — no robot API connected.");
        });

        TextView chatTitle = new TextView(this);
        chatTitle.setText("AI Chat");
        chatTitle.setTextSize(21);
        chatTitle.setTypeface(null, Typeface.BOLD);
        chatTitle.setPadding(0, 28, 0, 8);
        root.addView(chatTitle);

        EditText message = new EditText(this);
        message.setHint("Type a message to XiaoZhi...");
        root.addView(message);

        Button send = new Button(this);
        send.setText("Send demo message");
        root.addView(send);
        TextView reply = new TextView(this);
        reply.setText("Robot replies will appear here when the real AI service is connected.");
        reply.setPadding(0, 12, 0, 12);
        root.addView(reply);
        send.setOnClickListener(v -> {
            String text = message.getText().toString().trim();
            reply.setText(text.isEmpty() ? "Type a message first." :
                "Demo message: " + text + "\nNot sent to the physical robot yet.");
        });

        TextView note = new TextView(this);
        note.setText("\nStarter app only. Real chat, battery readings, Wi-Fi status and robot controls need the robot's firmware/API details.");
        note.setTextSize(13);
        note.setTextColor(0xFF596579);
        root.addView(note);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);
    }
}
