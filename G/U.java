package G;

import D.C0038b;
import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class U extends S.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC0055c f219a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(AbstractC0055c abstractC0055c, Looper looper) {
        super(looper);
        this.f219a = abstractC0055c;
    }

    private static final void a(Message message) {
        V v2 = (V) message.obj;
        v2.b();
        v2.e();
    }

    private static final boolean b(Message message) {
        int i2 = message.what;
        return i2 == 2 || i2 == 1 || i2 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f219a.f238C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i2 = message.what;
        if ((i2 == 1 || i2 == 7 || ((i2 == 4 && !this.f219a.t()) || message.what == 5)) && !this.f219a.a()) {
            a(message);
            return;
        }
        int i3 = message.what;
        if (i3 == 4) {
            this.f219a.f264z = new C0038b(message.arg2);
            if (AbstractC0055c.h0(this.f219a)) {
                AbstractC0055c abstractC0055c = this.f219a;
                if (!abstractC0055c.f236A) {
                    abstractC0055c.i0(3, null);
                    return;
                }
            }
            AbstractC0055c abstractC0055c2 = this.f219a;
            C0038b c0038b = abstractC0055c2.f264z != null ? abstractC0055c2.f264z : new C0038b(8);
            this.f219a.f254p.b(c0038b);
            this.f219a.L(c0038b);
            return;
        }
        if (i3 == 5) {
            AbstractC0055c abstractC0055c3 = this.f219a;
            C0038b c0038b2 = abstractC0055c3.f264z != null ? abstractC0055c3.f264z : new C0038b(8);
            this.f219a.f254p.b(c0038b2);
            this.f219a.L(c0038b2);
            return;
        }
        if (i3 == 3) {
            Object obj = message.obj;
            C0038b c0038b3 = new C0038b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.f219a.f254p.b(c0038b3);
            this.f219a.L(c0038b3);
            return;
        }
        if (i3 == 6) {
            this.f219a.i0(5, null);
            AbstractC0055c abstractC0055c4 = this.f219a;
            if (abstractC0055c4.f259u != null) {
                abstractC0055c4.f259u.a(message.arg2);
            }
            this.f219a.M(message.arg2);
            AbstractC0055c.g0(this.f219a, 5, 1, null);
            return;
        }
        if (i3 == 2 && !this.f219a.c()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((V) message.obj).c();
            return;
        }
        Log.wtf("GmsClient", "Don't know how to handle message: " + message.what, new Exception());
    }
}
