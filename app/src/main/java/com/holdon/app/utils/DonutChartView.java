package com.holdon.app.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;

import com.holdon.app.R;

public class DonutChartView extends View {

    private Paint stayPaint;
    private Paint waitPaint;
    private Paint letGoPaint;
    private Paint backgroundPaint;
    private Paint centerTextPaint;
    private Paint centerLabelPaint;
    private RectF arcRect;

    private float stayPercent = 0f;
    private float waitPercent = 0f;
    private float letGoPercent = 0f;
    private String centerText = "";
    private String centerLabel = "";
    private int centerColor = Color.BLACK;

    private static final float STROKE_WIDTH = 36f;

    public DonutChartView(Context context) {
        super(context);
        init();
    }

    public DonutChartView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public DonutChartView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        stayPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        stayPaint.setStyle(Paint.Style.STROKE);
        stayPaint.setStrokeWidth(STROKE_WIDTH);
        stayPaint.setStrokeCap(Paint.Cap.ROUND);
        stayPaint.setColor(getContext().getColor(R.color.donut_stay));

        waitPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        waitPaint.setStyle(Paint.Style.STROKE);
        waitPaint.setStrokeWidth(STROKE_WIDTH);
        waitPaint.setStrokeCap(Paint.Cap.ROUND);
        waitPaint.setColor(getContext().getColor(R.color.donut_wait));

        letGoPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        letGoPaint.setStyle(Paint.Style.STROKE);
        letGoPaint.setStrokeWidth(STROKE_WIDTH);
        letGoPaint.setStrokeCap(Paint.Cap.ROUND);
        letGoPaint.setColor(getContext().getColor(R.color.donut_letgo));

        backgroundPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        backgroundPaint.setStyle(Paint.Style.STROKE);
        backgroundPaint.setStrokeWidth(STROKE_WIDTH);
        backgroundPaint.setColor(Color.parseColor("#F0E6D6"));

        centerTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        centerTextPaint.setTextAlign(Paint.Align.CENTER);
        centerTextPaint.setTextSize(42f);
        centerTextPaint.setTypeface(Typeface.create(Typeface.SERIF, Typeface.BOLD));

        centerLabelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        centerLabelPaint.setTextAlign(Paint.Align.CENTER);
        centerLabelPaint.setTextSize(16f);
        centerLabelPaint.setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL));

        arcRect = new RectF();
    }

    public void setData(float stayPercent, float waitPercent, float letGoPercent,
                        String chosenOption, int chosenPercent) {
        this.stayPercent = stayPercent;
        this.waitPercent = waitPercent;
        this.letGoPercent = letGoPercent;
        this.centerText = chosenPercent + "%";
        this.centerLabel = chosenOption.toUpperCase();

        switch (chosenOption.toLowerCase()) {
            case "stay":
                centerColor = getContext().getColor(R.color.stay_green);
                break;
            case "wait":
                centerColor = getContext().getColor(R.color.wait_amber);
                break;
            case "let go":
                centerColor = getContext().getColor(R.color.letgo_red);
                break;
        }

        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float padding = STROKE_WIDTH / 2f + 4f;
        arcRect.set(padding, padding, getWidth() - padding, getHeight() - padding);

        // Draw background ring
        canvas.drawArc(arcRect, 0, 360, false, backgroundPaint);

        // Calculate sweep angles
        float total = stayPercent + waitPercent + letGoPercent;
        if (total <= 0) return;

        float stayAngle = (stayPercent / total) * 360f;
        float waitAngle = (waitPercent / total) * 360f;
        float letGoAngle = (letGoPercent / total) * 360f;

        float gap = 3f; // Small gap between segments
        float startAngle = -90f;

        // Draw Stay arc
        if (stayAngle > 0) {
            canvas.drawArc(arcRect, startAngle + gap / 2, stayAngle - gap, false, stayPaint);
        }
        startAngle += stayAngle;

        // Draw Wait arc
        if (waitAngle > 0) {
            canvas.drawArc(arcRect, startAngle + gap / 2, waitAngle - gap, false, waitPaint);
        }
        startAngle += waitAngle;

        // Draw Let Go arc
        if (letGoAngle > 0) {
            canvas.drawArc(arcRect, startAngle + gap / 2, letGoAngle - gap, false, letGoPaint);
        }

        // Draw center text
        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;

        centerTextPaint.setColor(centerColor);
        canvas.drawText(centerText, centerX, centerY + 8f, centerTextPaint);

        centerLabelPaint.setColor(centerColor);
        canvas.drawText(centerLabel, centerX, centerY + 30f, centerLabelPaint);
    }
}
