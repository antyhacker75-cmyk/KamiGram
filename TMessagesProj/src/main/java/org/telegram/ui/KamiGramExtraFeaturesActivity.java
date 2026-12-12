package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.HeaderCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Cells.TextInfoPrivacyCell;

public class KamiGramExtraFeaturesActivity extends BaseFragment {

    private SharedPreferences preferences;

    @Override
    public View createView(Context context) {
        preferences = MessagesController.getMainSettings(currentAccount);

        actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        actionBar.setTitle("KamiGram Extra Features");
        actionBar.setAllowOverlayTitle(true);
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                }
            }
        });

        FrameLayout frame = new FrameLayout(context);
        frame.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray));

        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        LinearLayout content = new LinearLayout(context);
        content.setOrientation(LinearLayout.VERTICAL);
        scrollView.addView(content, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        HeaderCell header = new HeaderCell(context, 22);
        header.setText("EXPERIMENTAL CONTROLS");
        content.addView(header, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        addInfo(content, context,
                "These switches save your preferences only. The underlying feature integrations are not included yet. They do not unlock Telegram Premium, override server restrictions, or reveal information hidden by another user's privacy settings.");

        addToggle(content, context, "Faster downloads", "kamigram_faster_downloads",
                "Planned download scheduling preference. Actual speed remains limited by your connection, Telegram servers, and available download sources.");
        addToggle(content, context, "Show last-seen details", "kamigram_last_seen_details",
                "Can only display last-seen information Telegram provides to this account. It cannot reveal a hidden or restricted timestamp.");
        addToggle(content, context, "Disable sharing", "kamigram_disable_sharing",
                "Planned local restriction for sharing and forwarding controls. Telegram server-side forwarding rules still apply.");
        addToggle(content, context, "Hide locally displayed ads", "kamigram_hide_ads",
                "Planned control for ad surfaces rendered by this client. It does not remove Telegram-sponsored messages delivered by the service.");
        addToggle(content, context, "Animated profile pictures", "kamigram_animated_profiles",
                "Playback and upload depend on Telegram client support and account/server eligibility.");
        addToggle(content, context, "AI tools", "kamigram_ai_tools",
                "Requires a separately configured AI provider and secure API endpoint. No API key is bundled or collected by this screen.");

        frame.addView(scrollView, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        fragmentView = frame;
        return fragmentView;
    }

    private void addToggle(LinearLayout parent, Context context, String title, String key, String description) {
        TextCheckCell cell = new TextCheckCell(context);
        cell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
        cell.setTextAndCheck(title, preferences.getBoolean(key, false), true);
        cell.setOnClickListener(v -> {
            boolean enabled = !preferences.getBoolean(key, false);
            preferences.edit().putBoolean(key, enabled).apply();
            cell.setChecked(enabled);
        });
        parent.addView(cell, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        addInfo(parent, context, description);
    }

    private void addInfo(LinearLayout parent, Context context, String text) {
        TextInfoPrivacyCell info = new TextInfoPrivacyCell(context);
        info.setText(text);
        parent.addView(info, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
    }
}
