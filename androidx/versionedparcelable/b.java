package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseIntArray f624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Parcel f625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f630j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f631k;

    b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new p000a.a(), new p000a.a(), new p000a.a());
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f625e.writeInt(-1);
        } else {
            this.f625e.writeInt(bArr.length);
            this.f625e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f625e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i2) {
        this.f625e.writeInt(i2);
    }

    @Override // androidx.versionedparcelable.a
    public void G(Parcelable parcelable) {
        this.f625e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(String str) {
        this.f625e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i2 = this.f629i;
        if (i2 >= 0) {
            int i3 = this.f624d.get(i2);
            int iDataPosition = this.f625e.dataPosition();
            this.f625e.setDataPosition(i3);
            this.f625e.writeInt(iDataPosition - i3);
            this.f625e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f625e;
        int iDataPosition = parcel.dataPosition();
        int i2 = this.f630j;
        if (i2 == this.f626f) {
            i2 = this.f627g;
        }
        return new b(parcel, iDataPosition, i2, this.f628h + "  ", this.f621a, this.f622b, this.f623c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        return this.f625e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int i2 = this.f625e.readInt();
        if (i2 < 0) {
            return null;
        }
        byte[] bArr = new byte[i2];
        this.f625e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f625e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i2) {
        while (this.f630j < this.f627g) {
            int i3 = this.f631k;
            if (i3 == i2) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i2)) > 0) {
                return false;
            }
            this.f625e.setDataPosition(this.f630j);
            int i4 = this.f625e.readInt();
            this.f631k = this.f625e.readInt();
            this.f630j += i4;
        }
        return this.f631k == i2;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f625e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public Parcelable q() {
        return this.f625e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public String s() {
        return this.f625e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i2) {
        a();
        this.f629i = i2;
        this.f624d.put(i2, this.f625e.dataPosition());
        E(0);
        E(i2);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z2) {
        this.f625e.writeInt(z2 ? 1 : 0);
    }

    private b(Parcel parcel, int i2, int i3, String str, p000a.a aVar, p000a.a aVar2, p000a.a aVar3) {
        super(aVar, aVar2, aVar3);
        this.f624d = new SparseIntArray();
        this.f629i = -1;
        this.f631k = -1;
        this.f625e = parcel;
        this.f626f = i2;
        this.f627g = i3;
        this.f630j = i2;
        this.f628h = str;
    }
}
