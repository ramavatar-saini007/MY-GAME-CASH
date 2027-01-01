package org.cocos2dx.lib;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.widget.FrameLayout;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class Cocos2dxWebViewHelper {
    private static final String TAG = "Cocos2dxWebViewHelper";
    private static Cocos2dxActivity sCocos2dxActivity;
    private static Handler sHandler;
    private static FrameLayout sLayout;
    private static int viewTag;
    private static SparseArray<Cocos2dxWebView> webViews;

    class a implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3418i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3419j;

        a(int i2, String str) {
            this.f3418i = i2;
            this.f3419j = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3418i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.loadUrl(this.f3419j);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3420i;

        b(int i2) {
            this.f3420i = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3420i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.stopLoading();
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3421i;

        c(int i2) {
            this.f3421i = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3421i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.reload();
            }
        }
    }

    class d implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f3422a;

        d(int i2) {
            this.f3422a = i2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3422a);
            return Boolean.valueOf(cocos2dxWebView != null && cocos2dxWebView.canGoBack());
        }
    }

    class e implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f3423a;

        e(int i2) {
            this.f3423a = i2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3423a);
            return Boolean.valueOf(cocos2dxWebView != null && cocos2dxWebView.canGoForward());
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3424i;

        f(int i2) {
            this.f3424i = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3424i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.goBack();
            }
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3425i;

        g(int i2) {
            this.f3425i = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3425i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.goForward();
            }
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3426i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3427j;

        h(int i2, String str) {
            this.f3426i = i2;
            this.f3427j = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3426i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.loadUrl("javascript:" + this.f3427j);
            }
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3428i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f3429j;

        i(int i2, boolean z2) {
            this.f3428i = i2;
            this.f3429j = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3428i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.setScalesPageToFit(this.f3429j);
            }
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3430i;

        j(int i2) {
            this.f3430i = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = new Cocos2dxWebView(Cocos2dxWebViewHelper.sCocos2dxActivity, this.f3430i);
            Cocos2dxWebViewHelper.sLayout.addView(cocos2dxWebView, new FrameLayout.LayoutParams(-2, -2));
            Cocos2dxWebViewHelper.webViews.put(this.f3430i, cocos2dxWebView);
        }
    }

    class k implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3431i;

        k(int i2) {
            this.f3431i = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3431i);
            if (cocos2dxWebView != null) {
                Cocos2dxWebViewHelper.webViews.remove(this.f3431i);
                Cocos2dxWebViewHelper.sLayout.removeView(cocos2dxWebView);
                cocos2dxWebView.destroy();
            }
        }
    }

    class l implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3432i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f3433j;

        l(int i2, boolean z2) {
            this.f3432i = i2;
            this.f3433j = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3432i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.setVisibility(this.f3433j ? 0 : 8);
            }
        }
    }

    class m implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3434i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f3435j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f3436k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f3437l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f3438m;

        m(int i2, int i3, int i4, int i5, int i6) {
            this.f3434i = i2;
            this.f3435j = i3;
            this.f3436k = i4;
            this.f3437l = i5;
            this.f3438m = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3434i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.setWebViewRect(this.f3435j, this.f3436k, this.f3437l, this.f3438m);
            }
        }
    }

    class n implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3439i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f3440j;

        n(int i2, boolean z2) {
            this.f3439i = i2;
            this.f3440j = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3439i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.setBackgroundColor(this.f3440j ? 0 : -1);
                cocos2dxWebView.setLayerType(1, null);
            }
        }
    }

    class o implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3441i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3442j;

        o(int i2, String str) {
            this.f3441i = i2;
            this.f3442j = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3441i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.setJavascriptInterfaceScheme(this.f3442j);
            }
        }
    }

    class p implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3443i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3444j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f3445k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f3446l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f3447m;

        p(int i2, String str, String str2, String str3, String str4) {
            this.f3443i = i2;
            this.f3444j = str;
            this.f3445k = str2;
            this.f3446l = str3;
            this.f3447m = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3443i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.loadDataWithBaseURL(this.f3444j, this.f3445k, this.f3446l, this.f3447m, null);
            }
        }
    }

    class q implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3448i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3449j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f3450k;

        q(int i2, String str, String str2) {
            this.f3448i = i2;
            this.f3449j = str;
            this.f3450k = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3448i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.loadDataWithBaseURL(this.f3449j, this.f3450k, null, null, null);
            }
        }
    }

    class r implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f3451i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3452j;

        r(int i2, String str) {
            this.f3451i = i2;
            this.f3452j = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(this.f3451i);
            if (cocos2dxWebView != null) {
                cocos2dxWebView.loadUrl(this.f3452j);
            }
        }
    }

    public Cocos2dxWebViewHelper(FrameLayout frameLayout) {
        sLayout = frameLayout;
        sHandler = new Handler(Looper.myLooper());
        sCocos2dxActivity = (Cocos2dxActivity) Cocos2dxActivity.getContext();
        webViews = new SparseArray<>();
    }

    public static void _didFailLoading(int i2, String str) {
        didFailLoading(i2, str);
    }

    public static void _didFinishLoading(int i2, String str) {
        didFinishLoading(i2, str);
    }

    public static void _onJsCallback(int i2, String str) {
        onJsCallback(i2, str);
    }

    public static boolean _shouldStartLoading(int i2, String str) {
        return !shouldStartLoading(i2, str);
    }

    public static <T> T callInMainThread(Callable<T> callable) {
        FutureTask futureTask = new FutureTask(callable);
        sHandler.post(futureTask);
        return (T) futureTask.get();
    }

    public static boolean canGoBack(int i2) {
        try {
            return ((Boolean) callInMainThread(new d(i2))).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            return false;
        }
    }

    public static boolean canGoForward(int i2) {
        try {
            return ((Boolean) callInMainThread(new e(i2))).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            return false;
        }
    }

    public static int createWebView() {
        sCocos2dxActivity.runOnUiThread(new j(viewTag));
        int i2 = viewTag;
        viewTag = i2 + 1;
        return i2;
    }

    private static native void didFailLoading(int i2, String str);

    private static native void didFinishLoading(int i2, String str);

    public static void evaluateJS(int i2, String str) {
        sCocos2dxActivity.runOnUiThread(new h(i2, str));
    }

    public static void goBack(int i2) {
        sCocos2dxActivity.runOnUiThread(new f(i2));
    }

    public static void goForward(int i2) {
        sCocos2dxActivity.runOnUiThread(new g(i2));
    }

    public static void loadData(int i2, String str, String str2, String str3, String str4) {
        sCocos2dxActivity.runOnUiThread(new p(i2, str4, str, str2, str3));
    }

    public static void loadFile(int i2, String str) {
        sCocos2dxActivity.runOnUiThread(new a(i2, str));
    }

    public static void loadHTMLString(int i2, String str, String str2) {
        sCocos2dxActivity.runOnUiThread(new q(i2, str2, str));
    }

    public static void loadUrl(int i2, String str) {
        sCocos2dxActivity.runOnUiThread(new r(i2, str));
    }

    private static native void onJsCallback(int i2, String str);

    public static void reload(int i2) {
        sCocos2dxActivity.runOnUiThread(new c(i2));
    }

    public static void removeWebView(int i2) {
        sCocos2dxActivity.runOnUiThread(new k(i2));
    }

    public static void setBackgroundTransparent(int i2, boolean z2) {
        sCocos2dxActivity.runOnUiThread(new n(i2, z2));
    }

    public static void setJavascriptInterfaceScheme(int i2, String str) {
        sCocos2dxActivity.runOnUiThread(new o(i2, str));
    }

    public static void setScalesPageToFit(int i2, boolean z2) {
        sCocos2dxActivity.runOnUiThread(new i(i2, z2));
    }

    public static void setVisible(int i2, boolean z2) {
        sCocos2dxActivity.runOnUiThread(new l(i2, z2));
    }

    public static void setWebViewRect(int i2, int i3, int i4, int i5, int i6) {
        sCocos2dxActivity.runOnUiThread(new m(i2, i3, i4, i5, i6));
    }

    private static native boolean shouldStartLoading(int i2, String str);

    public static void stopLoading(int i2) {
        sCocos2dxActivity.runOnUiThread(new b(i2));
    }
}
