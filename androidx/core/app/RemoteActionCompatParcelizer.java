package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f604a = (IconCompat) aVar.v(remoteActionCompat.f604a, 1);
        remoteActionCompat.f605b = aVar.l(remoteActionCompat.f605b, 2);
        remoteActionCompat.f606c = aVar.l(remoteActionCompat.f606c, 3);
        remoteActionCompat.f607d = (PendingIntent) aVar.r(remoteActionCompat.f607d, 4);
        remoteActionCompat.f608e = aVar.h(remoteActionCompat.f608e, 5);
        remoteActionCompat.f609f = aVar.h(remoteActionCompat.f609f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f604a, 1);
        aVar.D(remoteActionCompat.f605b, 2);
        aVar.D(remoteActionCompat.f606c, 3);
        aVar.H(remoteActionCompat.f607d, 4);
        aVar.z(remoteActionCompat.f608e, 5);
        aVar.z(remoteActionCompat.f609f, 6);
    }
}
