package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import d0.C0440d;
import d0.InterfaceC0441e;
import d0.r;
import java.util.Arrays;
import java.util.List;
import l0.j;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ o0.e lambda$getComponents$0(InterfaceC0441e interfaceC0441e) {
        return new c((b0.d) interfaceC0441e.a(b0.d.class), interfaceC0441e.b(j.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0440d> getComponents() {
        return Arrays.asList(C0440d.c(o0.e.class).h(LIBRARY_NAME).b(r.i(b0.d.class)).b(r.h(j.class)).f(new d0.h() { // from class: o0.f
            @Override // d0.h
            public final Object a(InterfaceC0441e interfaceC0441e) {
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(interfaceC0441e);
            }
        }).d(), l0.i.a(), v0.h.b(LIBRARY_NAME, "17.1.0"));
    }
}
