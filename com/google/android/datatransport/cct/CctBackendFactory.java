package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import p014o.h;
import p014o.m;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory implements p014o.d {
    @Override // p014o.d
    public m create(h hVar) {
        return new d(hVar.b(), hVar.e(), hVar.d());
    }
}
