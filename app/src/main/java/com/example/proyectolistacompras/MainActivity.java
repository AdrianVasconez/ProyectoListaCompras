package com.example.proyectolistacompras;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import android.view.ContextMenu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerCategory;
    private EditText etItemName;
    private EditText etItemQuantity;
    private Button btnAddItem;
    private ListView listViewShopping;

    private List<Item> shoppingList;
    private ShoppingListAdapter adapter;

    // Categorías e iconos integrados de Android para el Spinner (puedes cambiarlos por tus propios R.drawable)
    private int[] categoryImages = {
            android.R.drawable.ic_menu_crop,
            android.R.drawable.ic_menu_compass,
            android.R.drawable.ic_menu_agenda,
            android.R.drawable.ic_menu_manage,
            android.R.drawable.ic_menu_gallery
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Referenciar vistas
        spinnerCategory = findViewById(R.id.spinnerCategory);
        etItemName = findViewById(R.id.etItemName);
        etItemQuantity = findViewById(R.id.etItemQuantity);
        btnAddItem = findViewById(R.id.btnAddItem);
        listViewShopping = findViewById(R.id.listViewShopping);

        // 2. Configurar el Spinner con imágenes
        String[] categoryNames = getResources().getStringArray(R.array.categories);

        SpinnerImageAdapter spinnerAdapter = new SpinnerImageAdapter(this, categoryNames, categoryImages);
        spinnerCategory.setAdapter(spinnerAdapter);

        // 3. Inicializar lista y adaptador del ListView
        shoppingList = new ArrayList<>();
        adapter = new ShoppingListAdapter(this, shoppingList);
        listViewShopping.setAdapter(adapter);

        // 4. Configurar el botón de añadir
        btnAddItem.setOnClickListener(v -> addItemToList());

        // 5. Registrar el ListView para el menú contextual
        registerForContextMenu(listViewShopping);
    }

    private void addItemToList() {
        String name = etItemName.getText().toString().trim();
        String quantity = etItemQuantity.getText().toString().trim();

        if (name.isEmpty() || quantity.isEmpty()) {
            Toast.makeText(this, getString(R.string.toast_empty_fields), Toast.LENGTH_SHORT).show();
        }

        // Obtener la imagen seleccionada actualmente en el Spinner
        int selectedPosition = spinnerCategory.getSelectedItemPosition();
        int selectedImage = categoryImages[selectedPosition];

        // Añadir el artículo y refrescar la lista
        shoppingList.add(new Item(name, quantity, selectedImage));
        adapter.notifyDataSetChanged();

        // Limpiar los campos de texto
        etItemName.setText("");
        etItemQuantity.setText("");
    }
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        int id = item.getItemId();

        if (id == R.id.context_add) {
            // Añade el artículo que esté escrito en los EditText (o avisa si están vacíos)
            addItemToList();
            return true;
        } else if (id == R.id.context_delete) {
            // Elimina exactamente la fila sobre la que se mantuvo pulsado
            shoppingList.remove(info.position);
            adapter.notifyDataSetChanged();
            Toast.makeText(this, getString(R.string.toast_item_deleted), Toast.LENGTH_SHORT).show();
        }

        return super.onContextItemSelected(item);
    }
}