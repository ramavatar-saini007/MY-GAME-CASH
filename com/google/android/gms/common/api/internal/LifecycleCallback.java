package com.google.android.gms.common.api.internal;

import G.AbstractC0066n;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class LifecycleCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final F.e f794a;

    protected LifecycleCallback(F.e eVar) {
        this.f794a = eVar;
    }

    protected static F.e c(F.d dVar) {
        if (dVar.d()) {
            dVar.b();
            return F.A.d(null);
        }
        if (dVar.c()) {
            return F.z.f(dVar.a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    public static F.e d(Activity activity) {
        return c(new F.d(activity));
    }

    @Keep
    private static F.e getChimeraLifecycleFragmentImpl(F.d dVar) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public Activity b() {
        Activity activityC = this.f794a.c();
        AbstractC0066n.i(activityC);
        return activityC;
    }

    public void e(int i2, int i3, Intent intent) {
    }

    public void f(Bundle bundle) {
    }

    public void g() {
    }

    public void h() {
    }

    public void i(Bundle bundle) {
    }

    public void j() {
    }

    public void k() {
    }
}
