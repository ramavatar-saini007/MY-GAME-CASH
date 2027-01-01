package G;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: renamed from: G.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0077z extends B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f368c;

    C0077z(Intent intent, Activity activity, int i2) {
        this.f366a = intent;
        this.f367b = activity;
        this.f368c = i2;
    }

    @Override // G.B
    public final void a() {
        Intent intent = this.f366a;
        if (intent != null) {
            this.f367b.startActivityForResult(intent, this.f368c);
        }
    }
}
