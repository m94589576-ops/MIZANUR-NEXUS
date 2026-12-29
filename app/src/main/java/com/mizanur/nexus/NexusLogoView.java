
package com.mizanur.nexus;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;

public class NexusLogoView extends View {

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

    public NexusLogoView(Context context) {
        super(context);
        setLayerType(View.LAYER_TYPE_SOFTWARE, null);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        canvas.save();

        float scale = Math.min(
            getWidth() / 512f,
            getHeight() / 512f
        );

        canvas.translate(
            (getWidth() - 512f * scale) / 2f,
            (getHeight() - 512f * scale) / 2f
        );

        canvas.scale(scale, scale);

        drawBackground(canvas);
        drawEarth(canvas);
        drawOrbit(canvas);
        drawMonogram(canvas);
        drawCrown(canvas);
        drawBrand(canvas);

        canvas.restore();
    }

    private void drawBackground(Canvas c) {

        paint.setShader(new LinearGradient(
            0, 0, 512, 512,
            new int[]{
                Color.rgb(3, 8, 20),
                Color.rgb(7, 20, 43),
                Color.rgb(1, 5, 15)
            },
            null,
            Shader.TileMode.CLAMP
        ));

        c.drawRoundRect(
            8, 8, 504, 504,
            65, 65, paint
        );

        paint.setShader(null);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(3);
        paint.setColor(Color.rgb(34, 228, 255));
        paint.setShadowLayer(18, 0, 0,
            Color.rgb(0, 140, 255));

        c.drawRoundRect(
            12, 12, 500, 500,
            60, 60, paint
        );

        paint.clearShadowLayer();
        paint.setStyle(Paint.Style.FILL);
    }

    private void drawEarth(Canvas c) {

        paint.setShader(new RadialGradient(
            256, 215, 145,
            new int[]{
                Color.rgb(30, 110, 190),
                Color.rgb(5, 38, 85),
                Color.rgb(2, 10, 30)
            },
            null,
            Shader.TileMode.CLAMP
        ));

        c.drawCircle(256, 215, 145, paint);
        paint.setShader(null);

        paint.setColor(Color.rgb(34, 228, 255));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2);
        paint.setAlpha(130);

        c.drawOval(
            130, 155, 382, 275, paint
        );

        c.drawOval(
            185, 70, 327, 360, paint
        );

        c.drawLine(
            111, 215, 401, 215, paint
        );

        paint.setStyle(Paint.Style.FILL);
        paint.setAlpha(255);
    }

    private void drawOrbit(Canvas c) {

        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(7);
        paint.setShader(new LinearGradient(
            100, 100, 410, 340,
            new int[]{
                Color.rgb(255, 190, 65),
                Color.rgb(34, 228, 255),
                Color.rgb(20, 100, 255)
            },
            null,
            Shader.TileMode.CLAMP
        ));

        c.save();
        c.rotate(-25, 256, 215);

        c.drawOval(
            65, 150, 447, 280, paint
        );

        c.restore();

        paint.setShader(null);
        paint.setStyle(Paint.Style.FILL);
    }

    private void drawMonogram(Canvas c) {

        paint.setTypeface(Typeface.create(
            "sans-serif-black",
            Typeface.BOLD
        ));

        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(145);

        paint.setColor(Color.rgb(34, 228, 255));
        paint.setShadowLayer(
            16, 0, 0,
            Color.rgb(0, 130, 255)
        );

        c.drawText("MR", 256, 255, paint);

        paint.clearShadowLayer();

        paint.setShader(new LinearGradient(
            0, 100, 0, 280,
            new int[]{
                Color.WHITE,
                Color.rgb(185, 205, 225),
                Color.rgb(105, 130, 165)
            },
            null,
            Shader.TileMode.CLAMP
        ));

        c.drawText("MR", 256, 250, paint);

        paint.setShader(null);
    }

    private void drawCrown(Canvas c) {

        Path crown = new Path();

        crown.moveTo(165, 105);
        crown.lineTo(195, 65);
        crown.lineTo(235, 95);
        crown.lineTo(256, 40);
        crown.lineTo(277, 95);
        crown.lineTo(317, 65);
        crown.lineTo(347, 105);
        crown.lineTo(330, 145);
        crown.lineTo(182, 145);
        crown.close();

        paint.setShader(new LinearGradient(
            0, 40, 0, 150,
            new int[]{
                Color.rgb(255, 235, 150),
                Color.rgb(225, 155, 35),
                Color.rgb(130, 75, 10)
            },
            null,
            Shader.TileMode.CLAMP
        ));

        c.drawPath(crown, paint);

        paint.setShader(null);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(3);
        paint.setColor(Color.rgb(255, 220, 120));

        c.drawPath(crown, paint);

        paint.setStyle(Paint.Style.FILL);
    }

    private void drawBrand(Canvas c) {

        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.create(
            "sans-serif-black",
            Typeface.BOLD
        ));

        paint.setTextSize(43);
        paint.setColor(Color.WHITE);

        c.drawText(
            "MIZANUR", 256, 340, paint
        );

        paint.setTextSize(49);
        paint.setColor(Color.rgb(34, 228, 255));

        c.drawText(
            "NEXUS", 256, 395, paint
        );

        paint.setTextSize(18);
        paint.setColor(Color.rgb(190, 210, 235));

        paint.setTypeface(Typeface.create(
            "sans-serif",
            Typeface.BOLD
        ));

        c.drawText(
            "B R O W S E R", 256, 435, paint
        );

        paint.setColor(Color.rgb(34, 228, 255));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2);

        c.drawCircle(256, 465, 12, paint);

        c.drawLine(240, 465, 272, 465, paint);

        paint.setStyle(Paint.Style.FILL);
    }
}
