package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0279z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p000a.f f1574a;

    C0279z2(p000a.f fVar) {
        this.f1574a = fVar;
    }

    public final String a(Uri uri, String str, String str2, String str3) {
        if (uri == null) {
            return null;
        }
        p000a.f fVar = (p000a.f) this.f1574a.get(uri.toString());
        if (fVar == null) {
            return null;
        }
        return (String) fVar.get("".concat(String.valueOf(str3)));
    }
}
