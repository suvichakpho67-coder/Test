package com.example.test;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ChatActivity extends AppCompatActivity {

    EditText edtMate, edtMessage;
    Button btnSend;
    ListView chatListView;

    ArrayList<Chat> chatList;
    ArrayAdapter<String> chatAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        edtMate = findViewById(R.id.edtMate);
        edtMessage = findViewById(R.id.edtMessage);
        btnSend = findViewById(R.id.btnSend);
        chatListView = findViewById(R.id.chatListView);

        chatList = new ArrayList<>();
        chatAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1);
        chatListView.setAdapter(chatAdapter);

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String mate = edtMate.getText().toString().trim();
                String message = edtMessage.getText().toString().trim();

                if (!mate.isEmpty() && !message.isEmpty()) {
                    Chat chat = new Chat(mate, message);
                    chatList.add(chat);
                    chatAdapter.add(chat.toString());

                    edtMessage.setText("");  // เคลียร์ข้อความ
                } else {
                    Toast.makeText(ChatActivity.this, "กรุณากรอกทั้งชื่อเพื่อนและข้อความ", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}