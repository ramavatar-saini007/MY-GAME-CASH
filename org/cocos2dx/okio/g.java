package org.cocos2dx.okio;

/* JADX INFO: loaded from: classes.dex */
abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static f f3751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static long f3752b;

    static void a(f fVar) {
        if (fVar.f3749f != null || fVar.f3750g != null) {
            throw new IllegalArgumentException();
        }
        if (fVar.f3747d) {
            return;
        }
        synchronized (g.class) {
            try {
                long j2 = f3752b;
                if (j2 + 8192 > 65536) {
                    return;
                }
                f3752b = j2 + 8192;
                fVar.f3749f = f3751a;
                fVar.f3746c = 0;
                fVar.f3745b = 0;
                f3751a = fVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static f b() {
        synchronized (g.class) {
            try {
                f fVar = f3751a;
                if (fVar == null) {
                    return new f();
                }
                f3751a = fVar.f3749f;
                fVar.f3749f = null;
                f3752b -= 8192;
                return fVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
