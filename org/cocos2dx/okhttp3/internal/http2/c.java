package org.cocos2dx.okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okio.Buffer;
import org.cocos2dx.okio.BufferedSink;

/* JADX INFO: loaded from: classes.dex */
final class c implements Closeable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Logger f3642o = Logger.getLogger(Http2.class.getName());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final BufferedSink f3643i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f3644j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Buffer f3645k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3646l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3647m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final a.b f3648n;

    c(BufferedSink bufferedSink, boolean z2) {
        this.f3643i = bufferedSink;
        this.f3644j = z2;
        Buffer buffer = new Buffer();
        this.f3645k = buffer;
        this.f3648n = new a.b(buffer);
        this.f3646l = 16384;
    }

    private void y(int i2, long j2) {
        while (j2 > 0) {
            int iMin = (int) Math.min(this.f3646l, j2);
            long j3 = iMin;
            j2 -= j3;
            n(i2, iMin, (byte) 9, j2 == 0 ? (byte) 4 : (byte) 0);
            this.f3643i.write(this.f3645k, j3);
        }
    }

    private static void z(BufferedSink bufferedSink, int i2) {
        bufferedSink.writeByte((i2 >>> 16) & 255);
        bufferedSink.writeByte((i2 >>> 8) & 255);
        bufferedSink.writeByte(i2 & 255);
    }

    public synchronized void c(Settings settings) {
        try {
            if (this.f3647m) {
                throw new IOException("closed");
            }
            this.f3646l = settings.getMaxFrameSize(this.f3646l);
            if (settings.getHeaderTableSize() != -1) {
                this.f3648n.e(settings.getHeaderTableSize());
            }
            n(0, 0, (byte) 4, (byte) 1);
            this.f3643i.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f3647m = true;
        this.f3643i.close();
    }

    public synchronized void flush() {
        if (this.f3647m) {
            throw new IOException("closed");
        }
        this.f3643i.flush();
    }

    public synchronized void g() {
        try {
            if (this.f3647m) {
                throw new IOException("closed");
            }
            if (this.f3644j) {
                Logger logger = f3642o;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(Util.format(">> CONNECTION %s", Http2.CONNECTION_PREFACE.hex()));
                }
                this.f3643i.write(Http2.CONNECTION_PREFACE.toByteArray());
                this.f3643i.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void h(boolean z2, int i2, Buffer buffer, int i3) {
        if (this.f3647m) {
            throw new IOException("closed");
        }
        j(i2, z2 ? (byte) 1 : (byte) 0, buffer, i3);
    }

    void j(int i2, byte b2, Buffer buffer, int i3) {
        n(i2, i3, (byte) 0, b2);
        if (i3 > 0) {
            this.f3643i.write(buffer, i3);
        }
    }

    public void n(int i2, int i3, byte b2, byte b3) {
        Logger logger = f3642o;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(Http2.frameLog(false, i2, i3, b2, b3));
        }
        int i4 = this.f3646l;
        if (i3 > i4) {
            throw Http2.illegalArgument("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i4), Integer.valueOf(i3));
        }
        if ((Integer.MIN_VALUE & i2) != 0) {
            throw Http2.illegalArgument("reserved bit set: %s", Integer.valueOf(i2));
        }
        z(this.f3643i, i3);
        this.f3643i.writeByte(b2 & 255);
        this.f3643i.writeByte(b3 & 255);
        this.f3643i.writeInt(i2 & Integer.MAX_VALUE);
    }

    public synchronized void o(int i2, ErrorCode errorCode, byte[] bArr) {
        try {
            if (this.f3647m) {
                throw new IOException("closed");
            }
            if (errorCode.httpCode == -1) {
                throw Http2.illegalArgument("errorCode.httpCode == -1", new Object[0]);
            }
            n(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.f3643i.writeInt(i2);
            this.f3643i.writeInt(errorCode.httpCode);
            if (bArr.length > 0) {
                this.f3643i.write(bArr);
            }
            this.f3643i.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    void p(boolean z2, int i2, List list) throws IOException {
        if (this.f3647m) {
            throw new IOException("closed");
        }
        this.f3648n.g(list);
        long size = this.f3645k.size();
        int iMin = (int) Math.min(this.f3646l, size);
        long j2 = iMin;
        byte b2 = size == j2 ? (byte) 4 : (byte) 0;
        if (z2) {
            b2 = (byte) (b2 | 1);
        }
        n(i2, iMin, (byte) 1, b2);
        this.f3643i.write(this.f3645k, j2);
        if (size > j2) {
            y(i2, size - j2);
        }
    }

    public int q() {
        return this.f3646l;
    }

    public synchronized void r(boolean z2, int i2, int i3) {
        if (this.f3647m) {
            throw new IOException("closed");
        }
        n(0, 8, (byte) 6, z2 ? (byte) 1 : (byte) 0);
        this.f3643i.writeInt(i2);
        this.f3643i.writeInt(i3);
        this.f3643i.flush();
    }

    public synchronized void s(int i2, int i3, List list) {
        if (this.f3647m) {
            throw new IOException("closed");
        }
        this.f3648n.g(list);
        long size = this.f3645k.size();
        int iMin = (int) Math.min(this.f3646l - 4, size);
        long j2 = iMin;
        n(i2, iMin + 4, (byte) 5, size == j2 ? (byte) 4 : (byte) 0);
        this.f3643i.writeInt(i3 & Integer.MAX_VALUE);
        this.f3643i.write(this.f3645k, j2);
        if (size > j2) {
            y(i2, size - j2);
        }
    }

    public synchronized void t(int i2, ErrorCode errorCode) {
        if (this.f3647m) {
            throw new IOException("closed");
        }
        if (errorCode.httpCode == -1) {
            throw new IllegalArgumentException();
        }
        n(i2, 4, (byte) 3, (byte) 0);
        this.f3643i.writeInt(errorCode.httpCode);
        this.f3643i.flush();
    }

    public synchronized void u(Settings settings) {
        int i2;
        try {
            if (this.f3647m) {
                throw new IOException("closed");
            }
            int i3 = 0;
            n(0, settings.size() * 6, (byte) 4, (byte) 0);
            while (i3 < 10) {
                if (settings.isSet(i3)) {
                    if (i3 == 4) {
                        i2 = 3;
                    } else {
                        i2 = i3 == 7 ? 4 : i3;
                    }
                    this.f3643i.writeShort(i2);
                    this.f3643i.writeInt(settings.get(i3));
                }
                i3++;
            }
            this.f3643i.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void v(boolean z2, int i2, List list) {
        if (this.f3647m) {
            throw new IOException("closed");
        }
        p(z2, i2, list);
    }

    public synchronized void w(boolean z2, int i2, int i3, List list) {
        if (this.f3647m) {
            throw new IOException("closed");
        }
        p(z2, i2, list);
    }

    public synchronized void x(int i2, long j2) {
        if (this.f3647m) {
            throw new IOException("closed");
        }
        if (j2 == 0 || j2 > 2147483647L) {
            throw Http2.illegalArgument("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j2));
        }
        n(i2, 4, (byte) 8, (byte) 0);
        this.f3643i.writeInt((int) j2);
        this.f3643i.flush();
    }
}
