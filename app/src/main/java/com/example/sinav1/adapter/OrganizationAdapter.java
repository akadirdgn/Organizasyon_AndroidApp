package com.example.sinav1.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

import com.example.sinav1.R;
import com.example.sinav1.entity.Organization;

public class OrganizationAdapter extends RecyclerView.Adapter<OrganizationAdapter.MyViewHolder> {

    private List<Organization> orgList;
    private ItemClickListener clickListener;

    // Constructor: Hem listeyi hem de tıklama olayını alıyor
    public OrganizationAdapter(List<Organization> orgList, ItemClickListener clickListener) {
        this.orgList = orgList;
        this.clickListener = clickListener;
    }

    public void setOrgList(List<Organization> orgList) {
        this.orgList = orgList;
        notifyDataSetChanged();
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_org, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        Organization org = orgList.get(position);
        holder.tvName.setText(org.name);
        holder.tvUnit.setText(org.unit);
        holder.tvDesc.setText(org.description);

        // Satıra tıklanınca MainActivity'e haber ver
        holder.itemView.setOnClickListener(v -> {
            clickListener.onItemClick(org);
        });
    }

    @Override
    public int getItemCount() {
        return orgList == null ? 0 : orgList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvUnit, tvDesc;
        public MyViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvRowName);
            tvUnit = itemView.findViewById(R.id.tvRowUnit);
            tvDesc = itemView.findViewById(R.id.tvRowDesc);
        }
    }

    // Tıklama arayüzü
    public interface ItemClickListener {
        void onItemClick(Organization org);
    }
}
