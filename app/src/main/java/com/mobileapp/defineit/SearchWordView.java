package com.mobileapp.defineit;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;

public class SearchWordView extends View {

    private final ImageButton searchButton;
    private final TextView wordTextView;


    public SearchWordView(Context context, AttributeSet attrs) {
        super(context, attrs);
        wordTextView = new TextView(context, attrs);
        wordTextView.setTextSize(24);

        searchButton = new ImageButton(context, attrs);
        searchButton.setImageResource(R.drawable.icon_search);
    }

    public void setWord(String word) {
        wordTextView.setText(word);
    }

    public String getWord() {
        return wordTextView.getText().toString();
    }


    @Override
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        wordTextView.measure(widthMeasureSpec, heightMeasureSpec);
        searchButton.measure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        wordTextView.layout(left, top, right, bottom);
        searchButton.layout(right - searchButton.getMeasuredWidth(), top, right, bottom);
    }

    @Override
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        searchButton.draw(canvas);
    }
}