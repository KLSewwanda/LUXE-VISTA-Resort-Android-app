package com.example.luxe;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class PurchaseAdapter extends BaseAdapter {

    private Context context;
    private List<Purchase> purchases;

    public PurchaseAdapter(Context context, List<Purchase> purchases) {
        this.context = context;
        this.purchases = purchases;
    }

    @Override
    public int getCount() {
        return purchases.size();
    }

    @Override
    public Object getItem(int position) {
        return purchases.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_purchase, parent, false);
        }

        Purchase purchase = purchases.get(position);

        TextView tvServiceName = convertView.findViewById(R.id.tvServiceName);
        TextView tvPrice = convertView.findViewById(R.id.tvPrice);
        TextView tvDate = convertView.findViewById(R.id.tvDate);

        tvServiceName.setText(purchase.getServiceName());
        tvPrice.setText("$" + purchase.getPrice());
        tvDate.setText(purchase.getDate());

        return convertView;
    }
}
