package com.example.luxe;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class ServiceAdapter extends ArrayAdapter<Service> {

    public ServiceAdapter(Context context, List<Service> services) {
        super(context, 0, services);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_service, parent, false);
        }

        Service service = getItem(position);
        TextView tvServiceName = convertView.findViewById(R.id.tvServiceName);
        TextView tvDescription = convertView.findViewById(R.id.tvDescription);
        TextView tvPrice = convertView.findViewById(R.id.tvPrice);

        tvServiceName.setText(service.getServiceName());
        tvDescription.setText(service.getDescription());
        tvPrice.setText(String.valueOf(service.getPrice()));

        return convertView;
    }
}
