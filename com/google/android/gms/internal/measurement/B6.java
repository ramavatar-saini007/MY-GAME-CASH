package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class B6 extends AbstractC0172k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0238t3 f920k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Map f921l;

    public B6(C0238t3 c0238t3) {
        super("require");
        this.f921l = new HashMap();
        this.f920k = c0238t3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0172k
    public final r a(R1 r1, List list) {
        r rVar;
        AbstractC0230s2.h("require", 1, list);
        String strG = r1.b((r) list.get(0)).g();
        if (this.f921l.containsKey(strG)) {
            return (r) this.f921l.get(strG);
        }
        C0238t3 c0238t3 = this.f920k;
        if (c0238t3.f1510a.containsKey(strG)) {
            try {
                rVar = (r) ((Callable) c0238t3.f1510a.get(strG)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strG)));
            }
        } else {
            rVar = r.f1470a;
        }
        if (rVar instanceof AbstractC0172k) {
            this.f921l.put(strG, (AbstractC0172k) rVar);
        }
        return rVar;
    }
}
