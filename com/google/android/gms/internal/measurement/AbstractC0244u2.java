package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0244u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static UserManager f1523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f1524b = !b();

    /* JADX WARN: Code duplicated, block: B:33:0x0054 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:9:0x000f, B:11:0x0013, B:18:0x001d, B:20:0x0021, B:21:0x002b, B:35:0x0058, B:36:0x005a, B:24:0x0031, B:26:0x0037, B:33:0x0054, B:31:0x0046), top: B:42:0x000f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0058 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:9:0x000f, B:11:0x0013, B:18:0x001d, B:20:0x0021, B:21:0x002b, B:35:0x0058, B:36:0x005a, B:24:0x0031, B:26:0x0037, B:33:0x0054, B:31:0x0046), top: B:42:0x000f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x005d A[RETURN] */
    public static boolean a(Context context) {
        boolean z2;
        if (b() && !f1524b) {
            synchronized (AbstractC0244u2.class) {
                try {
                    if (!f1524b) {
                        int i2 = 1;
                        while (true) {
                            if (i2 <= 2) {
                                if (f1523a == null) {
                                    f1523a = (UserManager) context.getSystemService(UserManager.class);
                                }
                                UserManager userManager = f1523a;
                                if (userManager == null) {
                                    z2 = true;
                                } else {
                                    try {
                                        z2 = userManager.isUserUnlocked() || !userManager.isUserRunning(Process.myUserHandle());
                                        if (z2) {
                                            f1523a = null;
                                        }
                                    } catch (NullPointerException e2) {
                                        Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e2);
                                        f1523a = null;
                                        i2++;
                                    }
                                }
                                if (z2) {
                                    f1524b = true;
                                }
                                if (!z2) {
                                    return true;
                                }
                            }
                            if (z2) {
                                f1523a = null;
                            }
                            if (z2) {
                                f1524b = true;
                            }
                            if (!z2) {
                                return true;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return false;
    }

    public static boolean b() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
