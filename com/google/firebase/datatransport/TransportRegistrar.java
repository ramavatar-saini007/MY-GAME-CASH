package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import d0.C0440d;
import d0.InterfaceC0441e;
import d0.h;
import d0.r;
import java.util.Arrays;
import java.util.List;
import p011l.g;
import p013n.u;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ g lambda$getComponents$0(InterfaceC0441e interfaceC0441e) {
        u.f((Context) interfaceC0441e.a(Context.class));
        return u.c().g(a.f742h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0440d> getComponents() {
        return Arrays.asList(C0440d.c(g.class).h(LIBRARY_NAME).b(r.i(Context.class)).f(new h() { // from class: e0.a
            @Override // d0.h
            public final Object a(InterfaceC0441e interfaceC0441e) {
                return TransportRegistrar.lambda$getComponents$0(interfaceC0441e);
            }
        }).d(), v0.h.b(LIBRARY_NAME, "18.1.7"));
    }
}
