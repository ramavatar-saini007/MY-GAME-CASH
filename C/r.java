package C;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Messenger f60a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f61b;

    r(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if ("android.os.IMessenger".equals(interfaceDescriptor)) {
            this.f60a = new Messenger(iBinder);
            this.f61b = null;
        } else if ("com.google.android.gms.iid.IMessengerCompat".equals(interfaceDescriptor)) {
            this.f61b = new h(iBinder);
            this.f60a = null;
        } else {
            String strValueOf = String.valueOf(interfaceDescriptor);
            Log.w("MessengerIpcClient", strValueOf.length() != 0 ? "Invalid interface descriptor: ".concat(strValueOf) : new String("Invalid interface descriptor: "));
            throw new RemoteException();
        }
    }

    final void a(Message message) throws RemoteException {
        Messenger messenger = this.f60a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        h hVar = this.f61b;
        if (hVar == null) {
            throw new IllegalStateException("Both messengers are null");
        }
        hVar.b(message);
    }
}
