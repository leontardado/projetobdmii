package com.example.projetopdmii;

import android.content.Intent;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class DrawerHelper {

    public static void setupDrawer(final AppCompatActivity activity,
                                   final DrawerLayout drawerLayout,
                                   final NavigationView navigationView,
                                   Toolbar toolbar,
                                   int selectedItemId) {
        if (activity == null || drawerLayout == null || navigationView == null || toolbar == null) {
            return;
        }

        activity.setSupportActionBar(toolbar);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                activity, drawerLayout, toolbar,
                R.string.btn_voltar, R.string.btn_voltar
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        if (selectedItemId != 0) {
            navigationView.setCheckedItem(selectedItemId);
        }

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                drawerLayout.closeDrawer(GravityCompat.START);

                if (id == R.id.nav_home && !(activity instanceof MainActivity)) {
                    activity.startActivity(new Intent(activity, MainActivity.class));
                } else if (id == R.id.nav_quiz && !(activity instanceof QuizActivity)) {
                    activity.startActivity(new Intent(activity, QuizActivity.class));
                } else if (id == R.id.nav_player && !(activity instanceof Tela02)) {
                    activity.startActivity(new Intent(activity, Tela02.class));
                } else if (id == R.id.nav_slides && !(activity instanceof Activity3)) {
                    activity.startActivity(new Intent(activity, Activity3.class));
                } else if (id == R.id.nav_sobre && !(activity instanceof SobreActivity)) {
                    activity.startActivity(new Intent(activity, SobreActivity.class));
                }
                return true;
            }
        });
    }
}
