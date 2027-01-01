package G;

import D.C0040d;
import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: renamed from: G.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0058f extends H.a {
    public static final Parcelable.Creator<C0058f> CREATOR = new d0();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final Scope[] f293w = new Scope[0];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final C0040d[] f294x = new C0040d[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f295i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f296j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f297k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    String f298l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    IBinder f299m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Scope[] f300n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Bundle f301o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Account f302p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    C0040d[] f303q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    C0040d[] f304r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f305s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f306t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f307u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f308v;

    C0058f(int i2, int i3, int i4, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C0040d[] c0040dArr, C0040d[] c0040dArr2, boolean z2, int i5, boolean z3, String str2) {
        scopeArr = scopeArr == null ? f293w : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        c0040dArr = c0040dArr == null ? f294x : c0040dArr;
        c0040dArr2 = c0040dArr2 == null ? f294x : c0040dArr2;
        this.f295i = i2;
        this.f296j = i3;
        this.f297k = i4;
        if ("com.google.android.gms".equals(str)) {
            this.f298l = "com.google.android.gms";
        } else {
            this.f298l = str;
        }
        if (i2 < 2) {
            this.f302p = iBinder != null ? AbstractBinderC0053a.f(InterfaceC0061i.a.e(iBinder)) : null;
        } else {
            this.f299m = iBinder;
            this.f302p = account;
        }
        this.f300n = scopeArr;
        this.f301o = bundle;
        this.f303q = c0040dArr;
        this.f304r = c0040dArr2;
        this.f305s = z2;
        this.f306t = i5;
        this.f307u = z3;
        this.f308v = str2;
    }

    public final String d() {
        return this.f308v;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        d0.a(this, parcel, i2);
    }
}
