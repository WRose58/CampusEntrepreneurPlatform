package com.example.campusentrepreneurplatform;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PartnerAdapter extends RecyclerView.Adapter<PartnerAdapter.ViewHolder> {

    private List<PartnerModel> partnerList;
    private OnPartnerClickListener listener;

    public interface OnPartnerClickListener {
        void onSendRequestClick(PartnerModel partner);
    }

    public PartnerAdapter(List<PartnerModel> partnerList, OnPartnerClickListener listener) {
        this.partnerList = partnerList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_partner, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PartnerModel partner = partnerList.get(position);
        holder.tvPartnerName.setText(partner.getName());
        holder.btnSendRequest.setOnClickListener(v -> listener.onSendRequestClick(partner));
    }

    @Override
    public int getItemCount() {
        return partnerList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvPartnerName;
        Button btnSendRequest;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPartnerName = itemView.findViewById(R.id.tvPartnerName);
            btnSendRequest = itemView.findViewById(R.id.btnSendRequest);
        }
    }
}
