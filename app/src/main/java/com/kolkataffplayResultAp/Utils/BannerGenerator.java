package com.kolkataffplayResultAp.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Environment;

import androidx.annotation.NonNull;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Utility to generate a high-quality promotional banner image as a PNG file.
 * The banner includes:
 * - Vibrant gradient background (yellow → pink with subtle purple)
 * - Wavy overlay
 * - Floating gold coins and sparkles
 * - Gradient title text (blue → orange)
 * - Subtitle text with soft glow
 */
public final class BannerGenerator {

    private BannerGenerator() {}

    /**
     * Creates a 1080x300 PNG banner and saves it into the app's external Pictures directory.
     * Returns the generated file or null on error.
     */
    public static File createDelhiJodiBanner(@NonNull Context context,
                                             @NonNull String title,
                                             @NonNull String subtitle) {
        final int width = 1080;
        final int height = 300;

        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);

        // Background gradient: yellow → pink with hint of purple
        Paint bgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        LinearGradient bgGradient = new LinearGradient(
                0, 0, width, height,
                new int[]{0xFFFFF176, 0xFFFF80AB, 0xFFCE93D8},
                new float[]{0f, 0.65f, 1f},
                Shader.TileMode.CLAMP
        );
        bgPaint.setShader(bgGradient);
        canvas.drawRect(0, 0, width, height, bgPaint);

        // Subtle wavy overlay
        Paint wavePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        wavePaint.setColor(0x1AFFFFFF); // low alpha white
        Path wave = new Path();
        wave.moveTo(0, height * 0.65f);
        wave.cubicTo(width * 0.25f, height * 0.55f, width * 0.45f, height * 0.85f, width * 0.65f, height * 0.75f);
        wave.cubicTo(width * 0.85f, height * 0.65f, width * 0.95f, height * 0.85f, width, height * 0.78f);
        wave.lineTo(width, height);
        wave.lineTo(0, height);
        wave.close();
        canvas.drawPath(wave, wavePaint);

        // Floating coins
        drawCoin(canvas, width * 0.85f, height * 0.25f, 34);
        drawCoin(canvas, width * 0.75f, height * 0.18f, 22);
        drawCoin(canvas, width * 0.92f, height * 0.10f, 18);
        drawCoin(canvas, width * 0.12f, height * 0.22f, 20);

        // Sparkles
        drawSparkle(canvas, width * 0.08f, height * 0.18f);
        drawSparkle(canvas, width * 0.70f, height * 0.12f);
        drawSparkle(canvas, width * 0.95f, height * 0.30f);

        // Title: gradient text (blue → orange)
        Paint titlePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        titlePaint.setTextSize(72f);
        titlePaint.setFakeBoldText(true);
        titlePaint.setShadowLayer(6f, 0f, 4f, 0x40000000);
        Rect titleBounds = new Rect();
        titlePaint.getTextBounds(title, 0, title.length(), titleBounds);
        LinearGradient titleGradient = new LinearGradient(0, 0, titleBounds.width(), 0,
                new int[]{0xFF1976D2, 0xFFFF8F00},
                new float[]{0f, 1f}, Shader.TileMode.CLAMP);
        titlePaint.setShader(titleGradient);

        // Subtitle: clean font with soft glow
        Paint subPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        subPaint.setColor(0xFFFFFFFF);
        subPaint.setTextSize(34f);
        subPaint.setShadowLayer(8f, 0f, 0f, 0x55FFFFFF);

        // Center both lines
        float titleX = (width - titleBounds.width()) / 2f;
        float titleY = height / 2f - 10f; // a bit above center

        canvas.drawText(title, titleX, titleY, titlePaint);

        Rect subBounds = new Rect();
        subPaint.getTextBounds(subtitle, 0, subtitle.length(), subBounds);
        float subX = (width - subBounds.width()) / 2f;
        float subY = titleY + 48f + subBounds.height();
        canvas.drawText(subtitle, subX, subY, subPaint);

        // Rounded clipping mask for banner edges (optional)
        Bitmap rounded = addRoundedCorners(bitmap, 24f);

        // Save to file
        File picturesDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (picturesDir == null) return null;
        String time = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
        File out = new File(picturesDir, "delhi_jodi_banner_" + time + ".png");

        try (FileOutputStream fos = new FileOutputStream(out)) {
            rounded.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.flush();
            return out;
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            bitmap.recycle();
            rounded.recycle();
        }

        return null;
    }

    private static void drawCoin(Canvas canvas, float cx, float cy, float radius) {
        // Base circle (gold radial)
        RadialGradient coinGrad = new RadialGradient(
                cx, cy, radius,
                new int[]{0xFFFFF59D, 0xFFFFC107, 0xFFFFA000},
                new float[]{0f, 0.65f, 1f}, Shader.TileMode.CLAMP);
        Paint coinPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        coinPaint.setShader(coinGrad);
        canvas.drawCircle(cx, cy, radius, coinPaint);

        // Rim
        Paint rim = new Paint(Paint.ANTI_ALIAS_FLAG);
        rim.setStyle(Paint.Style.STROKE);
        rim.setStrokeWidth(Math.max(2f, radius * 0.10f));
        rim.setColor(0x33FFFFFF);
        canvas.drawCircle(cx, cy, radius * 0.85f, rim);

        // Shine
        Paint shine = new Paint(Paint.ANTI_ALIAS_FLAG);
        shine.setColor(0x66FFFFFF);
        canvas.drawCircle(cx - radius * 0.25f, cy - radius * 0.25f, radius * 0.28f, shine);
    }

    private static void drawSparkle(Canvas canvas, float cx, float cy) {
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        p.setColor(0x99FFFFFF);
        canvas.drawCircle(cx, cy, 3f, p);
        p.setColor(0x66FFFFFF);
        canvas.drawCircle(cx + 6f, cy, 2f, p);
        canvas.drawCircle(cx, cy + 6f, 2f, p);
    }

    private static Bitmap addRoundedCorners(Bitmap src, float radius) {
        Bitmap out = Bitmap.createBitmap(src.getWidth(), src.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(out);
        Paint mask = new Paint(Paint.ANTI_ALIAS_FLAG);
        c.drawColor(0x00000000, PorterDuff.Mode.CLEAR);
        RectF rect = new RectF(0, 0, src.getWidth(), src.getHeight());
        c.drawRoundRect(rect, radius, radius, mask);
        mask.setXfermode(new android.graphics.PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        c.drawBitmap(src, 0, 0, mask);
        return out;
    }
}


