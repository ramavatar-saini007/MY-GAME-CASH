package G;

import D.C0038b;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends K {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ AbstractC0055c f228h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(AbstractC0055c abstractC0055c, int i2, IBinder iBinder, Bundle bundle) {
        super(abstractC0055c, i2, bundle);
        this.f228h = abstractC0055c;
        this.f227g = iBinder;
    }

    @Override // G.K
    protected final void f(C0038b c0038b) {
        if (this.f228h.f260v != null) {
            this.f228h.f260v.e(c0038b);
        }
        this.f228h.L(c0038b);
    }

    @Override // G.K
    protected final boolean g() {
        try {
            IBinder iBinder = this.f227g;
            AbstractC0066n.i(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.f228h.E().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + this.f228h.E() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceS = this.f228h.s(this.f227g);
            if (iInterfaceS == null || !(AbstractC0055c.g0(this.f228h, 2, 4, iInterfaceS) || AbstractC0055c.g0(this.f228h, 3, 4, iInterfaceS))) {
                return false;
            }
            this.f228h.f264z = null;
            Bundle bundleX = this.f228h.x();
            AbstractC0055c abstractC0055c = this.f228h;
            if (abstractC0055c.f259u == null) {
                return true;
            }
            abstractC0055c.f259u.f(bundleX);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
