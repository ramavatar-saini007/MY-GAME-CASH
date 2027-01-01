package G;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: loaded from: classes.dex */
public final class G extends H.a {
    public static final Parcelable.Creator<G> CREATOR = new H();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Account f203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final GoogleSignInAccount f205l;

    G(int i2, Account account, int i3, GoogleSignInAccount googleSignInAccount) {
        this.f202i = i2;
        this.f203j = account;
        this.f204k = i3;
        this.f205l = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.i(parcel, 1, this.f202i);
        H.c.m(parcel, 2, this.f203j, i2, false);
        H.c.i(parcel, 3, this.f204k);
        H.c.m(parcel, 4, this.f205l, i2, false);
        H.c.b(parcel, iA);
    }

    public G(Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i2, googleSignInAccount);
    }
}
