package com.example.luxe;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdminRoomManagementActivity extends AppCompatActivity implements RoomAdapter.OnRoomActionListener {

    private RecyclerView recyclerViewRooms;
    private Button btnAddRoom;
    private RoomDatabaseHelper dbHelper;
    private RoomAdapter roomAdapter;
    private List<Room> roomList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_room_management);

        recyclerViewRooms = findViewById(R.id.recyclerViewRooms);
        btnAddRoom = findViewById(R.id.btnAddRoom);

        dbHelper = new RoomDatabaseHelper(this);
        roomList = dbHelper.getAllRooms();
        roomAdapter = new RoomAdapter(roomList, this);

        recyclerViewRooms.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewRooms.setAdapter(roomAdapter);

        btnAddRoom.setOnClickListener(v -> openRoomDialog(null));
    }

    @Override
    public void onEditRoom(Room room) {
        openRoomDialog(room);
    }

    @Override
    public void onDeleteRoom(Room room) {
        dbHelper.deleteRoom(room.getId());
        refreshRoomList();
    }

    private void openRoomDialog(Room room) {
        // Create the dialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_add_edit_room, null);
        builder.setView(view);

        // Initialize dialog views
        EditText etRoomName = view.findViewById(R.id.etRoomName);
        EditText etRoomDescription = view.findViewById(R.id.etRoomDescription);
        EditText etRoomPrice = view.findViewById(R.id.etRoomPrice);
        Button btnSaveRoom = view.findViewById(R.id.btnSaveRoom);

        // Pre-fill data if editing
        if (room != null) {
            etRoomName.setText(room.getName());
            etRoomDescription.setText(room.getDescription());
            etRoomPrice.setText(String.valueOf(room.getPrice()));
        }

        // Show the dialog
        AlertDialog dialog = builder.create();
        dialog.show();

        // Save button click listener
        btnSaveRoom.setOnClickListener(v -> {
            String name = etRoomName.getText().toString().trim();
            String description = etRoomDescription.getText().toString().trim();
            String priceStr = etRoomPrice.getText().toString().trim();

            if (name.isEmpty() || description.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            double price;
            try {
                price = Double.parseDouble(priceStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid price", Toast.LENGTH_SHORT).show();
                return;
            }

            if (room == null) {
                // Add new room
                Room newRoom = new Room(0, name, description, price);
                if (dbHelper.addRoom(newRoom)) {
                    Toast.makeText(this, "Room added successfully", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Failed to add room", Toast.LENGTH_SHORT).show();
                }
            } else {
                // Update existing room
                room.setName(name);
                room.setDescription(description);
                room.setPrice(price);
                if (dbHelper.updateRoom(room)) {
                    Toast.makeText(this, "Room updated successfully", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Failed to update room", Toast.LENGTH_SHORT).show();
                }
            }

            dialog.dismiss();
            refreshRoomList();
        });
    }

    private void refreshRoomList() {
        roomList.clear();
        roomList.addAll(dbHelper.getAllRooms());
        roomAdapter.notifyDataSetChanged();
    }

}
