package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import d0.C0440d;
import d0.InterfaceC0441e;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(InterfaceC0441e interfaceC0441e) {
        b0.d dVar = (b0.d) interfaceC0441e.a(b0.d.class);
        p013n.b.a(interfaceC0441e.a(m0.a.class));
        return new FirebaseMessaging(dVar, null, interfaceC0441e.b(v0.i.class), interfaceC0441e.b(l0.k.class), (o0.e) interfaceC0441e.a(o0.e.class), (p011l.g) interfaceC0441e.a(p011l.g.class), (k0.d) interfaceC0441e.a(k0.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<C0440d> getComponents() {
        return Arrays.asList(C0440d.c(FirebaseMessaging.class).h(LIBRARY_NAME).b(d0.r.i(b0.d.class)).b(d0.r.g(m0.a.class)).b(d0.r.h(v0.i.class)).b(d0.r.h(l0.k.class)).b(d0.r.g(p011l.g.class)).b(d0.r.i(o0.e.class)).b(d0.r.i(k0.d.class)).f(new d0.h() { // from class: com.google.firebase.messaging.B
            @Override // d0.h
            public final Object a(InterfaceC0441e interfaceC0441e) {
                return FirebaseMessagingRegistrar.lambda$getComponents$0(interfaceC0441e);
            }
        }).c().d(), v0.h.b(LIBRARY_NAME, "23.1.1"));
    }
}
