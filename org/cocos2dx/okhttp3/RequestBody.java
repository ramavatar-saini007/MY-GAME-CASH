package org.cocos2dx.okhttp3;

import java.io.File;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okio.BufferedSink;
import org.cocos2dx.okio.ByteString;
import org.cocos2dx.okio.Okio;
import org.cocos2dx.okio.Source;

/* JADX INFO: loaded from: classes.dex */
public abstract class RequestBody {

    class a extends RequestBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MediaType f3494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ByteString f3495b;

        a(MediaType mediaType, ByteString byteString) {
            this.f3494a = mediaType;
            this.f3495b = byteString;
        }

        @Override // org.cocos2dx.okhttp3.RequestBody
        public long contentLength() {
            return this.f3495b.size();
        }

        @Override // org.cocos2dx.okhttp3.RequestBody
        public MediaType contentType() {
            return this.f3494a;
        }

        @Override // org.cocos2dx.okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink) {
            bufferedSink.write(this.f3495b);
        }
    }

    class b extends RequestBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MediaType f3496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ byte[] f3498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f3499d;

        b(MediaType mediaType, int i2, byte[] bArr, int i3) {
            this.f3496a = mediaType;
            this.f3497b = i2;
            this.f3498c = bArr;
            this.f3499d = i3;
        }

        @Override // org.cocos2dx.okhttp3.RequestBody
        public long contentLength() {
            return this.f3497b;
        }

        @Override // org.cocos2dx.okhttp3.RequestBody
        public MediaType contentType() {
            return this.f3496a;
        }

        @Override // org.cocos2dx.okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink) {
            bufferedSink.write(this.f3498c, this.f3499d, this.f3497b);
        }
    }

    class c extends RequestBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MediaType f3500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ File f3501b;

        c(MediaType mediaType, File file) {
            this.f3500a = mediaType;
            this.f3501b = file;
        }

        @Override // org.cocos2dx.okhttp3.RequestBody
        public long contentLength() {
            return this.f3501b.length();
        }

        @Override // org.cocos2dx.okhttp3.RequestBody
        public MediaType contentType() {
            return this.f3500a;
        }

        @Override // org.cocos2dx.okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink) {
            Source source = null;
            try {
                source = Okio.source(this.f3501b);
                bufferedSink.writeAll(source);
            } finally {
                Util.closeQuietly(source);
            }
        }
    }

    public static RequestBody create(@Nullable MediaType mediaType, String str) {
        Charset charset = Util.UTF_8;
        if (mediaType != null) {
            Charset charset2 = mediaType.charset();
            if (charset2 == null) {
                mediaType = MediaType.parse(mediaType + "; charset=utf-8");
            } else {
                charset = charset2;
            }
        }
        return create(mediaType, str.getBytes(charset));
    }

    public long contentLength() {
        return -1L;
    }

    @Nullable
    public abstract MediaType contentType();

    public abstract void writeTo(BufferedSink bufferedSink);

    public static RequestBody create(@Nullable MediaType mediaType, ByteString byteString) {
        return new a(mediaType, byteString);
    }

    public static RequestBody create(@Nullable MediaType mediaType, byte[] bArr) {
        return create(mediaType, bArr, 0, bArr.length);
    }

    public static RequestBody create(@Nullable MediaType mediaType, byte[] bArr, int i2, int i3) {
        if (bArr != null) {
            Util.checkOffsetAndCount(bArr.length, i2, i3);
            return new b(mediaType, i3, bArr, i2);
        }
        throw new NullPointerException("content == null");
    }

    public static RequestBody create(@Nullable MediaType mediaType, File file) {
        if (file != null) {
            return new c(mediaType, file);
        }
        throw new NullPointerException("file == null");
    }
}
