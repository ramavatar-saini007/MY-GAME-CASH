package org.cocos2dx.okhttp3.internal.ws;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import org.cocos2dx.okio.Buffer;
import org.cocos2dx.okio.BufferedSource;
import org.cocos2dx.okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
final class WebSocketReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f3692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final BufferedSource f3693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final FrameCallback f3694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f3695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f3696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f3697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f3698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f3699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Buffer f3700i = new Buffer();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Buffer f3701j = new Buffer();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final byte[] f3702k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Buffer.UnsafeCursor f3703l;

    public interface FrameCallback {
        void onReadClose(int i2, String str);

        void onReadMessage(String str);

        void onReadMessage(ByteString byteString);

        void onReadPing(ByteString byteString);

        void onReadPong(ByteString byteString);
    }

    WebSocketReader(boolean z2, BufferedSource bufferedSource, FrameCallback frameCallback) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        if (frameCallback == null) {
            throw new NullPointerException("frameCallback == null");
        }
        this.f3692a = z2;
        this.f3693b = bufferedSource;
        this.f3694c = frameCallback;
        this.f3702k = z2 ? null : new byte[4];
        this.f3703l = z2 ? null : new Buffer.UnsafeCursor();
    }

    private void b() throws ProtocolException {
        short s2;
        String utf8;
        long j2 = this.f3697f;
        if (j2 > 0) {
            this.f3693b.readFully(this.f3700i, j2);
            if (!this.f3692a) {
                this.f3700i.readAndWriteUnsafe(this.f3703l);
                this.f3703l.seek(0L);
                WebSocketProtocol.toggleMask(this.f3703l, this.f3702k);
                this.f3703l.close();
            }
        }
        switch (this.f3696e) {
            case 8:
                long size = this.f3700i.size();
                if (size == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (size != 0) {
                    s2 = this.f3700i.readShort();
                    utf8 = this.f3700i.readUtf8();
                    String strCloseCodeExceptionMessage = WebSocketProtocol.closeCodeExceptionMessage(s2);
                    if (strCloseCodeExceptionMessage != null) {
                        throw new ProtocolException(strCloseCodeExceptionMessage);
                    }
                } else {
                    s2 = 1005;
                    utf8 = "";
                }
                this.f3694c.onReadClose(s2, utf8);
                this.f3695d = true;
                return;
            case 9:
                this.f3694c.onReadPing(this.f3700i.readByteString());
                return;
            case 10:
                this.f3694c.onReadPong(this.f3700i.readByteString());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.f3696e));
        }
    }

    private void c() throws IOException {
        if (this.f3695d) {
            throw new IOException("closed");
        }
        long jTimeoutNanos = this.f3693b.timeout().timeoutNanos();
        this.f3693b.timeout().clearTimeout();
        try {
            byte b2 = this.f3693b.readByte();
            this.f3693b.timeout().timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            this.f3696e = b2 & 15;
            boolean z2 = (b2 & 128) != 0;
            this.f3698g = z2;
            boolean z3 = (b2 & 8) != 0;
            this.f3699h = z3;
            if (z3 && !z2) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z4 = (b2 & 64) != 0;
            boolean z5 = (b2 & 32) != 0;
            boolean z6 = (b2 & 16) != 0;
            if (z4 || z5 || z6) {
                throw new ProtocolException("Reserved flags are unsupported.");
            }
            byte b3 = this.f3693b.readByte();
            boolean z7 = (b3 & 128) != 0;
            if (z7 == this.f3692a) {
                throw new ProtocolException(this.f3692a ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j2 = b3 & 127;
            this.f3697f = j2;
            if (j2 == 126) {
                this.f3697f = ((long) this.f3693b.readShort()) & 65535;
            } else if (j2 == 127) {
                long j3 = this.f3693b.readLong();
                this.f3697f = j3;
                if (j3 < 0) {
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f3697f) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.f3699h && this.f3697f > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z7) {
                this.f3693b.readFully(this.f3702k);
            }
        } catch (Throwable th) {
            this.f3693b.timeout().timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private void d() throws IOException {
        while (!this.f3695d) {
            long j2 = this.f3697f;
            if (j2 > 0) {
                this.f3693b.readFully(this.f3701j, j2);
                if (!this.f3692a) {
                    this.f3701j.readAndWriteUnsafe(this.f3703l);
                    this.f3703l.seek(this.f3701j.size() - this.f3697f);
                    WebSocketProtocol.toggleMask(this.f3703l, this.f3702k);
                    this.f3703l.close();
                }
            }
            if (this.f3698g) {
                return;
            }
            f();
            if (this.f3696e != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.f3696e));
            }
        }
        throw new IOException("closed");
    }

    private void e() throws IOException {
        int i2 = this.f3696e;
        if (i2 != 1 && i2 != 2) {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i2));
        }
        d();
        if (i2 == 1) {
            this.f3694c.onReadMessage(this.f3701j.readUtf8());
        } else {
            this.f3694c.onReadMessage(this.f3701j.readByteString());
        }
    }

    private void f() throws IOException {
        while (!this.f3695d) {
            c();
            if (!this.f3699h) {
                return;
            } else {
                b();
            }
        }
    }

    void a() throws IOException {
        c();
        if (this.f3699h) {
            b();
        } else {
            e();
        }
    }
}
