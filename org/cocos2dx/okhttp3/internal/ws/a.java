package org.cocos2dx.okhttp3.internal.ws;

import java.io.IOException;
import java.util.Random;
import org.cocos2dx.okio.Buffer;
import org.cocos2dx.okio.BufferedSink;
import org.cocos2dx.okio.ByteString;
import org.cocos2dx.okio.Sink;
import org.cocos2dx.okio.Timeout;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f3704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Random f3705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final BufferedSink f3706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Buffer f3707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f3708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Buffer f3709f = new Buffer();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final C0024a f3710g = new C0024a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f3711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f3712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Buffer.UnsafeCursor f3713j;

    /* JADX INFO: renamed from: org.cocos2dx.okhttp3.internal.ws.a$a, reason: collision with other inner class name */
    final class C0024a implements Sink {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f3714i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f3715j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f3716k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f3717l;

        C0024a() {
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f3717l) {
                throw new IOException("closed");
            }
            a aVar = a.this;
            aVar.d(this.f3714i, aVar.f3709f.size(), this.f3716k, true);
            this.f3717l = true;
            a.this.f3711h = false;
        }

        @Override // org.cocos2dx.okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (this.f3717l) {
                throw new IOException("closed");
            }
            a aVar = a.this;
            aVar.d(this.f3714i, aVar.f3709f.size(), this.f3716k, false);
            this.f3716k = false;
        }

        @Override // org.cocos2dx.okio.Sink
        public Timeout timeout() {
            return a.this.f3706c.timeout();
        }

        @Override // org.cocos2dx.okio.Sink
        public void write(Buffer buffer, long j2) throws IOException {
            if (this.f3717l) {
                throw new IOException("closed");
            }
            a.this.f3709f.write(buffer, j2);
            boolean z2 = this.f3716k && this.f3715j != -1 && a.this.f3709f.size() > this.f3715j - 8192;
            long jCompleteSegmentByteCount = a.this.f3709f.completeSegmentByteCount();
            if (jCompleteSegmentByteCount <= 0 || z2) {
                return;
            }
            a.this.d(this.f3714i, jCompleteSegmentByteCount, this.f3716k, false);
            this.f3716k = false;
        }
    }

    a(boolean z2, BufferedSink bufferedSink, Random random) {
        if (bufferedSink == null) {
            throw new NullPointerException("sink == null");
        }
        if (random == null) {
            throw new NullPointerException("random == null");
        }
        this.f3704a = z2;
        this.f3706c = bufferedSink;
        this.f3707d = bufferedSink.buffer();
        this.f3705b = random;
        this.f3712i = z2 ? new byte[4] : null;
        this.f3713j = z2 ? new Buffer.UnsafeCursor() : null;
    }

    private void c(int i2, ByteString byteString) throws IOException {
        if (this.f3708e) {
            throw new IOException("closed");
        }
        int size = byteString.size();
        if (size > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.f3707d.writeByte(i2 | 128);
        if (this.f3704a) {
            this.f3707d.writeByte(size | 128);
            this.f3705b.nextBytes(this.f3712i);
            this.f3707d.write(this.f3712i);
            if (size > 0) {
                long size2 = this.f3707d.size();
                this.f3707d.write(byteString);
                this.f3707d.readAndWriteUnsafe(this.f3713j);
                this.f3713j.seek(size2);
                WebSocketProtocol.toggleMask(this.f3713j, this.f3712i);
                this.f3713j.close();
            }
        } else {
            this.f3707d.writeByte(size);
            this.f3707d.write(byteString);
        }
        this.f3706c.flush();
    }

    Sink a(int i2, long j2) {
        if (this.f3711h) {
            throw new IllegalStateException("Another message writer is active. Did you call close()?");
        }
        this.f3711h = true;
        C0024a c0024a = this.f3710g;
        c0024a.f3714i = i2;
        c0024a.f3715j = j2;
        c0024a.f3716k = true;
        c0024a.f3717l = false;
        return c0024a;
    }

    void b(int i2, ByteString byteString) {
        ByteString byteString2 = ByteString.EMPTY;
        if (i2 != 0 || byteString != null) {
            if (i2 != 0) {
                WebSocketProtocol.validateCloseCode(i2);
            }
            Buffer buffer = new Buffer();
            buffer.writeShort(i2);
            if (byteString != null) {
                buffer.write(byteString);
            }
            byteString2 = buffer.readByteString();
        }
        try {
            c(8, byteString2);
        } finally {
            this.f3708e = true;
        }
    }

    void d(int i2, long j2, boolean z2, boolean z3) throws IOException {
        if (this.f3708e) {
            throw new IOException("closed");
        }
        if (!z2) {
            i2 = 0;
        }
        if (z3) {
            i2 |= 128;
        }
        this.f3707d.writeByte(i2);
        int i3 = this.f3704a ? 128 : 0;
        if (j2 <= 125) {
            this.f3707d.writeByte(((int) j2) | i3);
        } else if (j2 <= 65535) {
            this.f3707d.writeByte(i3 | 126);
            this.f3707d.writeShort((int) j2);
        } else {
            this.f3707d.writeByte(i3 | 127);
            this.f3707d.writeLong(j2);
        }
        if (this.f3704a) {
            this.f3705b.nextBytes(this.f3712i);
            this.f3707d.write(this.f3712i);
            if (j2 > 0) {
                long size = this.f3707d.size();
                this.f3707d.write(this.f3709f, j2);
                this.f3707d.readAndWriteUnsafe(this.f3713j);
                this.f3713j.seek(size);
                WebSocketProtocol.toggleMask(this.f3713j, this.f3712i);
                this.f3713j.close();
            }
        } else {
            this.f3707d.write(this.f3709f, j2);
        }
        this.f3706c.emit();
    }

    void e(ByteString byteString) throws IOException {
        c(9, byteString);
    }

    void f(ByteString byteString) throws IOException {
        c(10, byteString);
    }
}
