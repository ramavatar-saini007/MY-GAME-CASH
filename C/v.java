package C;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class v extends t {
    v(int i2, int i3, Bundle bundle) {
        super(i2, 1, bundle);
    }

    @Override // C.t
    final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        d(bundle2);
    }

    @Override // C.t
    final boolean b() {
        return false;
    }
}
