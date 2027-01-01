package com.google.firebase.messaging;

import a0.AbstractC0091i;
import a0.InterfaceC0086d;
import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
class j0 extends Binder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f2738a;

    interface a {
        AbstractC0091i a(Intent intent);
    }

    j0(a aVar) {
        this.f2738a = aVar;
    }

    void c(final m0.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f2738a.a(aVar.f2751a).c(new ExecutorC0418g(), new InterfaceC0086d() { // from class: com.google.firebase.messaging.i0
            @Override // a0.InterfaceC0086d
            public final void a(AbstractC0091i abstractC0091i) {
                aVar.d();
            }
        });
    }
}
