package com.yonatan.sonora.models;

import java.io.Serializable;
import java.util.Locale;

/**
 * מחלקה המייצגת התפלגות דירוגים קהילתית (Histogram).
 * מנהלת ספירת דירוגים עבור כוכבים 1 עד 5 וחישוב ממוצע ואחוזים עבור תרשים 5 עמודות.
 *
 * Model representing 5-bar rating distribution histogram and community statistics.
 */
public class RatingDistribution implements Serializable {

    private static final long serialVersionUID = 1L;

    private int count1Star;
    private int count2Star;
    private int count3Star;
    private int count4Star;
    private int count5Star;

    public RatingDistribution() {
        this(50, 150, 400, 3200, 9000);
    }

    public RatingDistribution(int c1, int c2, int c3, int c4, int c5) {
        this.count1Star = c1;
        this.count2Star = c2;
        this.count3Star = c3;
        this.count4Star = c4;
        this.count5Star = c5;
    }

    public int getCount1Star() { return count1Star; }
    public void setCount1Star(int count) { this.count1Star = count; }

    public int getCount2Star() { return count2Star; }
    public void setCount2Star(int count) { this.count2Star = count; }

    public int getCount3Star() { return count3Star; }
    public void setCount3Star(int count) { this.count3Star = count; }

    public int getCount4Star() { return count4Star; }
    public void setCount4Star(int count) { this.count4Star = count; }

    public int getCount5Star() { return count5Star; }
    public void setCount5Star(int count) { this.count5Star = count; }

    public int getTotalRatings() {
        return count1Star + count2Star + count3Star + count4Star + count5Star;
    }

    public double getAverageRating() {
        int total = getTotalRatings();
        if (total == 0) return 0.0;
        double sum = (1 * count1Star) + (2 * count2Star) + (3 * count3Star) + (4 * count4Star) + (5 * count5Star);
        return sum / total;
    }

    public String getFormattedAverage() {
        return String.format(Locale.US, "%.1f", getAverageRating());
    }

    public String getFormattedTotal() {
        int total = getTotalRatings();
        if (total >= 1000) {
            return String.format(Locale.US, "%.1fk", total / 1000.0);
        }
        return String.valueOf(total);
    }

    public int getPercentage(int starLevel) {
        int total = getTotalRatings();
        if (total == 0) return 0;
        int count = 0;
        switch (starLevel) {
            case 1: count = count1Star; break;
            case 2: count = count2Star; break;
            case 3: count = count3Star; break;
            case 4: count = count4Star; break;
            case 5: count = count5Star; break;
        }
        return (count * 100) / total;
    }
}
