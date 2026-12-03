package com.example.proyectolistacompras;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

public class ShoppingListAdapter extends BaseAdapter {
    private Context context;
    private List<Item> items;

    public ShoppingListAdapter(Context context, List<Item> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Object getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_shopping, parent, false);
        }

        ImageView ivItemImage = convertView.findViewById(R.id.ivItemImage);
        TextView tvItemName = convertView.findViewById(R.id.tvItemName);
        TextView tvItemQuantity = convertView.findViewById(R.id.tvItemQuantity);
        Button btnDelete = convertView.findViewById(R.id.btnDelete);

        Item currentItem = items.get(position);

        ivItemImage.setImageResource(currentItem.getImageResId());
        tvItemName.setText(currentItem.getName());
        tvItemQuantity.setText(context.getString(R.string.label_quantity) + currentItem.getQuantity());

        btnDelete.setOnClickListener(v -> {
            items.remove(position);
            notifyDataSetChanged();
        });

        return convertView;
    }
}