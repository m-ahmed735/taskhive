package com.nextsol.taskhive.data.local.Models;

public class QuickStat {
    private String label;
    private int count;
    private int iconResId; // Resource ID for drawable

    public QuickStat() {
        // Required for Firestore
    }

    public QuickStat(String label, int count, int iconResId) {
        this.label = label;
        this.count = count;
        this.iconResId = iconResId;
    }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public int getIconResId() { return iconResId; }
    public void setIconResId(int iconResId) { this.iconResId = iconResId; }
}
