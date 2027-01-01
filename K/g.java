package K;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class g implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f379a = new g();

    private g() {
    }

    public static d d() {
        return f379a;
    }

    @Override // K.d
    public final long a() {
        return System.currentTimeMillis();
    }

    @Override // K.d
    public final long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // K.d
    public final long c() {
        return System.nanoTime();
    }
}
