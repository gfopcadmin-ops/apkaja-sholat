package com.apkaja.sholat;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.Calendar;

/**
 * Jadwal Sholat Offline - APK Aja (com.apkaja.sholat)
 * 75 kota Indonesia, metode sudut Kemenag (Subuh 20, Isya 18), Ashar bayangan 1x.
 * Hitung mundur ke waktu sholat berikutnya + tabel satu bulan. Tanpa iklan, tanpa izin, tanpa internet.
 */
public class MainActivity extends Activity {

    private static final int BG = 0xFF06181C;
    private static final int CARD = 0xFF0D2B30;
    private static final int ACCENT = 0xFF39C6A4;
    private static final int GOLD = 0xFFF5CD69;
    private static final int TEXT = 0xFFF2FAF6;
    private static final int MUTED = 0xFF8FB8B0;
    private static final int DARK = 0xFF04231F;
    private static final int ROW_BG = 0xFF0A2226;

    private static final String[] NAMES = {"Imsak", "Subuh", "Terbit", "Dzuhur", "Ashar", "Magrib", "Isya"};
    private static final int[] PRAYER_IDX = {1, 3, 4, 5, 6};
    private static final String[] DAYS = {"Minggu", "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
    private static final String[] MONTHS = {"Januari", "Februari", "Maret", "April", "Mei", "Juni",
            "Juli", "Agustus", "September", "Oktober", "November", "Desember"};
    private static final String[] HIJRI = {"Muharram", "Safar", "Rabiul Awal", "Rabiul Akhir", "Jumadil Awal",
            "Jumadil Akhir", "Rajab", "Syaban", "Ramadhan", "Syawal", "Dzulqadah", "Dzulhijjah"};
    private static final int IHTIYAT = 2;

    /** nama, provinsi, lintang, bujur, offset UTC */
    private static final String[][] CITY = {
            {"Jakarta", "DKI Jakarta", "-6.2088", "106.8456", "7"},
            {"Surabaya", "Jawa Timur", "-7.2575", "112.7521", "7"},
            {"Bandung", "Jawa Barat", "-6.9175", "107.6191", "7"},
            {"Medan", "Sumatera Utara", "3.5952", "98.6722", "7"},
            {"Semarang", "Jawa Tengah", "-6.9932", "110.4203", "7"},
            {"Makassar", "Sulawesi Selatan", "-5.1477", "119.4327", "8"},
            {"Palembang", "Sumatera Selatan", "-2.9761", "104.7754", "7"},
            {"Bogor", "Jawa Barat", "-6.5971", "106.8000", "7"},
            {"Depok", "Jawa Barat", "-6.4025", "106.8227", "7"},
            {"Tangerang", "Banten", "-6.1781", "106.6300", "7"},
            {"Tangerang Selatan", "Banten", "-6.2886", "106.7179", "7"},
            {"Bekasi", "Jawa Barat", "-6.2383", "106.9756", "7"},
            {"Yogyakarta", "DI Yogyakarta", "-7.7956", "110.3695", "7"},
            {"Malang", "Jawa Timur", "-7.9666", "112.6326", "7"},
            {"Solo (Surakarta)", "Jawa Tengah", "-7.5755", "110.8317", "7"},
            {"Denpasar", "Bali", "-8.6500", "115.2167", "8"},
            {"Padang", "Sumatera Barat", "-0.9471", "100.3543", "7"},
            {"Pekanbaru", "Riau", "0.5071", "101.4478", "7"},
            {"Banjarmasin", "Kalimantan Selatan", "-3.3194", "114.5900", "8"},
            {"Balikpapan", "Kalimantan Timur", "-1.2379", "116.8289", "8"},
            {"Pontianak", "Kalimantan Barat", "-0.0263", "109.3425", "7"},
            {"Manado", "Sulawesi Utara", "1.4748", "124.8421", "8"},
            {"Jayapura", "Papua", "-2.5337", "140.7181", "9"},
            {"Banda Aceh", "Aceh", "5.5483", "95.3238", "7"},
            {"Bandar Lampung", "Lampung", "-5.4292", "105.2610", "7"},
            {"Mataram", "Nusa Tenggara Barat", "-8.5833", "116.1185", "8"},
            {"Kupang", "Nusa Tenggara Timur", "-10.1772", "123.6070", "8"},
            {"Ambon", "Maluku", "-3.6954", "128.1900", "9"},
            {"Samarinda", "Kalimantan Timur", "-0.5022", "117.1500", "8"},
            {"Tasikmalaya", "Jawa Barat", "-7.3274", "108.2082", "7"},
            {"Garut", "Jawa Barat", "-7.2146", "107.9087", "7"},
            {"Kebumen", "Jawa Tengah", "-7.6681", "109.6543", "7"},
            {"Cirebon", "Jawa Barat", "-6.7063", "108.5523", "7"},
            {"Tegal", "Jawa Tengah", "-6.8694", "109.1256", "7"},
            {"Pekalongan", "Jawa Tengah", "-6.8886", "109.6753", "7"},
            {"Magelang", "Jawa Tengah", "-7.4797", "110.2177", "7"},
            {"Gresik", "Jawa Timur", "-7.1560", "112.6515", "7"},
            {"Sidoarjo", "Jawa Timur", "-7.4478", "112.7167", "7"},
            {"Madiun", "Jawa Timur", "-7.6298", "111.5239", "7"},
            {"Kediri", "Jawa Timur", "-7.8480", "112.0167", "7"},
            {"Jember", "Jawa Timur", "-8.1689", "113.7000", "7"},
            {"Banyuwangi", "Jawa Timur", "-8.2192", "114.3667", "7"},
            {"Purwokerto", "Jawa Tengah", "-7.4245", "109.2396", "7"},
            {"Serang", "Banten", "-6.1200", "106.1500", "7"},
            {"Sukabumi", "Jawa Barat", "-6.9277", "106.9267", "7"},
            {"Karawang", "Jawa Barat", "-6.3000", "107.3000", "7"},
            {"Cimahi", "Jawa Barat", "-6.8722", "107.5413", "7"},
            {"Batam", "Kepulauan Riau", "1.1300", "104.0300", "7"},
            {"Tanjung Pinang", "Kepulauan Riau", "0.9167", "104.4500", "7"},
            {"Pangkal Pinang", "Bangka Belitung", "-2.1167", "106.1133", "7"},
            {"Palangka Raya", "Kalimantan Tengah", "-2.2100", "113.9100", "7"},
            {"Tarakan", "Kalimantan Utara", "3.3000", "117.6333", "8"},
            {"Gorontalo", "Gorontalo", "0.5400", "123.0600", "8"},
            {"Kendari", "Sulawesi Tenggara", "-3.9900", "122.5100", "8"},
            {"Palu", "Sulawesi Tengah", "-0.9000", "119.8700", "8"},
            {"Mamuju", "Sulawesi Barat", "-2.6744", "118.8861", "8"},
            {"Ternate", "Maluku Utara", "0.7800", "127.3800", "9"},
            {"Sofifi", "Maluku Utara", "0.7300", "127.5600", "9"},
            {"Singkawang", "Kalimantan Barat", "0.9000", "109.0000", "7"},
            {"Lhokseumawe", "Aceh", "5.1800", "97.1500", "7"},
            {"Dumai", "Riau", "1.6700", "101.4500", "7"},
            {"Jambi", "Jambi", "-1.6100", "103.6100", "7"},
            {"Bengkulu", "Bengkulu", "-3.7956", "102.2600", "7"},
            {"Prabumulih", "Sumatera Selatan", "-3.4300", "104.2300", "7"},
            {"Metro", "Lampung", "-5.1100", "105.3100", "7"},
            {"Pematangsiantar", "Sumatera Utara", "2.9600", "99.0600", "7"},
            {"Sibolga", "Sumatera Utara", "1.7400", "98.7800", "7"},
            {"Salatiga", "Jawa Tengah", "-7.3300", "110.4900", "7"},
            {"Mojokerto", "Jawa Timur", "-7.4700", "112.4300", "7"},
            {"Pasuruan", "Jawa Timur", "-7.6400", "112.9000", "7"},
            {"Probolinggo", "Jawa Timur", "-7.7500", "113.2200", "7"},
            {"Blitar", "Jawa Timur", "-8.1000", "112.1600", "7"},
            {"Batu", "Jawa Timur", "-7.8700", "112.5200", "7"},
            {"Parepare", "Sulawesi Selatan", "-4.0100", "119.6300", "8"},
            {"Bitung", "Sulawesi Utara", "1.4400", "125.1200", "8"}
    };

    private SharedPreferences prefs;
    private int cityIdx = 0;
    private int mYear, mMonth;
    private TextView tvCity, tvDate, tvNextName, tvCountdown, tvMonthTitle;
    private LinearLayout todayBox, monthBox;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private int curNextIdx = -2;
    private int lastDayKey = -1;

    private final Runnable ticker = new Runnable() {
        public void run() {
            tick();
            handler.postDelayed(this, 1000);
        }
    };

    // ---------- hitungan waktu ----------

    static double rad(double d) { return d * Math.PI / 180.0; }
    static double deg(double r) { return r * 180.0 / Math.PI; }

    static int hm(int minutes) {
        int m = ((minutes % 1440) + 1440) % 1440;
        int h = m / 60, mm = m % 60;
        return h * 100 + mm;
    }

    static String fmt(int minutes) {
        int v = hm(minutes);
        int h = v / 100, m = v % 100;
        return (h < 10 ? "0" + h : "" + h) + ":" + (m < 10 ? "0" + m : "" + m);
    }

    static double[] sun(int doy) {
        double g = 2 * Math.PI / 365.0 * (doy - 1);
        double eq = 229.18 * (0.000075 + 0.001868 * Math.cos(g) - 0.032077 * Math.sin(g)
                - 0.014615 * Math.cos(2 * g) - 0.040849 * Math.sin(2 * g));
        double decl = 0.006918 - 0.399912 * Math.cos(g) + 0.070257 * Math.sin(g)
                - 0.006758 * Math.cos(2 * g) + 0.000907 * Math.sin(2 * g)
                - 0.002697 * Math.cos(3 * g) + 0.00148 * Math.sin(3 * g);
        return new double[]{decl, eq};
    }

    static int hourMinutes(double latDeg, double declRad, double altDeg) {
        double lat = rad(latDeg);
        double cosH = (Math.sin(rad(altDeg)) - Math.sin(lat) * Math.sin(declRad))
                / (Math.cos(lat) * Math.cos(declRad));
        if (cosH > 1) cosH = 1;
        if (cosH < -1) cosH = -1;
        return (int) Math.round(deg(Math.acos(cosH)) * 4.0);
    }

    /** hasil: Imsak, Subuh, Terbit, Dzuhur, Ashar, Magrib, Isya (menit sejak 00:00 waktu lokal) */
    static int[] prayerMinutes(int year, int month0, int day, double lat, double lon, int tz) {
        Calendar c = Calendar.getInstance();
        c.clear();
        c.set(year, month0, day, 12, 0, 0);
        int doy = c.get(Calendar.DAY_OF_YEAR);
        double[] s = sun(doy);
        double decl = s[0], eq = s[1];
        double noon = 720.0 + tz * 60.0 - 4.0 * lon - eq;
        double latR = rad(lat);
        double altAsr = deg(Math.atan(1.0 / (1.0 + Math.tan(Math.abs(latR - decl)))));
        int subuh = (int) Math.round(noon - hourMinutes(lat, decl, -20.0)) + IHTIYAT;
        int terbit = (int) Math.round(noon - hourMinutes(lat, decl, -0.833)) - IHTIYAT;
        int dzuhur = (int) Math.round(noon) + IHTIYAT;
        int ashar = (int) Math.round(noon + hourMinutes(lat, decl, altAsr)) + IHTIYAT;
        int magrib = (int) Math.round(noon + hourMinutes(lat, decl, -0.833)) + IHTIYAT;
        int isya = (int) Math.round(noon + hourMinutes(lat, decl, -18.0)) + IHTIYAT;
        int imsak = subuh - 10;
        return new int[]{imsak, subuh, terbit, dzuhur, ashar, magrib, isya};
    }

    /** Konversi Hijriyah tabular (metode Kuwaiti) - perkiraan, bisa beda 1 hari dari keputusan pemerintah. */
    static int[] hijriYMD(int y, int m0, int d) {
        int yy = y, mm = m0 + 1;
        if (mm <= 2) { yy--; mm += 12; }
        int a = yy / 100;
        int b = 2 - a + a / 4;
        int jd = (int) Math.floor(365.25 * (yy + 4716)) + (int) Math.floor(30.6001 * (mm + 1)) + d + b - 1524;
        int l = jd - 1948440 + 10632;
        int n = (l - 1) / 10631;
        l = l - 10631 * n + 354;
        int j = ((10985 - l) / 5316) * ((50 * l) / 17719) + (l / 5670) * ((43 * l) / 15238);
        l = l - ((30 - j) / 15) * ((17719 * j) / 50) - (j / 16) * ((15238 * j) / 43) + 29;
        int hm = (24 * l) / 709;
        int hd = l - (709 * hm) / 24;
        int hy = 30 * n + j - 30;
        return new int[]{hy, hm, hd};
    }

    static String hijri(int y, int m0, int d) {
        int[] h = hijriYMD(y, m0, d);
        int hm = h[1];
        if (hm < 1) hm = 1;
        if (hm > 12) hm = 12;
        return h[2] + " " + HIJRI[hm - 1] + " " + h[0];
    }

    // ---------- UI helpers ----------

    private int dp(float v) { return Math.round(v * getResources().getDisplayMetrics().density); }

    private GradientDrawable round(int fill, int stroke, float r) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(fill);
        g.setCornerRadius(dp(r));
        if (stroke != 0) g.setStroke(dp(1.2f), stroke);
        return g;
    }

    private TextView label(String s, int color, float size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private LinearLayout card() {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setBackground(round(CARD, 0, 22));
        c.setPadding(dp(14), dp(14), dp(14), dp(16));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(12);
        c.setLayoutParams(lp);
        return c;
    }

    private double lat() { return Double.parseDouble(CITY[cityIdx][2]); }
    private double lon() { return Double.parseDouble(CITY[cityIdx][3]); }
    private int tz() { return Integer.parseInt(CITY[cityIdx][4]); }

    // ---------- lifecycle ----------

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("sholat", MODE_PRIVATE);
        cityIdx = prefs.getInt("city", 0);
        if (cityIdx < 0 || cityIdx >= CITY.length) cityIdx = 0;

        Calendar now = Calendar.getInstance();
        mYear = now.get(Calendar.YEAR);
        mMonth = now.get(Calendar.MONTH);

        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(BG);
        sv.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(28), dp(16), dp(24));
        sv.addView(root);

        root.addView(label("Jadwal Sholat Offline", GOLD, 23, true));
        root.addView(label("Metode Kemenag (Subuh 20\u00B0, Isya 18\u00B0) \u2022 tanpa internet", MUTED, 12, false));

        // Kartu kota + tanggal
        LinearLayout c1 = card();
        root.addView(c1);
        tvCity = label("", TEXT, 18, true);
        c1.addView(tvCity);
        tvDate = label("", MUTED, 13, false);
        LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dlp.topMargin = dp(4);
        c1.addView(tvDate, dlp);
        TextView btnCity = label("Ganti Kota", DARK, 15, true);
        btnCity.setGravity(Gravity.CENTER);
        btnCity.setBackground(round(ACCENT, 0, 14));
        LinearLayout.LayoutParams bclp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(46));
        bclp.topMargin = dp(12);
        c1.addView(btnCity, bclp);
        btnCity.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { pilihKota(); }
        });

        // Kartu hitung mundur
        LinearLayout c2 = card();
        root.addView(c2);
        c2.addView(label("Waktu sholat berikutnya", MUTED, 12, false));
        tvNextName = label("", GOLD, 28, true);
        c2.addView(tvNextName);
        tvCountdown = label("--:--:--", ACCENT, 38, true);
        c2.addView(tvCountdown);

        // Kartu hari ini
        LinearLayout c3 = card();
        root.addView(c3);
        c3.addView(label("Jadwal hari ini", GOLD, 15, true));
        todayBox = new LinearLayout(this);
        todayBox.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams tblp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tblp.topMargin = dp(8);
        c3.addView(todayBox, tblp);

        // Kartu tabel bulanan
        LinearLayout c4 = card();
        root.addView(c4);
        LinearLayout nav = new LinearLayout(this);
        nav.setOrientation(LinearLayout.HORIZONTAL);
        nav.setGravity(Gravity.CENTER_VERTICAL);
        c4.addView(nav);
        TextView prev = label("\u25C0", ACCENT, 18, true);
        prev.setPadding(dp(14), dp(4), dp(14), dp(4));
        prev.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { geserBulan(-1); }
        });
        nav.addView(prev);
        tvMonthTitle = label("", GOLD, 15, true);
        tvMonthTitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams mtlp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
        nav.addView(tvMonthTitle, mtlp);
        TextView next = label("\u25B6", ACCENT, 18, true);
        next.setPadding(dp(14), dp(4), dp(14), dp(4));
        next.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { geserBulan(1); }
        });
        nav.addView(next);
        monthBox = new LinearLayout(this);
        monthBox.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams mblp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        mblp.topMargin = dp(8);
        c4.addView(monthBox, mblp);

        TextView footer = label("APK Aja \u2022 apkaja.com \u2022 v1.0.0", 0xFF4F7A74, 11, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams flp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        flp.topMargin = dp(18);
        root.addView(footer, flp);

        setContentView(sv);
        render();
        renderMonth();
        handler.post(ticker);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(ticker);
        super.onDestroy();
    }

    private void pilihKota() {
        String[] labels = new String[CITY.length];
        for (int i = 0; i < CITY.length; i++) labels[i] = CITY[i][0] + " \u2014 " + CITY[i][1];
        new AlertDialog.Builder(this)
                .setTitle("Pilih kota (" + CITY.length + " kota)")
                .setItems(labels, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int which) {
                        cityIdx = which;
                        prefs.edit().putInt("city", cityIdx).apply();
                        curNextIdx = -2;
                        render();
                        renderMonth();
                    }
                })
                .setNegativeButton("Tutup", null)
                .show();
    }

    private void geserBulan(int delta) {
        mMonth += delta;
        if (mMonth < 0) { mMonth = 11; mYear--; }
        if (mMonth > 11) { mMonth = 0; mYear++; }
        renderMonth();
    }

    private void render() {
        Calendar now = Calendar.getInstance();
        int y = now.get(Calendar.YEAR), m = now.get(Calendar.MONTH), d = now.get(Calendar.DAY_OF_MONTH);
        lastDayKey = y * 10000 + m * 100 + d;

        tvCity.setText(CITY[cityIdx][0] + " \u2022 " + CITY[cityIdx][1]);
        tvDate.setText(DAYS[now.get(Calendar.DAY_OF_WEEK) - 1] + ", " + d + " " + MONTHS[m] + " " + y
                + "  \u2022  " + hijri(y, m, d));

        int[] t = prayerMinutes(y, m, d, lat(), lon(), tz());
        int nextIdx = nextPrayerIndex(t, now);
        curNextIdx = nextIdx;

        todayBox.removeAllViews();
        for (int i = 0; i < NAMES.length; i++) {
            boolean hl = (i == nextIdx);
            if (i == 2) continue; // Terbit bukan waktu sholat, tetap ditampilkan di bawah
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setBackground(round(hl ? 0xFF12453E : ROW_BG, hl ? ACCENT : 0, 12));
            row.setPadding(dp(12), dp(9), dp(12), dp(9));
            LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            rlp.topMargin = dp(6);
            todayBox.addView(row, rlp);
            TextView n = label(NAMES[i], hl ? TEXT : MUTED, 15, hl);
            LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
            row.addView(n, nlp);
            row.addView(label(fmt(t[i]), hl ? GOLD : TEXT, 17, true));
        }
        // baris terbit sebagai pemisah info
        LinearLayout rowT = new LinearLayout(this);
        rowT.setOrientation(LinearLayout.HORIZONTAL);
        rowT.setPadding(dp(12), dp(6), dp(12), dp(4));
        LinearLayout.LayoutParams rtlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rtlp.topMargin = dp(4);
        todayBox.addView(rowT, rtlp);
        LinearLayout.LayoutParams tnlp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
        rowT.addView(label("Terbit (syuruq)", MUTED, 12, false), tnlp);
        rowT.addView(label(fmt(t[2]), MUTED, 13, false));
    }

    private int nextPrayerIndex(int[] t, Calendar now) {
        int nowMin = now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE);
        for (int i : PRAYER_IDX) {
            if (t[i] > nowMin) return i;
        }
        return -1; // semua sudah lewat
    }

    private void renderMonth() {
        tvMonthTitle.setText("Tabel " + MONTHS[mMonth] + " " + mYear);
        monthBox.removeAllViews();
        // header
        LinearLayout head = new LinearLayout(this);
        head.setOrientation(LinearLayout.HORIZONTAL);
        monthBox.addView(head);
        String[] cols = {"Tgl", "Subuh", "Dzuhur", "Ashar", "Magrib", "Isya"};
        int[] weights = {0, 1, 1, 1, 1, 1};
        for (int i = 0; i < cols.length; i++) {
            TextView h = label(cols[i], ACCENT, 11, true);
            h.setGravity(i == 0 ? Gravity.START : Gravity.CENTER);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(i == 0 ? dp(38) : 0, ViewGroup.LayoutParams.WRAP_CONTENT, i == 0 ? 0 : 1);
            head.addView(h, lp);
        }
        Calendar c = Calendar.getInstance();
        c.clear();
        c.set(mYear, mMonth, 1);
        int max = c.getActualMaximum(Calendar.DAY_OF_MONTH);
        Calendar today = Calendar.getInstance();
        int ty = today.get(Calendar.YEAR), tm = today.get(Calendar.MONTH), td = today.get(Calendar.DAY_OF_MONTH);
        for (int day = 1; day <= max; day++) {
            int[] t = prayerMinutes(mYear, mMonth, day, lat(), lon(), tz());
            boolean isToday = (mYear == ty && mMonth == tm && day == td);
            LinearLayout r = new LinearLayout(this);
            r.setOrientation(LinearLayout.HORIZONTAL);
            r.setBackground(round(isToday ? 0xFF12453E : ((day % 2 == 0) ? 0xFF0A2226 : CARD), 0, 8));
            r.setPadding(dp(4), dp(6), dp(4), dp(6));
            LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            rlp.topMargin = dp(2);
            monthBox.addView(r, rlp);
            TextView dn = label("" + day, isToday ? GOLD : TEXT, 12, isToday);
            LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams(dp(38), ViewGroup.LayoutParams.WRAP_CONTENT);
            r.addView(dn, dlp);
            int[] use = {1, 3, 4, 5, 6};
            for (int i = 0; i < use.length; i++) {
                TextView v = label(fmt(t[use[i]]), isToday ? GOLD : MUTED, 12, false);
                v.setGravity(Gravity.CENTER);
                r.addView(v, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
            }
        }
        TextView note = label("Zona " + (tz() == 7 ? "WIB" : tz() == 8 ? "WITA" : "WIT")
                + " \u2022 dihitung dari koordinat " + CITY[cityIdx][0] + " \u2022 selisih \u00B12 menit dari tabel resmi Kemenag", MUTED, 11, false);
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        nlp.topMargin = dp(8);
        monthBox.addView(note, nlp);
    }

    private void tick() {
        Calendar now = Calendar.getInstance();
        int dayKey = now.get(Calendar.YEAR) * 10000 + now.get(Calendar.MONTH) * 100 + now.get(Calendar.DAY_OF_MONTH);
        if (dayKey != lastDayKey) {
            render();
            return;
        }
        int[] t = prayerMinutes(now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH), lat(), lon(), tz());
        int nextIdx = nextPrayerIndex(t, now);
        if (nextIdx != curNextIdx) {
            render();
            nextIdx = curNextIdx;
        }
        long secDay = now.get(Calendar.HOUR_OF_DAY) * 3600L + now.get(Calendar.MINUTE) * 60L + now.get(Calendar.SECOND);
        long targetSec;
        String name;
        if (nextIdx >= 0) {
            targetSec = t[nextIdx] * 60L;
            name = NAMES[nextIdx];
        } else {
            Calendar tm = (Calendar) now.clone();
            tm.add(Calendar.DAY_OF_MONTH, 1);
            int[] tt = prayerMinutes(tm.get(Calendar.YEAR), tm.get(Calendar.MONTH), tm.get(Calendar.DAY_OF_MONTH), lat(), lon(), tz());
            targetSec = 24 * 3600L + tt[1] * 60L;
            name = "Subuh (besok)";
        }
        long rem = targetSec - secDay;
        if (rem < 0) rem = 0;
        long h = rem / 3600, m = (rem % 3600) / 60, s = rem % 60;
        tvNextName.setText(name);
        tvCountdown.setText((h < 10 ? "0" + h : "" + h) + ":" + (m < 10 ? "0" + m : "" + m) + ":" + (s < 10 ? "0" + s : "" + s));
    }
}