package I;

import D.C0040d;
import F.h;
import G.AbstractC0059g;
import G.C0056d;
import G.C0072u;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC0059g {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final C0072u f374I;

    public e(Context context, Looper looper, C0056d c0056d, C0072u c0072u, F.c cVar, h hVar) {
        super(context, looper, 270, c0056d, cVar, hVar);
        this.f374I = c0072u;
    }

    @Override // G.AbstractC0055c
    protected final Bundle A() {
        return this.f374I.b();
    }

    @Override // G.AbstractC0055c
    protected final String E() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // G.AbstractC0055c
    protected final String F() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // G.AbstractC0055c
    protected final boolean I() {
        return true;
    }

    @Override // G.AbstractC0055c, E.a.f
    public final int p() {
        return 203400000;
    }

    @Override // G.AbstractC0055c
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new a(iBinder);
    }

    @Override // G.AbstractC0055c
    public final C0040d[] v() {
        return Q.d.f417b;
    }
}
