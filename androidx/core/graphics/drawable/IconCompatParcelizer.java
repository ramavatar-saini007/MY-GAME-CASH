package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f611a = aVar.p(iconCompat.f611a, 1);
        iconCompat.f613c = aVar.j(iconCompat.f613c, 2);
        iconCompat.f614d = aVar.r(iconCompat.f614d, 3);
        iconCompat.f615e = aVar.p(iconCompat.f615e, 4);
        iconCompat.f616f = aVar.p(iconCompat.f616f, 5);
        iconCompat.f617g = (ColorStateList) aVar.r(iconCompat.f617g, 6);
        iconCompat.f619i = aVar.t(iconCompat.f619i, 7);
        iconCompat.i();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.j(aVar.f());
        int i2 = iconCompat.f611a;
        if (-1 != i2) {
            aVar.F(i2, 1);
        }
        byte[] bArr = iconCompat.f613c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f614d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i3 = iconCompat.f615e;
        if (i3 != 0) {
            aVar.F(i3, 4);
        }
        int i4 = iconCompat.f616f;
        if (i4 != 0) {
            aVar.F(i4, 5);
        }
        ColorStateList colorStateList = iconCompat.f617g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f619i;
        if (str != null) {
            aVar.J(str, 7);
        }
    }
}
