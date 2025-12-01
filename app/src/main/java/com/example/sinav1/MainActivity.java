package com.example.sinav1;

import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.example.sinav1.adapter.OrganizationAdapter;
import com.example.sinav1.database.AppDatabase;
import com.example.sinav1.databinding.ActivityMainBinding;
import com.example.sinav1.entity.Organization;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private AppDatabase db;
    private OrganizationAdapter adapter;

    // Listeden seçilen kaydın ID'sini burada tutacağız
    private int selectedId = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        db = AppDatabase.getDbInstance(this);

        // 1. RecyclerView Kurulumu
        binding.recyclerViewOrg.setLayoutManager(new LinearLayoutManager(this));

        // Adapter'ı tanımla ve TIKLAMA olayını yaz
        adapter = new OrganizationAdapter(null, new OrganizationAdapter.ItemClickListener() {
            @Override
            public void onItemClick(Organization org) {
                // Listede bir şeye tıklanınca:
                // 1. Bilgileri yukarıdaki kutulara doldur
                binding.etOrgName.setText(org.name);
                binding.etDescription.setText(org.description);
                binding.etUnit.setText(org.unit);

                // 2. ID'yi hafızaya al (Güncelleme ve Silme için lazım)
                selectedId = org.id;

                Toast.makeText(MainActivity.this, "Seçildi: " + org.name, Toast.LENGTH_SHORT).show();
            }
        });
        binding.recyclerViewOrg.setAdapter(adapter);

        // Uygulama açılınca listeyi yükle
        loadData();

        // --- EKLE ---
        binding.btnEkle.setOnClickListener(v -> {
            String name = binding.etOrgName.getText().toString();
            String desc = binding.etDescription.getText().toString();
            String unit = binding.etUnit.getText().toString();

            if (!name.isEmpty() && !desc.isEmpty()) {
                Organization newOrg = new Organization(name, desc, unit);
                db.organizationDao().insertOrg(newOrg);
                clearInputs(); // Kutuları temizle
                loadData(); // Listeyi yenile
            }
        });

        // --- GÜNCELLE ---
        binding.btnGuncelle.setOnClickListener(v -> {
            if (selectedId == 0) {
                Toast.makeText(this, "Lütfen listeden bir kayıt seçin!", Toast.LENGTH_SHORT).show();
                return;
            }

            String name = binding.etOrgName.getText().toString();
            String desc = binding.etDescription.getText().toString();
            String unit = binding.etUnit.getText().toString();

            Organization org = new Organization(name, desc, unit);
            org.id = selectedId; // ID'yi veriyoruz ki Room güncelleme olduğunu anlasın

            db.organizationDao().updateOrg(org);

            Toast.makeText(this, "Güncellendi", Toast.LENGTH_SHORT).show();
            clearInputs();
            loadData();
        });

        // --- SİL ---
        binding.btnSil.setOnClickListener(v -> {
            if (selectedId == 0) {
                Toast.makeText(this, "Lütfen listeden bir kayıt seçin!", Toast.LENGTH_SHORT).show();
                return;
            }

            Organization org = new Organization();
            org.id = selectedId; // Sadece ID bilsek silmek için yeterli

            db.organizationDao().deleteOrg(org);

            Toast.makeText(this, "Silindi", Toast.LENGTH_SHORT).show();
            clearInputs();
            loadData();
        });
    }

    private void loadData() {
        List<Organization> list = db.organizationDao().getAllOrgs();
        adapter.setOrgList(list);
    }

    private void clearInputs() {
        binding.etOrgName.setText("");
        binding.etDescription.setText("");
        binding.etUnit.setText("");
        selectedId = 0; // Seçimi sıfırla
    }
}