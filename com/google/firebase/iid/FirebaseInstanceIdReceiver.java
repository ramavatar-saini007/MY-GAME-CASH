package com.google.firebase.iid;

import C.AbstractC0034b;
import C.C0033a;
import a0.l;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.messaging.C0425n;
import com.google.firebase.messaging.H;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseInstanceIdReceiver extends AbstractC0034b {
    private static Intent g(Context context, String str, Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    @Override // C.AbstractC0034b
    protected int b(Context context, C0033a c0033a) {
        try {
            return ((Integer) l.a(new C0425n(context).i(c0033a.d()))).intValue();
        } catch (InterruptedException | ExecutionException e2) {
            Log.e("FirebaseMessaging", "Failed to send message to service.", e2);
            return 500;
        }
    }

    @Override // C.AbstractC0034b
    protected void c(Context context, Bundle bundle) {
        Intent intentG = g(context, "com.google.firebase.messaging.NOTIFICATION_DISMISS", bundle);
        if (H.A(intentG)) {
            H.s(intentG);
        }
    }
}
