package G;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class X implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC0055c f226b;

    public X(AbstractC0055c abstractC0055c, int i2) {
        this.f226b = abstractC0055c;
        this.f225a = i2;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC0055c abstractC0055c = this.f226b;
        if (iBinder == null) {
            AbstractC0055c.d0(abstractC0055c, 16);
            return;
        }
        synchronized (abstractC0055c.f252n) {
            try {
                AbstractC0055c abstractC0055c2 = this.f226b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC0055c2.f253o = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0063k)) ? new M(iBinder) : (InterfaceC0063k) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f226b.e0(0, null, this.f225a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f226b.f252n) {
            this.f226b.f253o = null;
        }
        Handler handler = this.f226b.f250l;
        handler.sendMessage(handler.obtainMessage(6, this.f225a, 1));
    }
}
