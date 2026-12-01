package com.example.projetopdmii;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;

    private CardView cardFeaturedQuiz, cardHomePlayer, cardHomeSlides, cardHomeSobre;
    private Button btnHomeQuiz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.drawerLayoutHome), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        toolbar = findViewById(R.id.toolbarHome);
        drawerLayout = findViewById(R.id.drawerLayoutHome);
        navigationView = findViewById(R.id.navigationViewHome);

        DrawerHelper.setupDrawer(this, drawerLayout, navigationView, toolbar, R.id.nav_home);

        cardFeaturedQuiz = findViewById(R.id.cardFeaturedQuiz);
        cardHomePlayer = findViewById(R.id.cardHomePlayer);
        cardHomeSlides = findViewById(R.id.cardHomeSlides);
        cardHomeSobre = findViewById(R.id.cardHomeSobre);

        btnHomeQuiz = findViewById(R.id.btnHomeQuiz);

        if (cardFeaturedQuiz != null) cardFeaturedQuiz.setOnClickListener(this);
        if (cardHomePlayer != null) cardHomePlayer.setOnClickListener(this);
        if (cardHomeSlides != null) cardHomeSlides.setOnClickListener(this);
        if (cardHomeSobre != null) cardHomeSobre.setOnClickListener(this);

        if (btnHomeQuiz != null) btnHomeQuiz.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view == cardFeaturedQuiz || view == btnHomeQuiz) {
            startActivity(new Intent(this, QuizActivity.class));
        } else if (view == cardHomePlayer) {
            startActivity(new Intent(this, Tela02.class));
        } else if (view == cardHomeSlides) {
            startActivity(new Intent(this, Activity3.class));
        } else if (view == cardHomeSobre) {
            startActivity(new Intent(this, SobreActivity.class));
        }
    }
}