package com.yonatan.sonora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.yonatan.sonora.activities.LogReviewActivity;
import com.yonatan.sonora.activities.NotificationsActivity;
import com.yonatan.sonora.database.SonoraRepository;
import com.yonatan.sonora.fragments.DiscoverFragment;
import com.yonatan.sonora.fragments.FeedFragment;
import com.yonatan.sonora.fragments.ProfileFragment;
import com.yonatan.sonora.services.SonoraSyncService;
import com.yonatan.sonora.utils.SessionManager;

/**
 * Main activity managing bottom navigation bar with 5 destinations:
 * Home (Screen 1), Search (Screen 6), Log (Screen 3), Activity, and Profile (Screen 4).
 */
public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;
    private FrameLayout btnNotifications;
    private View badgeNotificationDot;

    private final FeedFragment homeFragment = new FeedFragment();
    private final DiscoverFragment searchFragment = new DiscoverFragment();
    private final ProfileFragment profileFragment = new ProfileFragment();

    private Fragment activeFragment = homeFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                int statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top;
                int navBarHeight = insets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
                v.setPadding(0, statusBarHeight, 0, 0);
                return insets;
            });
        }

        initViews();
        setupNavigation();
        startBackgroundSyncService();
    }

    private void initViews() {
        bottomNav = findViewById(R.id.bottom_navigation);
        btnNotifications = findViewById(R.id.btnNotifications);
        badgeNotificationDot = findViewById(R.id.badgeNotificationDot);

        if (btnNotifications != null) {
            btnNotifications.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, NotificationsActivity.class);
                startActivity(intent);
            });
        }
    }

    private void setupNavigation() {
        getSupportFragmentManager().beginTransaction()
                .add(R.id.fragment_container, profileFragment, "profile").hide(profileFragment)
                .add(R.id.fragment_container, searchFragment, "search").hide(searchFragment)
                .add(R.id.fragment_container, homeFragment, "home")
                .commit();

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                switchFragment(homeFragment);
                homeFragment.loadData();
                return true;
            } else if (id == R.id.nav_search) {
                switchFragment(searchFragment);
                return true;
            } else if (id == R.id.nav_log) {
                Intent intent = new Intent(MainActivity.this, LogReviewActivity.class);
                startActivity(intent);
                return false;
            } else if (id == R.id.nav_activity) {
                switchFragment(homeFragment);
                return true;
            } else if (id == R.id.nav_profile) {
                switchFragment(profileFragment);
                return true;
            }
            return false;
        });
    }

    private void switchFragment(Fragment target) {
        if (activeFragment != target) {
            getSupportFragmentManager().beginTransaction()
                    .hide(activeFragment)
                    .show(target)
                    .commit();
            activeFragment = target;
        }
    }

    private void startBackgroundSyncService() {
        try {
            Intent serviceIntent = new Intent(this, SonoraSyncService.class);
            serviceIntent.setAction(SonoraSyncService.ACTION_SYNC_NOW);
            startService(serviceIntent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        checkUnreadNotifications();
        if (activeFragment == homeFragment) {
            homeFragment.loadData();
        }
    }

    private void checkUnreadNotifications() {
        String userId = SessionManager.getInstance(this).getCurrentUserId();
        SonoraRepository.getInstance(this).getUserNotifications(userId, list -> {
            boolean hasUnread = false;
            if (list != null) {
                for (var item : list) {
                    if (!item.isRead()) {
                        hasUnread = true;
                        break;
                    }
                }
            }
            if (badgeNotificationDot != null) {
                badgeNotificationDot.setVisibility(hasUnread ? View.VISIBLE : View.GONE);
            }
        });
    }
}
