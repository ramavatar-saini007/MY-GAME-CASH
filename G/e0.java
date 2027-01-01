package G;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Uri f287f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComponentName f290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f292e;

    public e0(String str, String str2, int i2, boolean z2) {
        AbstractC0066n.e(str);
        this.f288a = str;
        AbstractC0066n.e(str2);
        this.f289b = str2;
        this.f290c = null;
        this.f291d = i2;
        this.f292e = z2;
    }

    public final int a() {
        return this.f291d;
    }

    public final ComponentName b() {
        return this.f290c;
    }

    public final Intent c(Context context) {
        Bundle bundleCall;
        if (this.f288a == null) {
            return new Intent().setComponent(this.f290c);
        }
        Intent intent = null;
        if (this.f292e) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", this.f288a);
            try {
                bundleCall = context.getContentResolver().call(f287f, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e2) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e2.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f288a)));
            }
        }
        return intent != null ? intent : new Intent(this.f288a).setPackage(this.f289b);
    }

    public final String d() {
        return this.f289b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return AbstractC0065m.a(this.f288a, e0Var.f288a) && AbstractC0065m.a(this.f289b, e0Var.f289b) && AbstractC0065m.a(this.f290c, e0Var.f290c) && this.f291d == e0Var.f291d && this.f292e == e0Var.f292e;
    }

    public final int hashCode() {
        return AbstractC0065m.b(this.f288a, this.f289b, this.f290c, Integer.valueOf(this.f291d), Boolean.valueOf(this.f292e));
    }

    public final String toString() {
        String str = this.f288a;
        if (str != null) {
            return str;
        }
        AbstractC0066n.i(this.f290c);
        return this.f290c.flattenToString();
    }
}
