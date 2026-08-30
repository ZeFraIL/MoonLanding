package zeev.fraiman.moonlanding;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

import zeev.fraiman.moonlanding.game.GameLoop;
import zeev.fraiman.moonlanding.generator.ScenarioGenerator;
import zeev.fraiman.moonlanding.model.LanderHistory;
import zeev.fraiman.moonlanding.model.LanderParams;
import zeev.fraiman.moonlanding.model.LanderState;
import zeev.fraiman.moonlanding.model.RefusalStrategy;
import zeev.fraiman.moonlanding.ui.GraphView;
import zeev.fraiman.moonlanding.ui.LanderView;

public class MainActivity extends AppCompatActivity implements GameLoop.GameCallback {

    private TextView tvHeight, tvVelocity, tvFuel;
    private Button btnThrust, btnStart, btnDemo, btnGraph;
    private View resultContainer;
    private TextView tvResultStatus, tvStats, tvModeTitle;
    private LanderView landerView;

    private ScenarioGenerator generator;
    private GameLoop gameLoop;
    private LanderParams currentParams;
    private LanderHistory history = new LanderHistory();
    private boolean userThrust = false;

    private SharedPreferences prefs;
    private static final String PREF_BEST_V = "best_v";
    private static final String PREF_LANG = "selected_lang";
    private static final String PREF_SHOW_HELP = "show_help";

    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        prefs = getSharedPreferences("moon_landing", Context.MODE_PRIVATE);
        String lang = prefs.getString(PREF_LANG, "");
        if (!lang.isEmpty()) {
            setLocale(lang);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (lang.isEmpty()) {
            showLanguageDialog();
        } else if (!prefs.getBoolean(PREF_SHOW_HELP, false)) {
            showConditionsDialog();
        }

        tvHeight = findViewById(R.id.tvHeight);
        tvVelocity = findViewById(R.id.tvVelocity);
        tvFuel = findViewById(R.id.tvFuel);
        btnThrust = findViewById(R.id.btnThrust);
        btnStart = findViewById(R.id.btnStart);
        btnDemo = findViewById(R.id.btnDemo);
        btnGraph = findViewById(R.id.btnGraph);
        resultContainer = findViewById(R.id.resultContainer);
        tvResultStatus = findViewById(R.id.tvResultStatus);
        tvStats = findViewById(R.id.tvStats);
        landerView = findViewById(R.id.landerView);
        tvModeTitle = findViewById(R.id.tvModeTitle);

        generator = new ScenarioGenerator();
        gameLoop = new GameLoop(this);

        btnStart.setOnClickListener(v -> startNewGame());

        btnThrust.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                userThrust = true;
            } else if (event.getAction() == MotionEvent.ACTION_UP) {
                userThrust = false;
            }
            return false;
        });

        btnDemo.setOnClickListener(v -> startDemo());

        btnGraph.setOnClickListener(v -> showGraphDialog());
    }

    private void showLanguageDialog() {
        String[] languages = {getString(R.string.english), getString(R.string.russian)};
        new AlertDialog.Builder(this)
                .setTitle(R.string.choose_language)
                .setItems(languages, (dialog, which) -> {
                    String lang = (which == 0) ? "en" : "ru";
                    prefs.edit().putString(PREF_LANG, lang).apply();
                    setLocale(lang);
                    recreate();
                })
                .setCancelable(false)
                .show();
    }

    private void showConditionsDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.landing_conditions_title)
                .setMessage(R.string.landing_conditions_text)
                .setPositiveButton(R.string.got_it, (dialog, which) -> {
                    prefs.edit().putBoolean(PREF_SHOW_HELP, true).apply();
                })
                .setCancelable(false)
                .show();
    }

    private void setLocale(String lang) {
        Locale locale = new Locale(lang);
        Locale.setDefault(locale);
        Resources resources = getResources();
        Configuration config = resources.getConfiguration();
        DisplayMetrics dm = resources.getDisplayMetrics();
        config.setLocale(locale);
        resources.updateConfiguration(config, dm);
    }

    private void startNewGame() {
        currentParams = generator.generate();
        tvModeTitle.setVisibility(View.GONE);
        resultContainer.setVisibility(View.GONE);
        btnStart.setVisibility(View.GONE);
        btnThrust.setVisibility(View.VISIBLE);
        
        gameLoop.start(currentParams, state -> userThrust, history);
    }

    private void startDemo() {
        tvModeTitle.setVisibility(View.VISIBLE);
        tvModeTitle.setText(R.string.reference_mode);
        resultContainer.setVisibility(View.GONE);
        btnStart.setVisibility(View.GONE);
        btnThrust.setVisibility(View.GONE);

        RefusalStrategy strategy = new RefusalStrategy();
        strategy.reset();
        gameLoop.start(currentParams, state -> strategy.shouldThrust(state, currentParams), history);
    }

    private void showGraphDialog() {
        GraphView graphView = new GraphView(this);
        graphView.setData(history.getPoints());
        graphView.setBackgroundColor(0xFF111111);

        new AlertDialog.Builder(this)
                .setTitle(R.string.velocity_graph)
                .setView(graphView)
                .setPositiveButton(R.string.got_it, null)
                .show();
    }

    @Override
    public void onUpdate(LanderState state, boolean isThrusting) {
        tvHeight.setText(getString(R.string.altitude, state.h, getString(R.string.meters)));
        tvVelocity.setText(getString(R.string.velocity, state.v, getString(R.string.meters_per_sec)));
        tvFuel.setText(getString(R.string.fuel, state.fuel, getString(R.string.kg)));

        landerView.update(state, currentParams, isThrusting);

        if (state.isLanded) {
            showResult(state);
        }
    }

    private void showResult(LanderState state) {
        btnThrust.setVisibility(View.GONE);
        btnStart.setVisibility(View.VISIBLE);
        btnStart.setText(R.string.new_flight);
        resultContainer.setVisibility(View.VISIBLE);

        String status;
        int color;
        if (state.v <= 2.0) {
            status = getString(R.string.soft_landing);
            color = 0xFF00FF00;
            saveBestResult(state.v);
        } else if (state.v <= 5.0) {
            status = getString(R.string.good_landing);
            color = 0xFFFFFF00;
        } else if (state.v <= 10.0) {
            status = getString(R.string.hard_landing);
            color = 0xFFFF8800;
        } else {
            status = getString(R.string.crash);
            color = 0xFFFF0000;
        }

        float bestV = prefs.getFloat(PREF_BEST_V, 999f);
        String bestStatus = (bestV < 900) ? getString(R.string.best_velocity, (double) bestV, getString(R.string.meters_per_sec)) : "";

        tvResultStatus.setText(status);
        tvResultStatus.setTextColor(color);

        String stats = getString(R.string.start_altitude, currentParams.h0, getString(R.string.meters)) + "\n" +
                getString(R.string.start_velocity, currentParams.v0, getString(R.string.meters_per_sec)) + "\n" +
                getString(R.string.flight_time, state.t, getString(R.string.seconds)) + "\n" +
                getString(R.string.fuel_remaining, state.fuel, getString(R.string.kg)) + "\n" +
                getString(R.string.touchdown_velocity, state.v, getString(R.string.meters_per_sec)) +
                bestStatus;
        tvStats.setText(stats);
    }

    private void saveBestResult(double v) {
        float currentBest = prefs.getFloat(PREF_BEST_V, 999f);
        if (v < currentBest) {
            prefs.edit().putFloat(PREF_BEST_V, (float) v).apply();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        gameLoop.stop();
    }
}
