package com.example.myapplication.View;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(android.graphics.Color.WHITE);
        setContentView(R.layout.activity_splash);

        View glowCircle   = findViewById(R.id.glowCircle);
        ImageView logo    = findViewById(R.id.splashLogo);
        TextView tagline  = findViewById(R.id.taglineText);
        View divider      = findViewById(R.id.dividerLine);
        TextView madeBy   = findViewById(R.id.madeByText);
        View bottomBar    = findViewById(R.id.bottomBar);


        ObjectAnimator glowFade = ObjectAnimator.ofFloat(glowCircle, "alpha", 0f, 1f);
        glowFade.setDuration(600);
        glowFade.setStartDelay(100);
        glowFade.setInterpolator(new DecelerateInterpolator());

        // ── Step 2: Logo zoom-in + fade (150 ms delay) ───────────────────
        ObjectAnimator logoScaleX = ObjectAnimator.ofFloat(logo, "scaleX", 0.3f, 1f);
        ObjectAnimator logoScaleY = ObjectAnimator.ofFloat(logo, "scaleY", 0.3f, 1f);
        ObjectAnimator logoAlpha  = ObjectAnimator.ofFloat(logo, "alpha",  0f,   1f);
        logoScaleX.setDuration(700);
        logoScaleY.setDuration(700);
        logoAlpha.setDuration(500);
        logoScaleX.setStartDelay(150);
        logoScaleY.setStartDelay(150);
        logoAlpha.setStartDelay(150);
        logoScaleX.setInterpolator(new OvershootInterpolator(1.4f));
        logoScaleY.setInterpolator(new OvershootInterpolator(1.4f));

        // ── Step 3: Bottom bar slides up (700 ms delay) ──────────────────
        ObjectAnimator barAlpha = ObjectAnimator.ofFloat(bottomBar, "alpha", 0f, 1f);
        barAlpha.setDuration(400);
        barAlpha.setStartDelay(700);

        // ── Step 4: Tagline fades in (900 ms delay) ──────────────────────
        ObjectAnimator tagFade = ObjectAnimator.ofFloat(tagline, "alpha", 0f, 1f);
        ObjectAnimator tagUp   = ObjectAnimator.ofFloat(tagline, "translationY", 20f, 0f);
        tagFade.setDuration(450);
        tagUp.setDuration(450);
        tagFade.setStartDelay(900);
        tagUp.setStartDelay(900);
        tagFade.setInterpolator(new DecelerateInterpolator());
        tagUp.setInterpolator(new DecelerateInterpolator());

        // ── Step 5: Divider expands (1050 ms delay) ──────────────────────
        ObjectAnimator divFade = ObjectAnimator.ofFloat(divider, "alpha", 0f, 1f);
        ObjectAnimator divScaleX = ObjectAnimator.ofFloat(divider, "scaleX", 0f, 1f);
        divFade.setDuration(400);
        divScaleX.setDuration(400);
        divFade.setStartDelay(1050);
        divScaleX.setStartDelay(1050);

        // ── Step 6: Made-by text fades in (1200 ms delay) ────────────────
        ObjectAnimator madeByFade = ObjectAnimator.ofFloat(madeBy, "alpha", 0f, 1f);
        ObjectAnimator madeByUp   = ObjectAnimator.ofFloat(madeBy, "translationY", 20f, 0f);
        madeByFade.setDuration(500);
        madeByUp.setDuration(500);
        madeByFade.setStartDelay(1200);
        madeByUp.setStartDelay(1200);
        madeByFade.setInterpolator(new DecelerateInterpolator());
        madeByUp.setInterpolator(new DecelerateInterpolator());

        // ── Play all together ─────────────────────────────────────────────
        AnimatorSet set = new AnimatorSet();
        set.playTogether(
                glowFade,
                logoScaleX, logoScaleY, logoAlpha,
                barAlpha,
                tagFade, tagUp,
                divFade, divScaleX,
                madeByFade, madeByUp
        );
        set.start();


        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, MainActivity.class));
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        }, 3000);
    }
}