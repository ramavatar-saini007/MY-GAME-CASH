package Q;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f418a;

    static {
        f418a = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }
}
