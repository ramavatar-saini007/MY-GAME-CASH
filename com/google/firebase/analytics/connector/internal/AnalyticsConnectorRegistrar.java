package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import b0.d;
import com.google.firebase.components.ComponentRegistrar;
import d0.C0440d;
import d0.InterfaceC0441e;
import d0.h;
import d0.r;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<C0440d> getComponents() {
        return Arrays.asList(C0440d.c(c0.a.class).b(r.i(d.class)).b(r.i(Context.class)).b(r.i(k0.d.class)).f(new h() { // from class: com.google.firebase.analytics.connector.internal.a
            @Override // d0.h
            public final Object a(InterfaceC0441e interfaceC0441e) {
                return c0.b.c((d) interfaceC0441e.a(d.class), (Context) interfaceC0441e.a(Context.class), (k0.d) interfaceC0441e.a(k0.d.class));
            }
        }).e().d(), v0.h.b("fire-analytics", "21.2.0"));
    }
}
