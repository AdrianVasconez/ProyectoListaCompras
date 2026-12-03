package com.example.proyectolistacompras;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class SpinnerImageAdapter extends BaseAdapter {
    private Context context;
    private String[] names;
    private int[] images;

    public SpinnerImageAdapter(Context context, String[] names, int[] images) {
        this.context = context;
        this.names = names;
        this.images = images;
    }

    @Override
    public int getCount() {
        return names.length;
    }

    @Override
    public Object getItem(int position) {
        return names[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    // Vista cuando el Spinner está cerrado (elemento seleccionado)
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return createItemView(position, convertView, parent);
    }

    // Vista de cada fila al abrir el desplegable (dropdown)
    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return createItemView(position, convertView, parent);
    }

    private View createItemView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.spinner_item, parent, false);
        }

        ImageView imageView = convertView.findViewById(R.id.ivSpinnerImage);
        TextView textView = convertView.findViewById(R.id.tvSpinnerText);

        imageView.setImageResource(images[position]);
        textView.setText(names[position]);

        return convertView;
    }
}