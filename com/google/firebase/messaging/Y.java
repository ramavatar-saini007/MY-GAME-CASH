package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f2648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2650c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f2652e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ArrayDeque f2651d = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2653f = false;

    private Y(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f2648a = sharedPreferences;
        this.f2649b = str;
        this.f2650c = str2;
        this.f2652e = executor;
    }

    private boolean c(boolean z2) {
        if (z2 && !this.f2653f) {
            j();
        }
        return z2;
    }

    static Y d(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        Y y2 = new Y(sharedPreferences, str, str2, executor);
        y2.e();
        return y2;
    }

    private void e() {
        synchronized (this.f2651d) {
            try {
                this.f2651d.clear();
                String string = this.f2648a.getString(this.f2649b, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.f2650c)) {
                    String[] strArrSplit = string.split(this.f2650c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f2651d.add(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        synchronized (this.f2651d) {
            this.f2648a.edit().putString(this.f2649b, h()).commit();
        }
    }

    private void j() {
        this.f2652e.execute(new Runnable() { // from class: com.google.firebase.messaging.X
            @Override // java.lang.Runnable
            public final void run() {
                this.f2647i.i();
            }
        });
    }

    public boolean b(String str) {
        boolean zC;
        if (TextUtils.isEmpty(str) || str.contains(this.f2650c)) {
            return false;
        }
        synchronized (this.f2651d) {
            zC = c(this.f2651d.add(str));
        }
        return zC;
    }

    public String f() {
        String str;
        synchronized (this.f2651d) {
            str = (String) this.f2651d.peek();
        }
        return str;
    }

    public boolean g(Object obj) {
        boolean zC;
        synchronized (this.f2651d) {
            zC = c(this.f2651d.remove(obj));
        }
        return zC;
    }

    public String h() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f2651d.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(this.f2650c);
        }
        return sb.toString();
    }
}
