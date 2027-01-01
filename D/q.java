package D;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class q extends Q.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0046j f138b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(C0046j c0046j, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f138b = c0046j;
        this.f137a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i2 = message.what;
        if (i2 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i2);
            return;
        }
        int iG = this.f138b.g(this.f137a);
        if (this.f138b.j(iG)) {
            this.f138b.q(this.f137a, iG);
        }
    }
}
