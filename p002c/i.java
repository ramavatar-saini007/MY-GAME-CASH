package p002c;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final D[] f673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final D[] f674d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f675e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f676f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f677g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f678h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f679i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f680j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public PendingIntent f681k;

        public a(int i2, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i2 != 0 ? IconCompat.b(null, "", i2) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f681k;
        }

        public boolean b() {
            return this.f675e;
        }

        public Bundle c() {
            return this.f671a;
        }

        public int d() {
            return this.f679i;
        }

        public IconCompat e() {
            int i2;
            if (this.f672b == null && (i2 = this.f679i) != 0) {
                this.f672b = IconCompat.b(null, "", i2);
            }
            return this.f672b;
        }

        public D[] f() {
            return this.f673c;
        }

        public int g() {
            return this.f677g;
        }

        public boolean h() {
            return this.f676f;
        }

        public CharSequence i() {
            return this.f680j;
        }

        public boolean j() {
            return this.f678h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, D[] dArr, D[] dArr2, boolean z2, int i2, boolean z3, boolean z4) {
            this.f676f = true;
            this.f672b = iconCompat;
            if (iconCompat != null && iconCompat.g() == 2) {
                this.f679i = iconCompat.c();
            }
            this.f680j = e.d(charSequence);
            this.f681k = pendingIntent;
            this.f671a = bundle == null ? new Bundle() : bundle;
            this.f673c = dArr;
            this.f674d = dArr2;
            this.f675e = z2;
            this.f677g = i2;
            this.f676f = z3;
            this.f678h = z4;
        }
    }

    public static class b extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f682e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Bitmap f683f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f684g;

        @Override // c.i.f
        public void b(h hVar) {
            Notification.BigPictureStyle bigPictureStyleBigPicture = new Notification.BigPictureStyle(hVar.a()).setBigContentTitle(this.f729b).bigPicture(this.f682e);
            if (this.f684g) {
                bigPictureStyleBigPicture.bigLargeIcon(this.f683f);
            }
            if (this.f731d) {
                bigPictureStyleBigPicture.setSummaryText(this.f730c);
            }
        }

        public b g(Bitmap bitmap) {
            this.f683f = bitmap;
            this.f684g = true;
            return this;
        }

        public b h(Bitmap bitmap) {
            this.f682e = bitmap;
            return this;
        }
    }

    public static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f685e;

        @Override // c.i.f
        public void b(h hVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(hVar.a()).setBigContentTitle(this.f729b).bigText(this.f685e);
            if (this.f731d) {
                bigTextStyleBigText.setSummaryText(this.f730c);
            }
        }

        public c g(CharSequence charSequence) {
            this.f685e = e.d(charSequence);
            return this;
        }
    }

    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    public static class e {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        String f686A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        Bundle f687B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        int f688C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        int f689D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        Notification f690E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        RemoteViews f691F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        RemoteViews f692G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        RemoteViews f693H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        String f694I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        int f695J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        String f696K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        long f697L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        int f698M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        boolean f699N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        Notification f700O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public ArrayList f701P;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ArrayList f704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        CharSequence f705d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f706e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        PendingIntent f707f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        PendingIntent f708g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        RemoteViews f709h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Bitmap f710i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        CharSequence f711j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f712k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f713l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f714m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f715n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        f f716o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        CharSequence f717p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        CharSequence[] f718q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f719r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f720s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f721t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        String f722u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f723v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        String f724w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f725x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f726y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        boolean f727z;

        public e(Context context, String str) {
            this.f703b = new ArrayList();
            this.f704c = new ArrayList();
            this.f714m = true;
            this.f725x = false;
            this.f688C = 0;
            this.f689D = 0;
            this.f695J = 0;
            this.f698M = 0;
            Notification notification = new Notification();
            this.f700O = notification;
            this.f702a = context;
            this.f694I = str;
            notification.when = System.currentTimeMillis();
            this.f700O.audioStreamType = -1;
            this.f713l = 0;
            this.f701P = new ArrayList();
            this.f699N = true;
        }

        protected static CharSequence d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private Bitmap e(Bitmap bitmap) {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.f702a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(p001b.a.f633b);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(p001b.a.f632a);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
            return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
        }

        private void n(int i2, boolean z2) {
            if (z2) {
                Notification notification = this.f700O;
                notification.flags = i2 | notification.flags;
            } else {
                Notification notification2 = this.f700O;
                notification2.flags = (~i2) & notification2.flags;
            }
        }

        public e A(long j2) {
            this.f700O.when = j2;
            return this;
        }

        public e a(int i2, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f703b.add(new a(i2, charSequence, pendingIntent));
            return this;
        }

        public Notification b() {
            return new B(this).c();
        }

        public Bundle c() {
            if (this.f687B == null) {
                this.f687B = new Bundle();
            }
            return this.f687B;
        }

        public e f(boolean z2) {
            n(16, z2);
            return this;
        }

        public e g(String str) {
            this.f694I = str;
            return this;
        }

        public e h(int i2) {
            this.f688C = i2;
            return this;
        }

        public e i(PendingIntent pendingIntent) {
            this.f707f = pendingIntent;
            return this;
        }

        public e j(CharSequence charSequence) {
            this.f706e = d(charSequence);
            return this;
        }

        public e k(CharSequence charSequence) {
            this.f705d = d(charSequence);
            return this;
        }

        public e l(int i2) {
            Notification notification = this.f700O;
            notification.defaults = i2;
            if ((i2 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e m(PendingIntent pendingIntent) {
            this.f700O.deleteIntent = pendingIntent;
            return this;
        }

        public e o(Bitmap bitmap) {
            this.f710i = e(bitmap);
            return this;
        }

        public e p(int i2, int i3, int i4) {
            Notification notification = this.f700O;
            notification.ledARGB = i2;
            notification.ledOnMS = i3;
            notification.ledOffMS = i4;
            notification.flags = ((i3 == 0 || i4 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e q(boolean z2) {
            this.f725x = z2;
            return this;
        }

        public e r(int i2) {
            this.f712k = i2;
            return this;
        }

        public e s(int i2) {
            this.f713l = i2;
            return this;
        }

        public e t(boolean z2) {
            this.f714m = z2;
            return this;
        }

        public e u(int i2) {
            this.f700O.icon = i2;
            return this;
        }

        public e v(Uri uri) {
            Notification notification = this.f700O;
            notification.sound = uri;
            notification.audioStreamType = -1;
            notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            return this;
        }

        public e w(f fVar) {
            if (this.f716o != fVar) {
                this.f716o = fVar;
                if (fVar != null) {
                    fVar.f(this);
                }
            }
            return this;
        }

        public e x(CharSequence charSequence) {
            this.f700O.tickerText = d(charSequence);
            return this;
        }

        public e y(long[] jArr) {
            this.f700O.vibrate = jArr;
            return this;
        }

        public e z(int i2) {
            this.f689D = i2;
            return this;
        }

        public e(Context context) {
            this(context, null);
        }
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected e f728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f731d = false;

        public abstract void b(h hVar);

        public RemoteViews c(h hVar) {
            return null;
        }

        public RemoteViews d(h hVar) {
            return null;
        }

        public RemoteViews e(h hVar) {
            return null;
        }

        public void f(e eVar) {
            if (this.f728a != eVar) {
                this.f728a = eVar;
                if (eVar != null) {
                    eVar.w(this);
                }
            }
        }

        public void a(Bundle bundle) {
        }
    }
}
