package Y;

import D.C0038b;
import G.AbstractC0055c;
import G.AbstractC0059g;
import G.AbstractC0066n;
import G.C0056d;
import G.G;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class a extends AbstractC0059g implements X.e {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ int f470M = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final boolean f471I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final C0056d f472J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Bundle f473K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final Integer f474L;

    public a(Context context, Looper looper, boolean z2, C0056d c0056d, Bundle bundle, E.e.a aVar, E.e.b bVar) {
        super(context, looper, 44, c0056d, aVar, bVar);
        this.f471I = true;
        this.f472J = c0056d;
        this.f473K = bundle;
        this.f474L = c0056d.g();
    }

    public static Bundle l0(C0056d c0056d) {
        c0056d.f();
        Integer numG = c0056d.g();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c0056d.a());
        if (numG != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numG.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // G.AbstractC0055c
    protected final Bundle A() {
        if (!y().getPackageName().equals(this.f472J.d())) {
            this.f473K.putString("com.google.android.gms.signin.internal.realClientPackageName", this.f472J.d());
        }
        return this.f473K;
    }

    @Override // G.AbstractC0055c
    protected final String E() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // G.AbstractC0055c
    protected final String F() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // X.e
    public final void f(f fVar) {
        AbstractC0066n.j(fVar, "Expecting a valid ISignInCallbacks");
        try {
            Account accountB = this.f472J.b();
            ((g) D()).L(new j(1, new G(accountB, ((Integer) AbstractC0066n.i(this.f474L)).intValue(), "<<default account>>".equals(accountB.name) ? A.a.a(y()).b() : null)), fVar);
        } catch (RemoteException e2) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                fVar.C(new l(1, new C0038b(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e2);
            }
        }
    }

    @Override // G.AbstractC0055c, E.a.f
    public final boolean l() {
        return this.f471I;
    }

    @Override // X.e
    public final void m() {
        i(new AbstractC0055c.d());
    }

    @Override // G.AbstractC0055c, E.a.f
    public final int p() {
        return 12451000;
    }

    @Override // G.AbstractC0055c
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(iBinder);
    }
}
