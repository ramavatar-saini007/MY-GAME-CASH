package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
final class j implements DynamiteModule.b {
    j() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0008b a(Context context, String str, DynamiteModule.b.a aVar) {
        int iB;
        DynamiteModule.b.C0008b c0008b = new DynamiteModule.b.C0008b();
        int iA = aVar.a(context, str);
        c0008b.f903a = iA;
        int i2 = 0;
        if (iA != 0) {
            iB = aVar.b(context, str, false);
            c0008b.f904b = iB;
        } else {
            iB = aVar.b(context, str, true);
            c0008b.f904b = iB;
        }
        int i3 = c0008b.f903a;
        if (i3 == 0) {
            if (iB == 0) {
                c0008b.f905c = 0;
            }
            return c0008b;
        }
        i2 = i3;
        if (iB >= i2) {
            c0008b.f905c = 1;
        } else {
            c0008b.f905c = -1;
        }
        return c0008b;
    }
}
