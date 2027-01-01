package G;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class W extends L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AbstractC0055c f223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f224b;

    public W(AbstractC0055c abstractC0055c, int i2) {
        this.f223a = abstractC0055c;
        this.f224b = i2;
    }

    @Override // G.InterfaceC0062j
    public final void J(int i2, IBinder iBinder, Bundle bundle) {
        AbstractC0066n.j(this.f223a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f223a.N(i2, iBinder, bundle, this.f224b);
        this.f223a = null;
    }

    @Override // G.InterfaceC0062j
    public final void i(int i2, IBinder iBinder, a0 a0Var) {
        AbstractC0055c abstractC0055c = this.f223a;
        AbstractC0066n.j(abstractC0055c, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        AbstractC0066n.i(a0Var);
        AbstractC0055c.c0(abstractC0055c, a0Var);
        J(i2, iBinder, a0Var.f230i);
    }

    @Override // G.InterfaceC0062j
    public final void l(int i2, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
