package com.example.PortfolioShowcase;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private static final String KEY_SHARED_COUNTER = "key_shared_counter";

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private View mainButtonsContainer;
    private View fragmentContainer;
    private int sharedCounter = 0;

    // -------------------------------------------------------------------------
    // ACTIVITY LIFECYCLE CALLBACKS
    // -------------------------------------------------------------------------

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d("MainActivity", "onCreate() [savedState=" + (savedInstanceState != null) + "]");
        setContentView(R.layout.activity_main);
        if (savedInstanceState != null) {
            sharedCounter = savedInstanceState.getInt(KEY_SHARED_COUNTER, 0);
        }

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        mainButtonsContainer = findViewById(R.id.main_buttons_container);
        fragmentContainer = findViewById(R.id.fragment_container);

        Button buttonHome = findViewById(R.id.button_home);
        Button buttonGuess = findViewById(R.id.button_guess);
        Button buttonSciFi = findViewById(R.id.button_scifi);
        Button buttonMadLibs = findViewById(R.id.button_madlibs);

        if (buttonHome != null) {
            buttonHome.setOnClickListener(v -> navigateToTool(R.id.nav_home));
        }

        if (buttonGuess != null) {
            buttonGuess.setOnClickListener(v -> navigateToTool(R.id.nav_guess_number));
        }

        if (buttonSciFi != null) {
            buttonSciFi.setOnClickListener(v -> navigateToTool(R.id.nav_lan_scanner));
        }

        if (buttonMadLibs != null) {
            buttonMadLibs.setOnClickListener(v -> navigateToTool(R.id.nav_lifecycle_demo));
        }

        // Handle back press to return to main buttons view if a fragment is open
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else if (fragmentContainer != null && fragmentContainer.getVisibility() == View.VISIBLE) {
                    showMainButtonsView();
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    // -------------------------------------------------------------------------
    // OPTIONS MENU & NAVIGATION DRAWER
    // -------------------------------------------------------------------------

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_credits) {
            Intent intent = new Intent(MainActivity.this, CreditsActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
        navigateToTool(menuItem.getItemId());
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    public int getSharedCounter() {
        return sharedCounter;
    }

    public int incrementSharedCounter() {
        sharedCounter++;
        return sharedCounter;
    }

    /**
     * Centralized navigation method so both the Nav Drawer and MainActivity buttons
     * swap Fragments and highlight the active menu item consistently.
     */
    public void navigateToTool(int menuItemId) {
        if (menuItemId == R.id.nav_home) {
            loadFragment(new HomeFragment(), "Home Dashboard");
            navigationView.setCheckedItem(R.id.nav_home);
        } else if (menuItemId == R.id.nav_guess_number) {
            loadFragment(new GuessNumberFragment(), "Guess the Number");
            navigationView.setCheckedItem(R.id.nav_guess_number);
        } else if (menuItemId == R.id.nav_lan_scanner) {
            loadFragment(new SciFiNameFragment(), "Sci-Fi Name Generator");
            navigationView.setCheckedItem(R.id.nav_lan_scanner);
        } else if (menuItemId == R.id.nav_lifecycle_demo) {
            loadFragment(new MadLibsFragment(), "Mad Libs");
            navigationView.setCheckedItem(R.id.nav_lifecycle_demo);
        }
    }

    private void loadFragment(Fragment fragment, String title) {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(title);
        }
        if (mainButtonsContainer != null) {
            mainButtonsContainer.setVisibility(View.GONE);
        }
        if (fragmentContainer != null) {
            fragmentContainer.setVisibility(View.VISIBLE);
        }
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    private void showMainButtonsView() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.app_name);
        }
        if (fragmentContainer != null) {
            fragmentContainer.setVisibility(View.GONE);
        }
        if (mainButtonsContainer != null) {
            mainButtonsContainer.setVisibility(View.VISIBLE);
        }
    }
}
