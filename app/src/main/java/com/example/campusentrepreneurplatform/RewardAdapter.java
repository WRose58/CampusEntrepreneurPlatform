package com.example.campusentrepreneurplatform;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RewardAdapter extends RecyclerView.Adapter<RewardAdapter.ViewHolder> {

    private List<RewardModel> rewardList;
    private OnRedeemClickListener listener;

    public interface OnRedeemClickListener {
        void onRedeemClick(RewardModel reward);
    }

    public RewardAdapter(List<RewardModel> rewardList, OnRedeemClickListener listener) {
        this.rewardList = rewardList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_reward, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RewardModel reward = rewardList.get(position);
        holder.tvRewardName.setText(reward.getName());
        holder.tvRewardPoints.setText(reward.getPointsRequired() + " pts");
        holder.btnRedeem.setOnClickListener(v -> listener.onRedeemClick(reward));
    }

    @Override
    public int getItemCount() {
        return rewardList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvRewardName, tvRewardPoints;
        Button btnRedeem;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRewardName = itemView.findViewById(R.id.tvRewardName);
            tvRewardPoints = itemView.findViewById(R.id.tvRewardPoints);
            btnRedeem = itemView.findViewById(R.id.btnRedeem);
        }
    }
}
