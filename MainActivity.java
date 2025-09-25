package com.example.fragmenu;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {



        BottomNavigationView bottomNavigation;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            bottomNavigation = findViewById(R.id.bottom_navigation);
            loadFragment(new HomeFragment());

            bottomNavigation.setOnItemSelectedListener(item -> {
                Fragment fragment = null;
                switch (item.getItemId()) {
                    case R.id.nav_home:
                        fragment = new homeFragment();
                        break;
                    case R.id.nav_dash:
                        fragment = new dashFragment();
                        break;
                    case R.id.nav_exit:
                        fragment = new exitFragment();
                        break;
                }
                if (fragment != null) {
                    loadFragment(fragment);
                }
                return true;
            });
        }

        private void loadFragment(Fragment fragment) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
        }
    }
