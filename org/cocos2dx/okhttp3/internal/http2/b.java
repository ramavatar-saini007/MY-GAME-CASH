package org.cocos2dx.okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okhttp3.internal.platform.Platform;
import org.cocos2dx.okio.Buffer;
import org.cocos2dx.okio.BufferedSource;
import org.cocos2dx.okio.ByteString;
import org.cocos2dx.okio.Source;
import org.cocos2dx.okio.Timeout;

/* JADX INFO: loaded from: classes.dex */
final class b implements Closeable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final Logger f3631m = Logger.getLogger(Http2.class.getName());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final BufferedSource f3632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f3633j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f3634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final org.cocos2dx.okhttp3.internal.http2.a.C0021a f3635l;

    static final class a implements Source {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final BufferedSource f3636i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3637j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        byte f3638k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f3639l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f3640m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        short f3641n;

        a(BufferedSource bufferedSource) {
            this.f3636i = bufferedSource;
        }

        private void c() throws IOException {
            int i2 = this.f3639l;
            int iQ = b.q(this.f3636i);
            this.f3640m = iQ;
            this.f3637j = iQ;
            byte b2 = (byte) (this.f3636i.readByte() & 255);
            this.f3638k = (byte) (this.f3636i.readByte() & 255);
            Logger logger = b.f3631m;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(Http2.frameLog(true, this.f3639l, this.f3637j, b2, this.f3638k));
            }
            int i3 = this.f3636i.readInt() & Integer.MAX_VALUE;
            this.f3639l = i3;
            if (b2 != 9) {
                throw Http2.ioException("%s != TYPE_CONTINUATION", Byte.valueOf(b2));
            }
            if (i3 != i2) {
                throw Http2.ioException("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // org.cocos2dx.okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // org.cocos2dx.okio.Source
        public long read(Buffer buffer, long j2) throws IOException {
            while (true) {
                int i2 = this.f3640m;
                if (i2 != 0) {
                    long j3 = this.f3636i.read(buffer, Math.min(j2, i2));
                    if (j3 == -1) {
                        return -1L;
                    }
                    this.f3640m = (int) (((long) this.f3640m) - j3);
                    return j3;
                }
                this.f3636i.skip(this.f3641n);
                this.f3641n = (short) 0;
                if ((this.f3638k & 4) != 0) {
                    return -1L;
                }
                c();
            }
        }

        @Override // org.cocos2dx.okio.Source
        public Timeout timeout() {
            return this.f3636i.timeout();
        }
    }

    /* JADX INFO: renamed from: org.cocos2dx.okhttp3.internal.http2.b$b, reason: collision with other inner class name */
    interface InterfaceC0022b {
        void a(boolean z2, int i2, int i3, List list);

        void b();

        void c(int i2, long j2);

        void d(boolean z2, Settings settings);

        void e(int i2, int i3, List list);

        void f(int i2, ErrorCode errorCode, ByteString byteString);

        void g(int i2, ErrorCode errorCode);

        void h(boolean z2, int i2, int i3);

        void i(int i2, int i3, int i4, boolean z2);

        void j(boolean z2, int i2, BufferedSource bufferedSource, int i3);
    }

    b(BufferedSource bufferedSource, boolean z2) {
        this.f3632i = bufferedSource;
        this.f3634k = z2;
        a aVar = new a(bufferedSource);
        this.f3633j = aVar;
        this.f3635l = new org.cocos2dx.okhttp3.internal.http2.a.C0021a(4096, aVar);
    }

    static int c(int i2, byte b2, short s2) throws IOException {
        if ((b2 & 8) != 0) {
            i2--;
        }
        if (s2 <= i2) {
            return (short) (i2 - s2);
        }
        throw Http2.ioException("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s2), Integer.valueOf(i2));
    }

    private void j(InterfaceC0022b interfaceC0022b, int i2, byte b2, int i3) throws IOException {
        if (i3 == 0) {
            throw Http2.ioException("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z2 = (b2 & 1) != 0;
        if ((b2 & 32) != 0) {
            throw Http2.ioException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short s2 = (b2 & 8) != 0 ? (short) (this.f3632i.readByte() & 255) : (short) 0;
        interfaceC0022b.j(z2, i3, this.f3632i, c(i2, b2, s2));
        this.f3632i.skip(s2);
    }

    private void n(InterfaceC0022b interfaceC0022b, int i2, byte b2, int i3) throws IOException {
        if (i2 < 8) {
            throw Http2.ioException("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i2));
        }
        if (i3 != 0) {
            throw Http2.ioException("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int i4 = this.f3632i.readInt();
        int i5 = this.f3632i.readInt();
        int i6 = i2 - 8;
        ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(i5);
        if (errorCodeFromHttp2 == null) {
            throw Http2.ioException("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i5));
        }
        ByteString byteString = ByteString.EMPTY;
        if (i6 > 0) {
            byteString = this.f3632i.readByteString(i6);
        }
        interfaceC0022b.f(i4, errorCodeFromHttp2, byteString);
    }

    private List o(int i2, short s2, byte b2, int i3) throws IOException {
        a aVar = this.f3633j;
        aVar.f3640m = i2;
        aVar.f3637j = i2;
        aVar.f3641n = s2;
        aVar.f3638k = b2;
        aVar.f3639l = i3;
        this.f3635l.k();
        return this.f3635l.e();
    }

    private void p(InterfaceC0022b interfaceC0022b, int i2, byte b2, int i3) throws IOException {
        if (i3 == 0) {
            throw Http2.ioException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z2 = (b2 & 1) != 0;
        short s2 = (b2 & 8) != 0 ? (short) (this.f3632i.readByte() & 255) : (short) 0;
        if ((b2 & 32) != 0) {
            s(interfaceC0022b, i3);
            i2 -= 5;
        }
        interfaceC0022b.a(z2, i3, -1, o(c(i2, b2, s2), s2, b2, i3));
    }

    static int q(BufferedSource bufferedSource) {
        return (bufferedSource.readByte() & 255) | ((bufferedSource.readByte() & 255) << 16) | ((bufferedSource.readByte() & 255) << 8);
    }

    private void r(InterfaceC0022b interfaceC0022b, int i2, byte b2, int i3) throws IOException {
        if (i2 != 8) {
            throw Http2.ioException("TYPE_PING length != 8: %s", Integer.valueOf(i2));
        }
        if (i3 != 0) {
            throw Http2.ioException("TYPE_PING streamId != 0", new Object[0]);
        }
        interfaceC0022b.h((b2 & 1) != 0, this.f3632i.readInt(), this.f3632i.readInt());
    }

    private void s(InterfaceC0022b interfaceC0022b, int i2) {
        int i3 = this.f3632i.readInt();
        interfaceC0022b.i(i2, i3 & Integer.MAX_VALUE, (this.f3632i.readByte() & 255) + 1, (Integer.MIN_VALUE & i3) != 0);
    }

    private void t(InterfaceC0022b interfaceC0022b, int i2, byte b2, int i3) throws IOException {
        if (i2 != 5) {
            throw Http2.ioException("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i2));
        }
        if (i3 == 0) {
            throw Http2.ioException("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        s(interfaceC0022b, i3);
    }

    private void u(InterfaceC0022b interfaceC0022b, int i2, byte b2, int i3) throws IOException {
        if (i3 == 0) {
            throw Http2.ioException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short s2 = (b2 & 8) != 0 ? (short) (this.f3632i.readByte() & 255) : (short) 0;
        interfaceC0022b.e(i3, this.f3632i.readInt() & Integer.MAX_VALUE, o(c(i2 - 4, b2, s2), s2, b2, i3));
    }

    private void v(InterfaceC0022b interfaceC0022b, int i2, byte b2, int i3) throws IOException {
        if (i2 != 4) {
            throw Http2.ioException("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i2));
        }
        if (i3 == 0) {
            throw Http2.ioException("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int i4 = this.f3632i.readInt();
        ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(i4);
        if (errorCodeFromHttp2 == null) {
            throw Http2.ioException("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i4));
        }
        interfaceC0022b.g(i3, errorCodeFromHttp2);
    }

    private void w(InterfaceC0022b interfaceC0022b, int i2, byte b2, int i3) throws IOException {
        if (i3 != 0) {
            throw Http2.ioException("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b2 & 1) != 0) {
            if (i2 != 0) {
                throw Http2.ioException("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            interfaceC0022b.b();
            return;
        }
        if (i2 % 6 != 0) {
            throw Http2.ioException("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i2));
        }
        Settings settings = new Settings();
        for (int i4 = 0; i4 < i2; i4 += 6) {
            int i5 = this.f3632i.readShort() & 65535;
            int i6 = this.f3632i.readInt();
            if (i5 == 2) {
                if (i6 != 0 && i6 != 1) {
                    throw Http2.ioException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
            } else if (i5 == 3) {
                i5 = 4;
            } else if (i5 != 4) {
                if (i5 == 5 && (i6 < 16384 || i6 > 16777215)) {
                    throw Http2.ioException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i6));
                }
            } else {
                if (i6 < 0) {
                    throw Http2.ioException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                }
                i5 = 7;
            }
            settings.set(i5, i6);
        }
        interfaceC0022b.d(false, settings);
    }

    private void x(InterfaceC0022b interfaceC0022b, int i2, byte b2, int i3) throws IOException {
        if (i2 != 4) {
            throw Http2.ioException("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i2));
        }
        long j2 = ((long) this.f3632i.readInt()) & 2147483647L;
        if (j2 == 0) {
            throw Http2.ioException("windowSizeIncrement was 0", Long.valueOf(j2));
        }
        interfaceC0022b.c(i3, j2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f3632i.close();
    }

    public boolean g(boolean z2, InterfaceC0022b interfaceC0022b) throws IOException {
        try {
            this.f3632i.require(9L);
            int iQ = q(this.f3632i);
            if (iQ < 0 || iQ > 16384) {
                throw Http2.ioException("FRAME_SIZE_ERROR: %s", Integer.valueOf(iQ));
            }
            byte b2 = (byte) (this.f3632i.readByte() & 255);
            if (z2 && b2 != 4) {
                throw Http2.ioException("Expected a SETTINGS frame but was %s", Byte.valueOf(b2));
            }
            byte b3 = (byte) (this.f3632i.readByte() & 255);
            int i2 = this.f3632i.readInt() & Integer.MAX_VALUE;
            Logger logger = f3631m;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(Http2.frameLog(true, i2, iQ, b2, b3));
            }
            switch (b2) {
                case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                    j(interfaceC0022b, iQ, b3, i2);
                    return true;
                case 1:
                    p(interfaceC0022b, iQ, b3, i2);
                    return true;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    t(interfaceC0022b, iQ, b3, i2);
                    return true;
                case 3:
                    v(interfaceC0022b, iQ, b3, i2);
                    return true;
                case Platform.INFO /* 4 */:
                    w(interfaceC0022b, iQ, b3, i2);
                    return true;
                case Platform.WARN /* 5 */:
                    u(interfaceC0022b, iQ, b3, i2);
                    return true;
                case 6:
                    r(interfaceC0022b, iQ, b3, i2);
                    return true;
                case 7:
                    n(interfaceC0022b, iQ, b3, i2);
                    return true;
                case 8:
                    x(interfaceC0022b, iQ, b3, i2);
                    return true;
                default:
                    this.f3632i.skip(iQ);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    public void h(InterfaceC0022b interfaceC0022b) throws IOException {
        if (this.f3634k) {
            if (!g(true, interfaceC0022b)) {
                throw Http2.ioException("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        BufferedSource bufferedSource = this.f3632i;
        ByteString byteString = Http2.CONNECTION_PREFACE;
        ByteString byteString2 = bufferedSource.readByteString(byteString.size());
        Logger logger = f3631m;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(Util.format("<< CONNECTION %s", byteString2.hex()));
        }
        if (!byteString.equals(byteString2)) {
            throw Http2.ioException("Expected a connection header but was %s", byteString2.utf8());
        }
    }
}
