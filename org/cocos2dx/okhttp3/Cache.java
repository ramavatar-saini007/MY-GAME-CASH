package org.cocos2dx.okhttp3;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.annotation.Nullable;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okhttp3.internal.cache.CacheRequest;
import org.cocos2dx.okhttp3.internal.cache.CacheStrategy;
import org.cocos2dx.okhttp3.internal.cache.DiskLruCache;
import org.cocos2dx.okhttp3.internal.cache.InternalCache;
import org.cocos2dx.okhttp3.internal.http.HttpHeaders;
import org.cocos2dx.okhttp3.internal.http.HttpMethod;
import org.cocos2dx.okhttp3.internal.http.StatusLine;
import org.cocos2dx.okhttp3.internal.io.FileSystem;
import org.cocos2dx.okhttp3.internal.platform.Platform;
import org.cocos2dx.okio.Buffer;
import org.cocos2dx.okio.BufferedSink;
import org.cocos2dx.okio.BufferedSource;
import org.cocos2dx.okio.ByteString;
import org.cocos2dx.okio.ForwardingSink;
import org.cocos2dx.okio.ForwardingSource;
import org.cocos2dx.okio.Okio;
import org.cocos2dx.okio.Sink;
import org.cocos2dx.okio.Source;

/* JADX INFO: loaded from: classes.dex */
public final class Cache implements Closeable, Flushable {
    private static final int ENTRY_BODY = 1;
    private static final int ENTRY_COUNT = 2;
    private static final int ENTRY_METADATA = 0;
    private static final int VERSION = 201105;
    final DiskLruCache cache;
    private int hitCount;
    final InternalCache internalCache;
    private int networkCount;
    private int requestCount;
    int writeAbortCount;
    int writeSuccessCount;

    class a implements InternalCache {
        a() {
        }

        @Override // org.cocos2dx.okhttp3.internal.cache.InternalCache
        public Response get(Request request) {
            return Cache.this.get(request);
        }

        @Override // org.cocos2dx.okhttp3.internal.cache.InternalCache
        public CacheRequest put(Response response) {
            return Cache.this.put(response);
        }

        @Override // org.cocos2dx.okhttp3.internal.cache.InternalCache
        public void remove(Request request) {
            Cache.this.remove(request);
        }

        @Override // org.cocos2dx.okhttp3.internal.cache.InternalCache
        public void trackConditionalCacheHit() {
            Cache.this.trackConditionalCacheHit();
        }

        @Override // org.cocos2dx.okhttp3.internal.cache.InternalCache
        public void trackResponse(CacheStrategy cacheStrategy) {
            Cache.this.trackResponse(cacheStrategy);
        }

        @Override // org.cocos2dx.okhttp3.internal.cache.InternalCache
        public void update(Response response, Response response2) {
            Cache.this.update(response, response2);
        }
    }

    class b implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator f3458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f3459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3460c;

        b() {
            this.f3458a = Cache.this.cache.snapshots();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f3459b;
            this.f3459b = null;
            this.f3460c = true;
            return str;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f3459b != null) {
                return true;
            }
            this.f3460c = false;
            while (this.f3458a.hasNext()) {
                DiskLruCache.Snapshot snapshot = (DiskLruCache.Snapshot) this.f3458a.next();
                try {
                    this.f3459b = Okio.buffer(snapshot.getSource(0)).readUtf8LineStrict();
                    snapshot.close();
                    return true;
                } catch (IOException unused) {
                    snapshot.close();
                } catch (Throwable th) {
                    snapshot.close();
                    throw th;
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f3460c) {
                throw new IllegalStateException("remove() before next()");
            }
            this.f3458a.remove();
        }
    }

    private final class c implements CacheRequest {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DiskLruCache.Editor f3462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Sink f3463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Sink f3464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f3465d;

        class a extends ForwardingSink {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ Cache f3467i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ DiskLruCache.Editor f3468j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Sink sink, Cache cache, DiskLruCache.Editor editor) {
                super(sink);
                this.f3467i = cache;
                this.f3468j = editor;
            }

            @Override // org.cocos2dx.okio.ForwardingSink, org.cocos2dx.okio.Sink, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                synchronized (Cache.this) {
                    try {
                        c cVar = c.this;
                        if (cVar.f3465d) {
                            return;
                        }
                        cVar.f3465d = true;
                        Cache.this.writeSuccessCount++;
                        super.close();
                        this.f3468j.commit();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        c(DiskLruCache.Editor editor) {
            this.f3462a = editor;
            Sink sinkNewSink = editor.newSink(1);
            this.f3463b = sinkNewSink;
            this.f3464c = new a(sinkNewSink, Cache.this, editor);
        }

        @Override // org.cocos2dx.okhttp3.internal.cache.CacheRequest
        public void abort() {
            synchronized (Cache.this) {
                try {
                    if (this.f3465d) {
                        return;
                    }
                    this.f3465d = true;
                    Cache.this.writeAbortCount++;
                    Util.closeQuietly(this.f3463b);
                    try {
                        this.f3462a.abort();
                    } catch (IOException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.cocos2dx.okhttp3.internal.cache.CacheRequest
        public Sink body() {
            return this.f3464c;
        }
    }

    private static class d extends ResponseBody {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final DiskLruCache.Snapshot f3470i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final BufferedSource f3471j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String f3472k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f3473l;

        class a extends ForwardingSource {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ DiskLruCache.Snapshot f3474i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Source source, DiskLruCache.Snapshot snapshot) {
                super(source);
                this.f3474i = snapshot;
            }

            @Override // org.cocos2dx.okio.ForwardingSource, org.cocos2dx.okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.f3474i.close();
                super.close();
            }
        }

        d(DiskLruCache.Snapshot snapshot, String str, String str2) {
            this.f3470i = snapshot;
            this.f3472k = str;
            this.f3473l = str2;
            this.f3471j = Okio.buffer(new a(snapshot.getSource(1), snapshot));
        }

        @Override // org.cocos2dx.okhttp3.ResponseBody
        public long contentLength() {
            try {
                String str = this.f3473l;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // org.cocos2dx.okhttp3.ResponseBody
        public MediaType contentType() {
            String str = this.f3472k;
            if (str != null) {
                return MediaType.parse(str);
            }
            return null;
        }

        @Override // org.cocos2dx.okhttp3.ResponseBody
        public BufferedSource source() {
            return this.f3471j;
        }
    }

    public Cache(File file, long j2) {
        this(file, j2, FileSystem.SYSTEM);
    }

    private void abortQuietly(@Nullable DiskLruCache.Editor editor) {
        if (editor != null) {
            try {
                editor.abort();
            } catch (IOException unused) {
            }
        }
    }

    public static String key(HttpUrl httpUrl) {
        return ByteString.encodeUtf8(httpUrl.toString()).md5().hex();
    }

    static int readInt(BufferedSource bufferedSource) throws IOException {
        try {
            long decimalLong = bufferedSource.readDecimalLong();
            String utf8LineStrict = bufferedSource.readUtf8LineStrict();
            if (decimalLong >= 0 && decimalLong <= 2147483647L && utf8LineStrict.isEmpty()) {
                return (int) decimalLong;
            }
            throw new IOException("expected an int but was \"" + decimalLong + utf8LineStrict + "\"");
        } catch (NumberFormatException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.cache.close();
    }

    public void delete() {
        this.cache.delete();
    }

    public File directory() {
        return this.cache.getDirectory();
    }

    public void evictAll() {
        this.cache.evictAll();
    }

    @Override // java.io.Flushable
    public void flush() {
        this.cache.flush();
    }

    @Nullable
    Response get(Request request) {
        try {
            DiskLruCache.Snapshot snapshot = this.cache.get(key(request.url()));
            if (snapshot == null) {
                return null;
            }
            try {
                e eVar = new e(snapshot.getSource(0));
                Response responseD = eVar.d(snapshot);
                if (eVar.b(request, responseD)) {
                    return responseD;
                }
                Util.closeQuietly(responseD.body());
                return null;
            } catch (IOException unused) {
                Util.closeQuietly(snapshot);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    public synchronized int hitCount() {
        return this.hitCount;
    }

    public void initialize() {
        this.cache.initialize();
    }

    public boolean isClosed() {
        return this.cache.isClosed();
    }

    public long maxSize() {
        return this.cache.getMaxSize();
    }

    public synchronized int networkCount() {
        return this.networkCount;
    }

    @Nullable
    CacheRequest put(Response response) {
        DiskLruCache.Editor editorEdit;
        String strMethod = response.request().method();
        if (HttpMethod.invalidatesCache(response.request().method())) {
            try {
                remove(response.request());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!strMethod.equals("GET") || HttpHeaders.hasVaryAll(response)) {
            return null;
        }
        e eVar = new e(response);
        try {
            editorEdit = this.cache.edit(key(response.request().url()));
            if (editorEdit == null) {
                return null;
            }
            try {
                eVar.f(editorEdit);
                return new c(editorEdit);
            } catch (IOException unused2) {
                abortQuietly(editorEdit);
                return null;
            }
        } catch (IOException unused3) {
            editorEdit = null;
        }
    }

    void remove(Request request) {
        this.cache.remove(key(request.url()));
    }

    public synchronized int requestCount() {
        return this.requestCount;
    }

    public long size() {
        return this.cache.size();
    }

    synchronized void trackConditionalCacheHit() {
        this.hitCount++;
    }

    synchronized void trackResponse(CacheStrategy cacheStrategy) {
        try {
            this.requestCount++;
            if (cacheStrategy.networkRequest != null) {
                this.networkCount++;
            } else if (cacheStrategy.cacheResponse != null) {
                this.hitCount++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    void update(Response response, Response response2) {
        DiskLruCache.Editor editorEdit;
        e eVar = new e(response2);
        try {
            editorEdit = ((d) response.body()).f3470i.edit();
            if (editorEdit != null) {
                try {
                    eVar.f(editorEdit);
                    editorEdit.commit();
                } catch (IOException unused) {
                    abortQuietly(editorEdit);
                }
            }
        } catch (IOException unused2) {
            editorEdit = null;
        }
    }

    public Iterator<String> urls() {
        return new b();
    }

    public synchronized int writeAbortCount() {
        return this.writeAbortCount;
    }

    public synchronized int writeSuccessCount() {
        return this.writeSuccessCount;
    }

    Cache(File file, long j2, FileSystem fileSystem) {
        this.internalCache = new a();
        this.cache = DiskLruCache.create(fileSystem, file, VERSION, 2, j2);
    }

    private static final class e {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f3476k = Platform.get().getPrefix() + "-Sent-Millis";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f3477l = Platform.get().getPrefix() + "-Received-Millis";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Headers f3479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f3480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Protocol f3481d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f3482e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f3483f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Headers f3484g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Handshake f3485h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f3486i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f3487j;

        e(Source source) {
            try {
                BufferedSource bufferedSourceBuffer = Okio.buffer(source);
                this.f3478a = bufferedSourceBuffer.readUtf8LineStrict();
                this.f3480c = bufferedSourceBuffer.readUtf8LineStrict();
                Headers.Builder builder = new Headers.Builder();
                int i2 = Cache.readInt(bufferedSourceBuffer);
                for (int i3 = 0; i3 < i2; i3++) {
                    builder.addLenient(bufferedSourceBuffer.readUtf8LineStrict());
                }
                this.f3479b = builder.build();
                StatusLine statusLine = StatusLine.parse(bufferedSourceBuffer.readUtf8LineStrict());
                this.f3481d = statusLine.protocol;
                this.f3482e = statusLine.code;
                this.f3483f = statusLine.message;
                Headers.Builder builder2 = new Headers.Builder();
                int i4 = Cache.readInt(bufferedSourceBuffer);
                for (int i5 = 0; i5 < i4; i5++) {
                    builder2.addLenient(bufferedSourceBuffer.readUtf8LineStrict());
                }
                String str = f3476k;
                String str2 = builder2.get(str);
                String str3 = f3477l;
                String str4 = builder2.get(str3);
                builder2.removeAll(str);
                builder2.removeAll(str3);
                this.f3486i = str2 != null ? Long.parseLong(str2) : 0L;
                this.f3487j = str4 != null ? Long.parseLong(str4) : 0L;
                this.f3484g = builder2.build();
                if (a()) {
                    String utf8LineStrict = bufferedSourceBuffer.readUtf8LineStrict();
                    if (utf8LineStrict.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + utf8LineStrict + "\"");
                    }
                    this.f3485h = Handshake.get(!bufferedSourceBuffer.exhausted() ? TlsVersion.forJavaName(bufferedSourceBuffer.readUtf8LineStrict()) : TlsVersion.SSL_3_0, CipherSuite.forJavaName(bufferedSourceBuffer.readUtf8LineStrict()), c(bufferedSourceBuffer), c(bufferedSourceBuffer));
                } else {
                    this.f3485h = null;
                }
                source.close();
            } catch (Throwable th) {
                source.close();
                throw th;
            }
        }

        private boolean a() {
            return this.f3478a.startsWith("https://");
        }

        private List c(BufferedSource bufferedSource) throws IOException {
            int i2 = Cache.readInt(bufferedSource);
            if (i2 == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 < i2; i3++) {
                    String utf8LineStrict = bufferedSource.readUtf8LineStrict();
                    Buffer buffer = new Buffer();
                    buffer.write(ByteString.decodeBase64(utf8LineStrict));
                    arrayList.add(certificateFactory.generateCertificate(buffer.inputStream()));
                }
                return arrayList;
            } catch (CertificateException e2) {
                throw new IOException(e2.getMessage());
            }
        }

        private void e(BufferedSink bufferedSink, List list) throws IOException {
            try {
                bufferedSink.writeDecimalLong(list.size()).writeByte(10);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    bufferedSink.writeUtf8(ByteString.of(((Certificate) list.get(i2)).getEncoded()).base64()).writeByte(10);
                }
            } catch (CertificateEncodingException e2) {
                throw new IOException(e2.getMessage());
            }
        }

        public boolean b(Request request, Response response) {
            return this.f3478a.equals(request.url().toString()) && this.f3480c.equals(request.method()) && HttpHeaders.varyMatches(response, this.f3479b, request);
        }

        public Response d(DiskLruCache.Snapshot snapshot) {
            String str = this.f3484g.get("Content-Type");
            String str2 = this.f3484g.get("Content-Length");
            return new Response.Builder().request(new Request.Builder().url(this.f3478a).method(this.f3480c, null).headers(this.f3479b).build()).protocol(this.f3481d).code(this.f3482e).message(this.f3483f).headers(this.f3484g).body(new d(snapshot, str, str2)).handshake(this.f3485h).sentRequestAtMillis(this.f3486i).receivedResponseAtMillis(this.f3487j).build();
        }

        public void f(DiskLruCache.Editor editor) throws IOException {
            BufferedSink bufferedSinkBuffer = Okio.buffer(editor.newSink(0));
            bufferedSinkBuffer.writeUtf8(this.f3478a).writeByte(10);
            bufferedSinkBuffer.writeUtf8(this.f3480c).writeByte(10);
            bufferedSinkBuffer.writeDecimalLong(this.f3479b.size()).writeByte(10);
            int size = this.f3479b.size();
            for (int i2 = 0; i2 < size; i2++) {
                bufferedSinkBuffer.writeUtf8(this.f3479b.name(i2)).writeUtf8(": ").writeUtf8(this.f3479b.value(i2)).writeByte(10);
            }
            bufferedSinkBuffer.writeUtf8(new StatusLine(this.f3481d, this.f3482e, this.f3483f).toString()).writeByte(10);
            bufferedSinkBuffer.writeDecimalLong(this.f3484g.size() + 2).writeByte(10);
            int size2 = this.f3484g.size();
            for (int i3 = 0; i3 < size2; i3++) {
                bufferedSinkBuffer.writeUtf8(this.f3484g.name(i3)).writeUtf8(": ").writeUtf8(this.f3484g.value(i3)).writeByte(10);
            }
            bufferedSinkBuffer.writeUtf8(f3476k).writeUtf8(": ").writeDecimalLong(this.f3486i).writeByte(10);
            bufferedSinkBuffer.writeUtf8(f3477l).writeUtf8(": ").writeDecimalLong(this.f3487j).writeByte(10);
            if (a()) {
                bufferedSinkBuffer.writeByte(10);
                bufferedSinkBuffer.writeUtf8(this.f3485h.cipherSuite().javaName()).writeByte(10);
                e(bufferedSinkBuffer, this.f3485h.peerCertificates());
                e(bufferedSinkBuffer, this.f3485h.localCertificates());
                bufferedSinkBuffer.writeUtf8(this.f3485h.tlsVersion().javaName()).writeByte(10);
            }
            bufferedSinkBuffer.close();
        }

        e(Response response) {
            this.f3478a = response.request().url().toString();
            this.f3479b = HttpHeaders.varyHeaders(response);
            this.f3480c = response.request().method();
            this.f3481d = response.protocol();
            this.f3482e = response.code();
            this.f3483f = response.message();
            this.f3484g = response.headers();
            this.f3485h = response.handshake();
            this.f3486i = response.sentRequestAtMillis();
            this.f3487j = response.receivedResponseAtMillis();
        }
    }
}
