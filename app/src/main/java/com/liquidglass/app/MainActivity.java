package com.liquidglass.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    int bg = Color.rgb(16,16,25);
    int card = Color.rgb(35,35,49);
    int accent = Color.rgb(167,139,250);
    android.content.SharedPreferences prefs;

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        d.setStroke(1, Color.argb(55,255,255,255));
        return d;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    void section(LinearLayout root, String name) {
        TextView t = text(name, 18, Color.WHITE);
        t.setTypeface(null, Typeface.BOLD);
        t.setPadding(4,24,4,10);
        root.addView(t);
    }

    void setting(LinearLayout root, String name, String key,
                 int min, int max, int def) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(18,14,18,14);
        box.setBackground(shape(card,26));

        TextView label = text(name,15,Color.WHITE);
        box.addView(label);

        SeekBar seek = new SeekBar(this);
        seek.setMax(max-min);
        seek.setProgress(prefs.getInt(key,def)-min);
        seek.setProgressTintList(android.content.res.ColorStateList.valueOf(accent));
        box.addView(seek);

        TextView value = text(
            String.valueOf(prefs.getInt(key,def)),13,0xFFBDB8CC);
        box.addView(value);

        seek.setOnSeekBarChangeListener(
            new SeekBar.OnSeekBarChangeListener() {
                public void onProgressChanged(SeekBar s,int p,boolean user) {
                    int v=p+min;
                    value.setText(String.valueOf(v));
                    if(user) prefs.edit().putInt(key,v).apply();
                }
                public void onStartTrackingTouch(SeekBar s) {}
                public void onStopTrackingTouch(SeekBar s) {}
            });

        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-1,-2);
        lp.bottomMargin=12;
        root.addView(box,lp);
    }

    void toggle(LinearLayout root,String name,String key,boolean def) {
        LinearLayout box = new LinearLayout(this);
        box.setGravity(Gravity.CENTER_VERTICAL);
        box.setPadding(18,10,18,10);
        box.setBackground(shape(card,24));

        TextView label=text(name,15,Color.WHITE);
        box.addView(label,new LinearLayout.LayoutParams(0,-2,1));

        Switch sw=new Switch(this);
        sw.setChecked(prefs.getBoolean(key,def));
        sw.setOnCheckedChangeListener((b,v)->
            prefs.edit().putBoolean(key,v).apply());
        box.addView(sw);

        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-1,-2);
        lp.bottomMargin=10;
        root.addView(box,lp);
    }

    @Override
    protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        prefs=getSharedPreferences("glass_settings",MODE_PRIVATE);

        ScrollView scroll=new ScrollView(this);
        scroll.setBackgroundColor(bg);

        LinearLayout root=new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20,35,20,30);
        scroll.addView(root);

        TextView title=text("Liquid Glass",30,Color.WHITE);
        title.setTypeface(null,Typeface.BOLD);
        root.addView(title);

        root.addView(text("INSTAGRAM CUSTOMIZATION",11,accent));
        root.addView(text(
            "Floating islands • Glass effects • Personalization",
            13,0xFFBDB8CC));

        section(root,"General");
        toggle(root,"Enable module","enabled",true);
        toggle(root,"Dark glass","dark",true);

        section(root,"Glass appearance");
        setting(root,"Blur strength","blur",0,100,70);
        setting(root,"Transparency","transparency",0,100,65);
        setting(root,"Corner radius","radius",5,50,28);
        setting(root,"Border intensity","border",0,100,35);
        setting(root,"Shadow intensity","shadow",0,100,40);

        section(root,"Floating islands");
        toggle(root,"Separate back button","back",true);
        toggle(root,"Floating profile panel","profile",true);
        toggle(root,"Separate add button","add",true);
        toggle(root,"Separate call button","call",true);
        toggle(root,"Separate video button","video",true);

        setting(root,"Island spacing","spacing",0,40,12);
        setting(root,"Island size","island_size",30,80,52);

        section(root,"Information");
        TextView info=text(
            "Version 1.0.0\\nInstagram target: 461.0.0.0.0\\n"+
            "LSPosed API: 102\\n\\n"+
            "Settings interface preview. Instagram integration "+
            "will be added and tested in the next development stage.",
            13,0xFFBDB8CC);
        info.setPadding(18,18,18,18);
        info.setBackground(shape(card,24));
        root.addView(info);

        setContentView(scroll);
    }
}
