package p002c;

import android.app.Notification;
import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class B implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Notification.Builder f661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i.e f662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RemoteViews f663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteViews f664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f665e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f666f = new Bundle();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RemoteViews f668h;

    B(i.e eVar) {
        this.f662b = eVar;
        if (Build.VERSION.SDK_INT >= 26) {
            o.a();
            this.f661a = n.a(eVar.f702a, eVar.f694I);
        } else {
            this.f661a = new Notification.Builder(eVar.f702a);
        }
        Notification notification = eVar.f700O;
        this.f661a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f709h).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f705d).setContentText(eVar.f706e).setContentInfo(eVar.f711j).setContentIntent(eVar.f707f).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f708g, (notification.flags & 128) != 0).setLargeIcon(eVar.f710i).setNumber(eVar.f712k).setProgress(eVar.f719r, eVar.f720s, eVar.f721t);
        this.f661a.setSubText(eVar.f717p).setUsesChronometer(eVar.f715n).setPriority(eVar.f713l);
        Iterator it = eVar.f703b.iterator();
        while (it.hasNext()) {
            b((i.a) it.next());
        }
        Bundle bundle = eVar.f687B;
        if (bundle != null) {
            this.f666f.putAll(bundle);
        }
        this.f663c = eVar.f691F;
        this.f664d = eVar.f692G;
        this.f661a.setShowWhen(eVar.f714m);
        this.f661a.setLocalOnly(eVar.f725x).setGroup(eVar.f722u).setGroupSummary(eVar.f723v).setSortKey(eVar.f724w);
        this.f667g = eVar.f698M;
        this.f661a.setCategory(eVar.f686A).setColor(eVar.f688C).setVisibility(eVar.f689D).setPublicVersion(eVar.f690E).setSound(notification.sound, notification.audioAttributes);
        Iterator it2 = eVar.f701P.iterator();
        while (it2.hasNext()) {
            this.f661a.addPerson((String) it2.next());
        }
        this.f668h = eVar.f693H;
        if (eVar.f704c.size() > 0) {
            Bundle bundle2 = eVar.c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle();
            for (int i2 = 0; i2 < eVar.f704c.size(); i2++) {
                bundle3.putBundle(Integer.toString(i2), C.a((i.a) eVar.f704c.get(i2)));
            }
            bundle2.putBundle("invisible_actions", bundle3);
            eVar.c().putBundle("android.car.EXTENSIONS", bundle2);
            this.f666f.putBundle("android.car.EXTENSIONS", bundle2);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 24) {
            this.f661a.setExtras(eVar.f687B).setRemoteInputHistory(eVar.f718q);
            RemoteViews remoteViews = eVar.f691F;
            if (remoteViews != null) {
                this.f661a.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = eVar.f692G;
            if (remoteViews2 != null) {
                this.f661a.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = eVar.f693H;
            if (remoteViews3 != null) {
                this.f661a.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (i3 >= 26) {
            this.f661a.setBadgeIconType(eVar.f695J).setShortcutId(eVar.f696K).setTimeoutAfter(eVar.f697L).setGroupAlertBehavior(eVar.f698M);
            if (eVar.f727z) {
                this.f661a.setColorized(eVar.f726y);
            }
            if (!TextUtils.isEmpty(eVar.f694I)) {
                this.f661a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i3 >= 29) {
            this.f661a.setAllowSystemGeneratedContextualActions(eVar.f699N);
            this.f661a.setBubbleMetadata(i.d.a(null));
        }
    }

    private void b(i.a aVar) {
        Notification.Action.Builder builder;
        if (Build.VERSION.SDK_INT >= 23) {
            IconCompat iconCompatE = aVar.e();
            m.a();
            builder = l.a(iconCompatE == null ? null : iconCompatE.k(), aVar.i(), aVar.a());
        } else {
            builder = new Notification.Action.Builder(aVar.d(), aVar.i(), aVar.a());
        }
        if (aVar.f() != null) {
            for (RemoteInput remoteInput : D.b(aVar.f())) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            builder.setAllowGeneratedReplies(aVar.b());
        }
        bundle.putInt("android.support.action.semanticAction", aVar.g());
        if (i2 >= 28) {
            builder.setSemanticAction(aVar.g());
        }
        if (i2 >= 29) {
            builder.setContextual(aVar.j());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.h());
        builder.addExtras(bundle);
        this.f661a.addAction(builder.build());
    }

    private void e(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // p002c.h
    public Notification.Builder a() {
        return this.f661a;
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsE;
        RemoteViews remoteViewsC;
        i.f fVar = this.f662b.f716o;
        if (fVar != null) {
            fVar.b(this);
        }
        RemoteViews remoteViewsD = fVar != null ? fVar.d(this) : null;
        Notification notificationD = d();
        if (remoteViewsD != null) {
            notificationD.contentView = remoteViewsD;
        } else {
            RemoteViews remoteViews = this.f662b.f691F;
            if (remoteViews != null) {
                notificationD.contentView = remoteViews;
            }
        }
        if (fVar != null && (remoteViewsC = fVar.c(this)) != null) {
            notificationD.bigContentView = remoteViewsC;
        }
        if (fVar != null && (remoteViewsE = this.f662b.f716o.e(this)) != null) {
            notificationD.headsUpContentView = remoteViewsE;
        }
        if (fVar != null && (bundleA = i.a(notificationD)) != null) {
            fVar.a(bundleA);
        }
        return notificationD;
    }

    protected Notification d() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            return this.f661a.build();
        }
        if (i2 >= 24) {
            Notification notificationBuild = this.f661a.build();
            if (this.f667g != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && this.f667g == 2) {
                    e(notificationBuild);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && this.f667g == 1) {
                    e(notificationBuild);
                }
            }
            return notificationBuild;
        }
        this.f661a.setExtras(this.f666f);
        Notification notificationBuild2 = this.f661a.build();
        RemoteViews remoteViews = this.f663c;
        if (remoteViews != null) {
            notificationBuild2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.f664d;
        if (remoteViews2 != null) {
            notificationBuild2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.f668h;
        if (remoteViews3 != null) {
            notificationBuild2.headsUpContentView = remoteViews3;
        }
        if (this.f667g != 0) {
            if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) != 0 && this.f667g == 2) {
                e(notificationBuild2);
            }
            if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) == 0 && this.f667g == 1) {
                e(notificationBuild2);
            }
        }
        return notificationBuild2;
    }
}
