package com.NBNSTIC.AmitJadhav.Raksha.Account;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.NBNSTIC.AmitJadhav.Raksha.Complaint;
import com.NBNSTIC.AmitJadhav.Raksha.ComplaintAdapter;
import com.NBNSTIC.AmitJadhav.Raksha.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class Warden extends AppCompatActivity implements ComplaintAdapter.OnResolveClickListener {

    private DatabaseReference databaseReference;
    private RecyclerView recyclerView;
    private ComplaintAdapter adapter;
    private List<Complaint> complaintList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.wardenlogin);

        databaseReference = FirebaseDatabase.getInstance().getReference();

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        complaintList = new ArrayList<>();
        adapter = new ComplaintAdapter(this, complaintList, this);
        recyclerView.setAdapter(adapter);

        // Fetch complaint data from Firebase and populate the layout
        fetchComplaints();
    }

    private void fetchComplaints() {
        databaseReference.child("Maintenance").child("Complaints").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                complaintList.clear();
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    Complaint complaint = snapshot.getValue(Complaint.class);
                    if (complaint != null && complaint.getStatus() == 0) { // Check if the status is 0
                        complaint.setId(snapshot.getKey()); // Set the ID
                        complaintList.add(complaint);
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Toast.makeText(Warden.this, "Failed to fetch complaints: " + databaseError.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onResolveClick(Complaint complaint) {
        if (complaint.getId() != null) {
            databaseReference.child("Maintenance").child("Complaints").child(complaint.getId()).child("status").setValue(1)
                    .addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if (task.isSuccessful()) {
                                Toast.makeText(Warden.this, "Complaint resolved", Toast.LENGTH_SHORT).show();
                                fetchComplaints(); // Refresh the list
                            } else {
                                Toast.makeText(Warden.this, "Failed to resolve complaint", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
        }
    }
}
