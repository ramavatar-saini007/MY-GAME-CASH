package com.google.firebase.messaging;

import G.AbstractC0066n;
import a0.AbstractC0091i;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class F implements Closeable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final URL f2573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile Future f2574j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AbstractC0091i f2575k;

    private F(URL url) {
        this.f2573i = url;
    }

    private byte[] h() throws IOException {
        URLConnection uRLConnectionOpenConnection = this.f2573i.openConnection();
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            byte[] bArrD = AbstractC0413b.d(AbstractC0413b.b(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                Log.v("FirebaseMessaging", "Downloaded " + bArrD.length + " bytes from " + this.f2573i);
            }
            if (bArrD.length <= 1048576) {
                return bArrD;
            }
            throw new IOException("Image exceeds max size of 1048576");
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static F j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new F(new URL(str));
        } catch (MalformedURLException unused) {
            Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + str);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(a0.j jVar) {
        try {
            jVar.c(g());
        } catch (Exception e2) {
            jVar.b(e2);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2574j.cancel(true);
    }

    public Bitmap g() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Log.i("FirebaseMessaging", "Starting download of: " + this.f2573i);
        }
        byte[] bArrH = h();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrH, 0, bArrH.length);
        if (bitmapDecodeByteArray == null) {
            throw new IOException("Failed to decode image: " + this.f2573i);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Successfully downloaded image: " + this.f2573i);
        }
        return bitmapDecodeByteArray;
    }

    public AbstractC0091i n() {
        return (AbstractC0091i) AbstractC0066n.i(this.f2575k);
    }

    public void p(ExecutorService executorService) {
        final a0.j jVar = new a0.j();
        this.f2574j = executorService.submit(new Runnable() { // from class: com.google.firebase.messaging.E
            @Override // java.lang.Runnable
            public final void run() {
                this.f2571i.o(jVar);
            }
        });
        this.f2575k = jVar.a();
    }
}
