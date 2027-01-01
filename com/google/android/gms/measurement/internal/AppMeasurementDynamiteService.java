package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.AbstractBinderC0152h0;
import com.google.android.gms.internal.measurement.C0215q0;
import com.google.android.gms.internal.measurement.InterfaceC0180l0;
import com.google.android.gms.internal.measurement.InterfaceC0194n0;
import com.google.android.gms.internal.measurement.InterfaceC0208p0;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends AbstractBinderC0152h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    K1 f1594a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f1595b = new p000a.a();

    private final void e() {
        if (this.f1594a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    private final void f(InterfaceC0180l0 interfaceC0180l0, String str) {
        e();
        this.f1594a.N().J(interfaceC0180l0, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void beginAdUnitExposure(String str, long j2) {
        e();
        this.f1594a.y().l(str, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        e();
        this.f1594a.I().o(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void clearMeasurementEnabled(long j2) {
        e();
        this.f1594a.I().I(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void endAdUnitExposure(String str, long j2) {
        e();
        this.f1594a.y().m(str, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void generateEventId(InterfaceC0180l0 interfaceC0180l0) {
        e();
        long jR0 = this.f1594a.N().r0();
        e();
        this.f1594a.N().I(interfaceC0180l0, jR0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void getAppInstanceId(InterfaceC0180l0 interfaceC0180l0) {
        e();
        this.f1594a.c().z(new L2(this, interfaceC0180l0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void getCachedAppInstanceId(InterfaceC0180l0 interfaceC0180l0) {
        e();
        f(interfaceC0180l0, this.f1594a.I().V());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void getConditionalUserProperties(String str, String str2, InterfaceC0180l0 interfaceC0180l0) {
        e();
        this.f1594a.c().z(new k4(this, interfaceC0180l0, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void getCurrentScreenClass(InterfaceC0180l0 interfaceC0180l0) {
        e();
        f(interfaceC0180l0, this.f1594a.I().W());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void getCurrentScreenName(InterfaceC0180l0 interfaceC0180l0) {
        e();
        f(interfaceC0180l0, this.f1594a.I().X());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void getGmpAppId(InterfaceC0180l0 interfaceC0180l0) {
        String strB;
        e();
        J2 j2I = this.f1594a.I();
        if (j2I.f2093a.O() != null) {
            strB = j2I.f2093a.O();
        } else {
            try {
                strB = W.x.b(j2I.f2093a.d(), "google_app_id", j2I.f2093a.R());
            } catch (IllegalStateException e2) {
                j2I.f2093a.f().r().b("getGoogleAppId failed with exception", e2);
                strB = null;
            }
        }
        f(interfaceC0180l0, strB);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void getMaxUserProperties(String str, InterfaceC0180l0 interfaceC0180l0) {
        e();
        this.f1594a.I().Q(str);
        e();
        this.f1594a.N().H(interfaceC0180l0, 25);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void getSessionId(InterfaceC0180l0 interfaceC0180l0) {
        e();
        J2 j2I = this.f1594a.I();
        j2I.f2093a.c().z(new RunnableC0400x2(j2I, interfaceC0180l0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void getTestFlag(InterfaceC0180l0 interfaceC0180l0, int i2) {
        e();
        if (i2 == 0) {
            this.f1594a.N().J(interfaceC0180l0, this.f1594a.I().Y());
            return;
        }
        if (i2 == 1) {
            this.f1594a.N().I(interfaceC0180l0, this.f1594a.I().U().longValue());
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                this.f1594a.N().H(interfaceC0180l0, this.f1594a.I().T().intValue());
                return;
            } else {
                if (i2 != 4) {
                    return;
                }
                this.f1594a.N().D(interfaceC0180l0, this.f1594a.I().R().booleanValue());
                return;
            }
        }
        j4 j4VarN = this.f1594a.N();
        double dDoubleValue = this.f1594a.I().S().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            interfaceC0180l0.p(bundle);
        } catch (RemoteException e2) {
            j4VarN.f2093a.f().w().b("Error returning double value to wrapper", e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void getUserProperties(String str, String str2, boolean z2, InterfaceC0180l0 interfaceC0180l0) {
        e();
        this.f1594a.c().z(new J3(this, interfaceC0180l0, str, str2, z2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void initForTests(Map map) {
        e();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void initialize(N.a aVar, C0215q0 c0215q0, long j2) {
        K1 k1 = this.f1594a;
        if (k1 == null) {
            this.f1594a = K1.H((Context) AbstractC0066n.i((Context) N.b.f(aVar)), c0215q0, Long.valueOf(j2));
        } else {
            k1.f().w().a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void isDataCollectionEnabled(InterfaceC0180l0 interfaceC0180l0) {
        e();
        this.f1594a.c().z(new l4(this, interfaceC0180l0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void logEvent(String str, String str2, Bundle bundle, boolean z2, boolean z3, long j2) {
        e();
        this.f1594a.I().s(str, str2, bundle, z2, z3, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC0180l0 interfaceC0180l0, long j2) {
        e();
        AbstractC0066n.e(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f1594a.c().z(new RunnableC0332j3(this, interfaceC0180l0, new C0387v(str2, new C0377t(bundle), "app", j2), str));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void logHealthData(int i2, String str, N.a aVar, N.a aVar2, N.a aVar3) {
        e();
        this.f1594a.f().F(i2, true, false, str, aVar == null ? null : N.b.f(aVar), aVar2 == null ? null : N.b.f(aVar2), aVar3 != null ? N.b.f(aVar3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void onActivityCreated(N.a aVar, Bundle bundle, long j2) {
        e();
        I2 i2 = this.f1594a.I().f1694c;
        if (i2 != null) {
            this.f1594a.I().p();
            i2.onActivityCreated((Activity) N.b.f(aVar), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void onActivityDestroyed(N.a aVar, long j2) {
        e();
        I2 i2 = this.f1594a.I().f1694c;
        if (i2 != null) {
            this.f1594a.I().p();
            i2.onActivityDestroyed((Activity) N.b.f(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void onActivityPaused(N.a aVar, long j2) {
        e();
        I2 i2 = this.f1594a.I().f1694c;
        if (i2 != null) {
            this.f1594a.I().p();
            i2.onActivityPaused((Activity) N.b.f(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void onActivityResumed(N.a aVar, long j2) {
        e();
        I2 i2 = this.f1594a.I().f1694c;
        if (i2 != null) {
            this.f1594a.I().p();
            i2.onActivityResumed((Activity) N.b.f(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void onActivitySaveInstanceState(N.a aVar, InterfaceC0180l0 interfaceC0180l0, long j2) {
        e();
        I2 i2 = this.f1594a.I().f1694c;
        Bundle bundle = new Bundle();
        if (i2 != null) {
            this.f1594a.I().p();
            i2.onActivitySaveInstanceState((Activity) N.b.f(aVar), bundle);
        }
        try {
            interfaceC0180l0.p(bundle);
        } catch (RemoteException e2) {
            this.f1594a.f().w().b("Error returning bundle value to wrapper", e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void onActivityStarted(N.a aVar, long j2) {
        e();
        if (this.f1594a.I().f1694c != null) {
            this.f1594a.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void onActivityStopped(N.a aVar, long j2) {
        e();
        if (this.f1594a.I().f1694c != null) {
            this.f1594a.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void performAction(Bundle bundle, InterfaceC0180l0 interfaceC0180l0, long j2) {
        e();
        interfaceC0180l0.p(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void registerOnMeasurementEventListener(InterfaceC0194n0 interfaceC0194n0) {
        W.u n4Var;
        e();
        synchronized (this.f1595b) {
            try {
                n4Var = (W.u) this.f1595b.get(Integer.valueOf(interfaceC0194n0.d()));
                if (n4Var == null) {
                    n4Var = new n4(this, interfaceC0194n0);
                    this.f1595b.put(Integer.valueOf(interfaceC0194n0.d()), n4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1594a.I().x(n4Var);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void resetAnalyticsData(long j2) {
        e();
        this.f1594a.I().y(j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void setConditionalUserProperty(Bundle bundle, long j2) {
        e();
        if (bundle == null) {
            this.f1594a.f().r().a("Conditional user property must not be null");
        } else {
            this.f1594a.I().E(bundle, j2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void setConsent(final Bundle bundle, final long j2) {
        e();
        final J2 j2I = this.f1594a.I();
        j2I.f2093a.c().A(new Runnable() { // from class: com.google.android.gms.measurement.internal.i2
            @Override // java.lang.Runnable
            public final void run() {
                J2 j3 = j2I;
                Bundle bundle2 = bundle;
                long j4 = j2;
                if (TextUtils.isEmpty(j3.f2093a.B().t())) {
                    j3.F(bundle2, 0, j4);
                } else {
                    j3.f2093a.f().x().a("Using developer consent only; google app id found");
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void setConsentThirdParty(Bundle bundle, long j2) {
        e();
        this.f1594a.I().F(bundle, -20, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void setCurrentScreen(N.a aVar, String str, String str2, long j2) {
        e();
        this.f1594a.K().D((Activity) N.b.f(aVar), str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void setDataCollectionEnabled(boolean z2) {
        e();
        J2 j2I = this.f1594a.I();
        j2I.i();
        j2I.f2093a.c().z(new G2(j2I, z2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void setDefaultEventParameters(Bundle bundle) {
        e();
        final J2 j2I = this.f1594a.I();
        final Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        j2I.f2093a.c().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.j2
            @Override // java.lang.Runnable
            public final void run() {
                j2I.q(bundle2);
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void setEventInterceptor(InterfaceC0194n0 interfaceC0194n0) {
        e();
        m4 m4Var = new m4(this, interfaceC0194n0);
        if (this.f1594a.c().C()) {
            this.f1594a.I().H(m4Var);
        } else {
            this.f1594a.c().z(new h4(this, m4Var));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void setInstanceIdProvider(InterfaceC0208p0 interfaceC0208p0) {
        e();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void setMeasurementEnabled(boolean z2, long j2) {
        e();
        this.f1594a.I().I(Boolean.valueOf(z2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void setMinimumSessionDuration(long j2) {
        e();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void setSessionTimeoutDuration(long j2) {
        e();
        J2 j2I = this.f1594a.I();
        j2I.f2093a.c().z(new RunnableC0356o2(j2I, j2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void setUserId(final String str, long j2) {
        e();
        final J2 j2I = this.f1594a.I();
        if (str != null && TextUtils.isEmpty(str)) {
            j2I.f2093a.f().w().a("User ID must be non-empty or null");
        } else {
            j2I.f2093a.c().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.k2
                @Override // java.lang.Runnable
                public final void run() {
                    J2 j3 = j2I;
                    if (j3.f2093a.B().w(str)) {
                        j3.f2093a.B().v();
                    }
                }
            });
            j2I.L(null, "_id", str, true, j2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void setUserProperty(String str, String str2, N.a aVar, boolean z2, long j2) {
        e();
        this.f1594a.I().L(str, str2, N.b.f(aVar), z2, j2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0159i0
    public void unregisterOnMeasurementEventListener(InterfaceC0194n0 interfaceC0194n0) {
        W.u n4Var;
        e();
        synchronized (this.f1595b) {
            n4Var = (W.u) this.f1595b.remove(Integer.valueOf(interfaceC0194n0.d()));
        }
        if (n4Var == null) {
            n4Var = new n4(this, interfaceC0194n0);
        }
        this.f1594a.I().N(n4Var);
    }
}
