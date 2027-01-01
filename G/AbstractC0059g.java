package G;

import D.C0046j;
import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: G.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0059g extends AbstractC0055c implements E.a.f {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C0056d f309F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Set f310G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Account f311H;

    protected AbstractC0059g(Context context, Looper looper, int i2, C0056d c0056d, E.e.a aVar, E.e.b bVar) {
        this(context, looper, i2, c0056d, (F.c) aVar, (F.h) bVar);
    }

    private final Set k0(Set set) {
        Set setJ0 = j0(set);
        Iterator it = setJ0.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setJ0;
    }

    @Override // G.AbstractC0055c
    protected final Set C() {
        return this.f310G;
    }

    @Override // E.a.f
    public Set g() {
        return l() ? this.f310G : Collections.emptySet();
    }

    @Override // G.AbstractC0055c
    public final Account u() {
        return this.f311H;
    }

    @Override // G.AbstractC0055c
    protected final Executor w() {
        return null;
    }

    protected AbstractC0059g(Context context, Looper looper, int i2, C0056d c0056d, F.c cVar, F.h hVar) {
        this(context, looper, AbstractC0060h.b(context), C0046j.n(), i2, c0056d, (F.c) AbstractC0066n.i(cVar), (F.h) AbstractC0066n.i(hVar));
    }

    protected AbstractC0059g(Context context, Looper looper, AbstractC0060h abstractC0060h, C0046j c0046j, int i2, C0056d c0056d, F.c cVar, F.h hVar) {
        super(context, looper, abstractC0060h, c0046j, i2, cVar == null ? null : new C(cVar), hVar == null ? null : new D(hVar), c0056d.h());
        this.f309F = c0056d;
        this.f311H = c0056d.a();
        this.f310G = k0(c0056d.c());
    }

    protected Set j0(Set set) {
        return set;
    }
}
