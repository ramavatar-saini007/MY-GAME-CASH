package org.cocos2dx.okhttp3.internal.http2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okio.Buffer;
import org.cocos2dx.okio.BufferedSource;
import org.cocos2dx.okio.ByteString;
import org.cocos2dx.okio.Okio;
import org.cocos2dx.okio.Source;

/* JADX INFO: loaded from: classes.dex */
abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Header[] f3611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Map f3612b;

    /* JADX INFO: renamed from: org.cocos2dx.okhttp3.internal.http2.a$a, reason: collision with other inner class name */
    static final class C0021a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f3613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BufferedSource f3614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3615c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3616d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Header[] f3617e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f3618f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f3619g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f3620h;

        C0021a(int i2, Source source) {
            this(i2, i2, source);
        }

        private void a() {
            int i2 = this.f3616d;
            int i3 = this.f3620h;
            if (i2 < i3) {
                if (i2 == 0) {
                    b();
                } else {
                    d(i3 - i2);
                }
            }
        }

        private void b() {
            Arrays.fill(this.f3617e, (Object) null);
            this.f3618f = this.f3617e.length - 1;
            this.f3619g = 0;
            this.f3620h = 0;
        }

        private int c(int i2) {
            return this.f3618f + 1 + i2;
        }

        private int d(int i2) {
            int i3;
            int i4 = 0;
            if (i2 > 0) {
                int length = this.f3617e.length;
                while (true) {
                    length--;
                    i3 = this.f3618f;
                    if (length < i3 || i2 <= 0) {
                        break;
                    }
                    int i5 = this.f3617e[length].hpackSize;
                    i2 -= i5;
                    this.f3620h -= i5;
                    this.f3619g--;
                    i4++;
                }
                Header[] headerArr = this.f3617e;
                System.arraycopy(headerArr, i3 + 1, headerArr, i3 + 1 + i4, this.f3619g);
                this.f3618f += i4;
            }
            return i4;
        }

        private ByteString f(int i2) throws IOException {
            if (h(i2)) {
                return a.f3611a[i2].name;
            }
            int iC = c(i2 - a.f3611a.length);
            if (iC >= 0) {
                Header[] headerArr = this.f3617e;
                if (iC < headerArr.length) {
                    return headerArr[iC].name;
                }
            }
            throw new IOException("Header index too large " + (i2 + 1));
        }

        private void g(int i2, Header header) {
            this.f3613a.add(header);
            int i3 = header.hpackSize;
            if (i2 != -1) {
                i3 -= this.f3617e[c(i2)].hpackSize;
            }
            int i4 = this.f3616d;
            if (i3 > i4) {
                b();
                return;
            }
            int iD = d((this.f3620h + i3) - i4);
            if (i2 == -1) {
                int i5 = this.f3619g + 1;
                Header[] headerArr = this.f3617e;
                if (i5 > headerArr.length) {
                    Header[] headerArr2 = new Header[headerArr.length * 2];
                    System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                    this.f3618f = this.f3617e.length - 1;
                    this.f3617e = headerArr2;
                }
                int i6 = this.f3618f;
                this.f3618f = i6 - 1;
                this.f3617e[i6] = header;
                this.f3619g++;
            } else {
                this.f3617e[i2 + c(i2) + iD] = header;
            }
            this.f3620h += i3;
        }

        private boolean h(int i2) {
            return i2 >= 0 && i2 <= a.f3611a.length - 1;
        }

        private int i() {
            return this.f3614b.readByte() & 255;
        }

        private void l(int i2) throws IOException {
            if (h(i2)) {
                this.f3613a.add(a.f3611a[i2]);
                return;
            }
            int iC = c(i2 - a.f3611a.length);
            if (iC >= 0) {
                Header[] headerArr = this.f3617e;
                if (iC < headerArr.length) {
                    this.f3613a.add(headerArr[iC]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i2 + 1));
        }

        private void n(int i2) {
            g(-1, new Header(f(i2), j()));
        }

        private void o() {
            g(-1, new Header(a.a(j()), j()));
        }

        private void p(int i2) throws IOException {
            this.f3613a.add(new Header(f(i2), j()));
        }

        private void q() throws IOException {
            this.f3613a.add(new Header(a.a(j()), j()));
        }

        public List e() {
            ArrayList arrayList = new ArrayList(this.f3613a);
            this.f3613a.clear();
            return arrayList;
        }

        ByteString j() {
            int i2 = i();
            boolean z2 = (i2 & 128) == 128;
            int iM = m(i2, 127);
            return z2 ? ByteString.of(d.f().c(this.f3614b.readByteArray(iM))) : this.f3614b.readByteString(iM);
        }

        void k() throws IOException {
            while (!this.f3614b.exhausted()) {
                byte b2 = this.f3614b.readByte();
                int i2 = b2 & 255;
                if (i2 == 128) {
                    throw new IOException("index == 0");
                }
                if ((b2 & 128) == 128) {
                    l(m(i2, 127) - 1);
                } else if (i2 == 64) {
                    o();
                } else if ((b2 & 64) == 64) {
                    n(m(i2, 63) - 1);
                } else if ((b2 & 32) == 32) {
                    int iM = m(i2, 31);
                    this.f3616d = iM;
                    if (iM < 0 || iM > this.f3615c) {
                        throw new IOException("Invalid dynamic table size update " + this.f3616d);
                    }
                    a();
                } else if (i2 == 16 || i2 == 0) {
                    q();
                } else {
                    p(m(i2, 15) - 1);
                }
            }
        }

        int m(int i2, int i3) {
            int i4 = i2 & i3;
            if (i4 < i3) {
                return i4;
            }
            int i5 = 0;
            while (true) {
                int i6 = i();
                if ((i6 & 128) == 0) {
                    return i3 + (i6 << i5);
                }
                i3 += (i6 & 127) << i5;
                i5 += 7;
            }
        }

        C0021a(int i2, int i3, Source source) {
            this.f3613a = new ArrayList();
            Header[] headerArr = new Header[8];
            this.f3617e = headerArr;
            this.f3618f = headerArr.length - 1;
            this.f3619g = 0;
            this.f3620h = 0;
            this.f3615c = i2;
            this.f3616d = i3;
            this.f3614b = Okio.buffer(source);
        }
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Buffer f3621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f3622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3623c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f3624d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f3625e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f3626f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Header[] f3627g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f3628h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f3629i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3630j;

        b(Buffer buffer) {
            this(4096, true, buffer);
        }

        private void a() {
            int i2 = this.f3626f;
            int i3 = this.f3630j;
            if (i2 < i3) {
                if (i2 == 0) {
                    b();
                } else {
                    c(i3 - i2);
                }
            }
        }

        private void b() {
            Arrays.fill(this.f3627g, (Object) null);
            this.f3628h = this.f3627g.length - 1;
            this.f3629i = 0;
            this.f3630j = 0;
        }

        private int c(int i2) {
            int i3;
            int i4 = 0;
            if (i2 > 0) {
                int length = this.f3627g.length;
                while (true) {
                    length--;
                    i3 = this.f3628h;
                    if (length < i3 || i2 <= 0) {
                        break;
                    }
                    int i5 = this.f3627g[length].hpackSize;
                    i2 -= i5;
                    this.f3630j -= i5;
                    this.f3629i--;
                    i4++;
                }
                Header[] headerArr = this.f3627g;
                System.arraycopy(headerArr, i3 + 1, headerArr, i3 + 1 + i4, this.f3629i);
                Header[] headerArr2 = this.f3627g;
                int i6 = this.f3628h;
                Arrays.fill(headerArr2, i6 + 1, i6 + 1 + i4, (Object) null);
                this.f3628h += i4;
            }
            return i4;
        }

        private void d(Header header) {
            int i2 = header.hpackSize;
            int i3 = this.f3626f;
            if (i2 > i3) {
                b();
                return;
            }
            c((this.f3630j + i2) - i3);
            int i4 = this.f3629i + 1;
            Header[] headerArr = this.f3627g;
            if (i4 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.f3628h = this.f3627g.length - 1;
                this.f3627g = headerArr2;
            }
            int i5 = this.f3628h;
            this.f3628h = i5 - 1;
            this.f3627g[i5] = header;
            this.f3629i++;
            this.f3630j += i2;
        }

        void e(int i2) {
            this.f3625e = i2;
            int iMin = Math.min(i2, 16384);
            int i3 = this.f3626f;
            if (i3 == iMin) {
                return;
            }
            if (iMin < i3) {
                this.f3623c = Math.min(this.f3623c, iMin);
            }
            this.f3624d = true;
            this.f3626f = iMin;
            a();
        }

        void f(ByteString byteString) {
            if (!this.f3622b || d.f().e(byteString) >= byteString.size()) {
                h(byteString.size(), 127, 0);
                this.f3621a.write(byteString);
                return;
            }
            Buffer buffer = new Buffer();
            d.f().d(byteString, buffer);
            ByteString byteString2 = buffer.readByteString();
            h(byteString2.size(), 127, 128);
            this.f3621a.write(byteString2);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0070  */
        /* JADX WARN: Code duplicated, block: B:28:0x0078  */
        /* JADX WARN: Code duplicated, block: B:30:0x0084  */
        /* JADX WARN: Code duplicated, block: B:33:0x0099 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:34:0x009b  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:55:0x0090 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x00a3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x00a3 A[SYNTHETIC] */
        void g(List list) {
            int length;
            int length2;
            int i2;
            int length3;
            if (this.f3624d) {
                int i3 = this.f3623c;
                if (i3 < this.f3626f) {
                    h(i3, 31, 32);
                }
                this.f3624d = false;
                this.f3623c = Integer.MAX_VALUE;
                h(this.f3626f, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                Header header = (Header) list.get(i4);
                ByteString asciiLowercase = header.name.toAsciiLowercase();
                ByteString byteString = header.value;
                Integer num = (Integer) a.f3612b.get(asciiLowercase);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (length2 > 1 && length2 < 8) {
                        Header[] headerArr = a.f3611a;
                        if (Util.equal(headerArr[iIntValue].value, byteString)) {
                            length = length2;
                        } else if (Util.equal(headerArr[length2].value, byteString)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        }
                        if (length2 == -1) {
                            length3 = this.f3627g.length;
                            for (i2 = this.f3628h + 1; i2 < length3; i2++) {
                                if (!Util.equal(this.f3627g[i2].name, asciiLowercase)) {
                                    if (Util.equal(this.f3627g[i2].value, byteString)) {
                                        length2 = (i2 - this.f3628h) + a.f3611a.length;
                                        break;
                                    } else if (length == -1) {
                                        length = (i2 - this.f3628h) + a.f3611a.length;
                                    }
                                }
                            }
                        }
                        if (length2 != -1) {
                            h(length2, 127, 128);
                        } else if (length == -1) {
                            this.f3621a.writeByte(64);
                            f(asciiLowercase);
                            f(byteString);
                            d(header);
                        } else if (asciiLowercase.startsWith(Header.PSEUDO_PREFIX) || Header.TARGET_AUTHORITY.equals(asciiLowercase)) {
                            h(length, 63, 64);
                            f(byteString);
                            d(header);
                        } else {
                            h(length, 15, 0);
                            f(byteString);
                        }
                    }
                    length = length2;
                } else {
                    length = -1;
                }
                length2 = -1;
                if (length2 == -1) {
                    length3 = this.f3627g.length;
                    while (i2 < length3) {
                        if (!Util.equal(this.f3627g[i2].name, asciiLowercase)) {
                            if (Util.equal(this.f3627g[i2].value, byteString)) {
                                length2 = (i2 - this.f3628h) + a.f3611a.length;
                                break;
                            } else if (length == -1) {
                                length = (i2 - this.f3628h) + a.f3611a.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    h(length2, 127, 128);
                } else if (length == -1) {
                    this.f3621a.writeByte(64);
                    f(asciiLowercase);
                    f(byteString);
                    d(header);
                } else if (asciiLowercase.startsWith(Header.PSEUDO_PREFIX)) {
                    h(length, 63, 64);
                    f(byteString);
                    d(header);
                } else {
                    h(length, 63, 64);
                    f(byteString);
                    d(header);
                }
            }
        }

        void h(int i2, int i3, int i4) {
            if (i2 < i3) {
                this.f3621a.writeByte(i2 | i4);
                return;
            }
            this.f3621a.writeByte(i4 | i3);
            int i5 = i2 - i3;
            while (i5 >= 128) {
                this.f3621a.writeByte(128 | (i5 & 127));
                i5 >>>= 7;
            }
            this.f3621a.writeByte(i5);
        }

        b(int i2, boolean z2, Buffer buffer) {
            this.f3623c = Integer.MAX_VALUE;
            Header[] headerArr = new Header[8];
            this.f3627g = headerArr;
            this.f3628h = headerArr.length - 1;
            this.f3629i = 0;
            this.f3630j = 0;
            this.f3625e = i2;
            this.f3626f = i2;
            this.f3622b = z2;
            this.f3621a = buffer;
        }
    }

    static {
        Header header = new Header(Header.TARGET_AUTHORITY, "");
        ByteString byteString = Header.TARGET_METHOD;
        Header header2 = new Header(byteString, "GET");
        Header header3 = new Header(byteString, "POST");
        ByteString byteString2 = Header.TARGET_PATH;
        Header header4 = new Header(byteString2, "/");
        Header header5 = new Header(byteString2, "/index.html");
        ByteString byteString3 = Header.TARGET_SCHEME;
        Header header6 = new Header(byteString3, "http");
        Header header7 = new Header(byteString3, "https");
        ByteString byteString4 = Header.RESPONSE_STATUS;
        f3611a = new Header[]{header, header2, header3, header4, header5, header6, header7, new Header(byteString4, "200"), new Header(byteString4, "204"), new Header(byteString4, "206"), new Header(byteString4, "304"), new Header(byteString4, "400"), new Header(byteString4, "404"), new Header(byteString4, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        f3612b = b();
    }

    static ByteString a(ByteString byteString) throws IOException {
        int size = byteString.size();
        for (int i2 = 0; i2 < size; i2++) {
            byte b2 = byteString.getByte(i2);
            if (b2 >= 65 && b2 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.utf8());
            }
        }
        return byteString;
    }

    private static Map b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f3611a.length);
        int i2 = 0;
        while (true) {
            Header[] headerArr = f3611a;
            if (i2 >= headerArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(headerArr[i2].name)) {
                linkedHashMap.put(headerArr[i2].name, Integer.valueOf(i2));
            }
            i2++;
        }
    }
}
