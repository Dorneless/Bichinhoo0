package com.example.bichinho;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Bichinho meuPet;
    private TextView textoHumor;
    private ImageView imagemPet;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textoHumor = findViewById(R.id.txtHumor);
        imagemPet = findViewById(R.id.imgPet);

        meuPet = new Bichinho();

        atualizarTela();
    }

    public void acaoAlimentar(View view) {
        meuPet.comer();
        atualizarTela();
    }

    public void acaoBrincar(View view) {
        meuPet.brincar();
        atualizarTela();
    }

    private void atualizarTela() {
        String humor = meuPet.obterHumor();
        textoHumor.setText(getString(R.string.txt_humor, humor));

        if (humor.equals(getString(R.string.humor_fome))) {
            imagemPet.setImageResource(R.drawable.img_2);
        } else if (humor.equals(getString(R.string.humor_feliz))) {
            imagemPet.setImageResource(R.drawable.img_1);
        } else {
            imagemPet.setImageResource(R.drawable.img);
        }
    }
}