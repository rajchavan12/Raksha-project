package com.NBNSTIC.AmitJadhav.Raksha;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ComplaintAdapter extends RecyclerView.Adapter<ComplaintAdapter.ComplaintViewHolder> {

    private Context context;
    private List<Complaint> complaintList;
    private OnResolveClickListener resolveClickListener;

    public ComplaintAdapter(Context context, List<Complaint> complaintList, OnResolveClickListener resolveClickListener) {
        this.context = context;
        this.complaintList = complaintList;
        this.resolveClickListener = resolveClickListener;
    }

    @NonNull
    @Override
    public ComplaintViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_complaint, parent, false);
        return new ComplaintViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ComplaintViewHolder holder, int position) {
        Complaint complaint = complaintList.get(position);
        holder.complainTitle.setText(complaint.getComplainTitle());
        holder.complainUsername.setText(complaint.getComplainUsername());
        holder.complainType.setText(complaint.getComplainType());
        holder.complainHostel.setText(complaint.getComplainHostel());
        holder.complainHouseNo.setText(complaint.getComplainHouseNo());
        holder.resolveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resolveClickListener.onResolveClick(complaint);
            }
        });
    }

    @Override
    public int getItemCount() {
        return complaintList.size();
    }

    public static class ComplaintViewHolder extends RecyclerView.ViewHolder {

        TextView complainTitle, complainUsername, complainType, complainHostel, complainHouseNo;
        Button resolveButton;

        public ComplaintViewHolder(@NonNull View itemView) {
            super(itemView);
            complainTitle = itemView.findViewById(R.id.complainTitle);
            complainUsername = itemView.findViewById(R.id.complainUsername);
            complainType = itemView.findViewById(R.id.complainType);
            complainHostel = itemView.findViewById(R.id.complainHostel);
            complainHouseNo = itemView.findViewById(R.id.complainHouseNo);
            resolveButton = itemView.findViewById(R.id.resolveButton);
        }
    }

    public interface OnResolveClickListener {
        void onResolveClick(Complaint complaint);
    }
}
