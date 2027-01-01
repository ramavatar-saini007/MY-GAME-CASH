package org.cocos2dx.lib;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CountDownLatch f3453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean[] f3454j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f3455k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f3456l;

    b(CountDownLatch countDownLatch, boolean[] zArr, int i2, String str) {
        this.f3453i = countDownLatch;
        this.f3454j = zArr;
        this.f3455k = i2;
        this.f3456l = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f3454j[0] = Cocos2dxWebViewHelper._shouldStartLoading(this.f3455k, this.f3456l);
        this.f3453i.countDown();
    }
}
