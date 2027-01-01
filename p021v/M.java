package p021v;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p013n.i;
import p013n.j;
import p013n.p;
import p016q.e;
import p016q.f;

/* JADX INFO: loaded from: classes.dex */
public class M implements InterfaceC0445d, p022w.b, InterfaceC0444c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final p011l.b f4030n = p011l.b.b("proto");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final U f4031i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p023x.a f4032j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p023x.a f4033k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AbstractC0446e f4034l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final y0.a f4035m;

    interface b {
        Object a(Object obj);
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f4036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f4037b;

        private c(String str, String str2) {
            this.f4036a = str;
            this.f4037b = str2;
        }
    }

    interface d {
        Object a();
    }

    M(p023x.a aVar, p023x.a aVar2, AbstractC0446e abstractC0446e, U u2, y0.a aVar3) {
        this.f4031i = u2;
        this.f4032j = aVar;
        this.f4033k = aVar2;
        this.f4034l = abstractC0446e;
        this.f4035m = aVar3;
    }

    private static byte[] A0(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void B0(p016q.a.C0026a c0026a, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            c0026a.a(p016q.d.c().c((String) entry.getKey()).b((List) entry.getValue()).a());
        }
    }

    private byte[] C0(long j2) {
        return (byte[]) G0(Q().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j2)}, null, null, "sequence_num"), new b() { // from class: v.B
            @Override // v.M.b
            public final Object a(Object obj) {
                return M.r0((Cursor) obj);
            }
        });
    }

    private Object D0(d dVar, b bVar) {
        long jA = this.f4033k.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e2) {
                if (this.f4033k.a() >= ((long) this.f4034l.b()) + jA) {
                    return bVar.a(e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static p011l.b E0(String str) {
        return str == null ? f4030n : p011l.b.b(str);
    }

    private static String F0(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((AbstractC0452k) it.next()).c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    static Object G0(Cursor cursor, b bVar) {
        try {
            return bVar.a(cursor);
        } finally {
            cursor.close();
        }
    }

    private q.c.b M(int i2) {
        q.c.b bVar = q.c.b.REASON_UNKNOWN;
        if (i2 == bVar.a()) {
            return bVar;
        }
        q.c.b bVar2 = q.c.b.MESSAGE_TOO_OLD;
        if (i2 == bVar2.a()) {
            return bVar2;
        }
        q.c.b bVar3 = q.c.b.CACHE_FULL;
        if (i2 == bVar3.a()) {
            return bVar3;
        }
        q.c.b bVar4 = q.c.b.PAYLOAD_TOO_BIG;
        if (i2 == bVar4.a()) {
            return bVar4;
        }
        q.c.b bVar5 = q.c.b.MAX_RETRIES_REACHED;
        if (i2 == bVar5.a()) {
            return bVar5;
        }
        q.c.b bVar6 = q.c.b.INVALID_PAYLOD;
        if (i2 == bVar6.a()) {
            return bVar6;
        }
        q.c.b bVar7 = q.c.b.SERVER_ERROR;
        if (i2 == bVar7.a()) {
            return bVar7;
        }
        p017r.a.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i2));
        return bVar;
    }

    private void N(final SQLiteDatabase sQLiteDatabase) {
        D0(new d() { // from class: v.l
            @Override // v.M.d
            public final Object a() {
                return M.b0(sQLiteDatabase);
            }
        }, new b() { // from class: v.w
            @Override // v.M.b
            public final Object a(Object obj) {
                return M.c0((Throwable) obj);
            }
        });
    }

    private long O(SQLiteDatabase sQLiteDatabase, p pVar) {
        Long lV = V(sQLiteDatabase, pVar);
        if (lV != null) {
            return lV.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", pVar.b());
        contentValues.put("priority", Integer.valueOf(p024y.a.a(pVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (pVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(pVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    private p016q.b R() {
        return p016q.b.b().b(e.c().b(P()).c(AbstractC0446e.f4069a.f()).a()).a();
    }

    private long S() {
        return Q().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long T() {
        return Q().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private f U() {
        final long jA = this.f4032j.a();
        return (f) W(new b() { // from class: v.C
            @Override // v.M.b
            public final Object a(Object obj) {
                return M.g0(jA, (SQLiteDatabase) obj);
            }
        });
    }

    private Long V(SQLiteDatabase sQLiteDatabase, p pVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(pVar.b(), String.valueOf(p024y.a.a(pVar.d()))));
        if (pVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(pVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) G0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: v.x
            @Override // v.M.b
            public final Object a(Object obj) {
                return M.h0((Cursor) obj);
            }
        });
    }

    private boolean X() {
        return S() * T() >= this.f4034l.f();
    }

    private List Y(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AbstractC0452k abstractC0452k = (AbstractC0452k) listIterator.next();
            if (map.containsKey(Long.valueOf(abstractC0452k.c()))) {
                j.a aVarL = abstractC0452k.b().l();
                for (c cVar : (Set) map.get(Long.valueOf(abstractC0452k.c()))) {
                    aVarL.c(cVar.f4036a, cVar.f4037b);
                }
                listIterator.set(AbstractC0452k.a(abstractC0452k.c(), abstractC0452k.d(), aVarL.d()));
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object Z(Cursor cursor) {
        while (cursor.moveToNext()) {
            j(cursor.getInt(0), q.c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer a0(long j2, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {String.valueOf(j2)};
        G0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: v.r
            @Override // v.M.b
            public final Object a(Object obj) {
                return this.f4086a.Z((Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object b0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object c0(Throwable th) {
        throw new p022w.a("Timed out while trying to acquire the lock.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SQLiteDatabase d0(Throwable th) {
        throw new p022w.a("Timed out while trying to open db.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long e0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f f0(long j2, Cursor cursor) {
        cursor.moveToNext();
        return f.c().c(cursor.getLong(0)).b(j2).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f g0(final long j2, SQLiteDatabase sQLiteDatabase) {
        return (f) G0(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: v.D
            @Override // v.M.b
            public final Object a(Object obj) {
                return M.f0(j2, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long h0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean i0(p pVar, SQLiteDatabase sQLiteDatabase) {
        Long lV = V(sQLiteDatabase, pVar);
        return lV == null ? Boolean.FALSE : (Boolean) G0(Q().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lV.toString()}), new b() { // from class: v.t
            @Override // v.M.b
            public final Object a(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List j0(SQLiteDatabase sQLiteDatabase) {
        return (List) G0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: v.J
            @Override // v.M.b
            public final Object a(Object obj) {
                return M.k0((Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List k0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(p.a().b(cursor.getString(1)).d(p024y.a.b(cursor.getInt(2))).c(A0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List l0(p pVar, SQLiteDatabase sQLiteDatabase) {
        List listY0 = y0(sQLiteDatabase, pVar, this.f4034l.d());
        for (p011l.d dVar : p011l.d.values()) {
            if (dVar != pVar.d()) {
                int iD = this.f4034l.d() - listY0.size();
                if (iD <= 0) {
                    break;
                }
                listY0.addAll(y0(sQLiteDatabase, pVar.f(dVar), iD));
            }
        }
        return Y(listY0, z0(sQLiteDatabase, listY0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ p016q.a m0(Map map, p016q.a.C0026a c0026a, Cursor cursor) {
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            q.c.b bVarM = M(cursor.getInt(1));
            long j2 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(p016q.c.c().c(bVarM).b(j2).a());
        }
        B0(c0026a, map);
        c0026a.e(U());
        c0026a.d(R());
        c0026a.c((String) this.f4035m.get());
        return c0026a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ p016q.a n0(String str, final Map map, final p016q.a.C0026a c0026a, SQLiteDatabase sQLiteDatabase) {
        return (p016q.a) G0(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: v.A
            @Override // v.M.b
            public final Object a(Object obj) {
                return this.f4017a.m0(map, c0026a, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o0(List list, p pVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j2 = cursor.getLong(0);
            boolean z2 = cursor.getInt(7) != 0;
            j.a aVarK = j.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z2) {
                aVarK.h(new i(E0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new i(E0(cursor.getString(4)), C0(j2)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(AbstractC0452k.a(j2, pVar, aVarK.d()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object p0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j2 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j2));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j2), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long q0(j jVar, p pVar, SQLiteDatabase sQLiteDatabase) {
        if (X()) {
            j(1L, q.c.b.CACHE_FULL, jVar.j());
            return -1L;
        }
        long jO = O(sQLiteDatabase, pVar);
        int iE = this.f4034l.e();
        byte[] bArrA = jVar.e().a();
        boolean z2 = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jO));
        contentValues.put("transport_name", jVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(jVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(jVar.k()));
        contentValues.put("payload_encoding", jVar.e().b().a());
        contentValues.put("code", jVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z2));
        contentValues.put("payload", z2 ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z2) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i2 = 1; i2 <= iCeil; i2++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i2 - 1) * iE, Math.min(i2 * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i2));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : jVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] r0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            byte[] bArr2 = (byte[]) arrayList.get(i2);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object s0(Cursor cursor) {
        while (cursor.moveToNext()) {
            j(cursor.getInt(0), q.c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object t0(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        G0(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: v.u
            @Override // v.M.b
            public final Object a(Object obj) {
                return this.f4091a.s0((Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean u0(Cursor cursor) {
        return Boolean.valueOf(cursor.getCount() > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object v0(String str, q.c.b bVar, long j2, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) G0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.a())}), new b() { // from class: v.y
            @Override // v.M.b
            public final Object a(Object obj) {
                return M.u0((Cursor) obj);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j2 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.a())});
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(bVar.a()));
            contentValues.put("events_dropped_count", Long.valueOf(j2));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object w0(long j2, p pVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j2));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(p024y.a.a(pVar.d()))}) < 1) {
            contentValues.put("backend_name", pVar.b());
            contentValues.put("priority", Integer.valueOf(p024y.a.a(pVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object x0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.f4032j.a()).execute();
        return null;
    }

    private List y0(SQLiteDatabase sQLiteDatabase, final p pVar, int i2) {
        final ArrayList arrayList = new ArrayList();
        Long lV = V(sQLiteDatabase, pVar);
        if (lV == null) {
            return arrayList;
        }
        G0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lV.toString()}, null, null, null, String.valueOf(i2)), new b() { // from class: v.v
            @Override // v.M.b
            public final Object a(Object obj) {
                return this.f4092a.o0(arrayList, pVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    private Map z0(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((AbstractC0452k) list.get(i2)).c());
            if (i2 < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        G0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new b() { // from class: v.z
            @Override // v.M.b
            public final Object a(Object obj) {
                return M.p0(map, (Cursor) obj);
            }
        });
        return map;
    }

    long P() {
        return S() * T();
    }

    SQLiteDatabase Q() {
        final U u2 = this.f4031i;
        Objects.requireNonNull(u2);
        return (SQLiteDatabase) D0(new d() { // from class: v.E
            @Override // v.M.d
            public final Object a() {
                return u2.getWritableDatabase();
            }
        }, new b() { // from class: v.F
            @Override // v.M.b
            public final Object a(Object obj) {
                return M.d0((Throwable) obj);
            }
        });
    }

    Object W(b bVar) {
        SQLiteDatabase sQLiteDatabaseQ = Q();
        sQLiteDatabaseQ.beginTransaction();
        try {
            Object objA = bVar.a(sQLiteDatabaseQ);
            sQLiteDatabaseQ.setTransactionSuccessful();
            return objA;
        } finally {
            sQLiteDatabaseQ.endTransaction();
        }
    }

    @Override // p021v.InterfaceC0445d
    public int a() {
        final long jA = this.f4032j.a() - this.f4034l.c();
        return ((Integer) W(new b() { // from class: v.I
            @Override // v.M.b
            public final Object a(Object obj) {
                return this.f4023a.a0(jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // p021v.InterfaceC0445d
    public void b(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            Q().compileStatement("DELETE FROM events WHERE _id in " + F0(iterable)).execute();
        }
    }

    @Override // p022w.b
    public Object c(w.b.a aVar) {
        SQLiteDatabase sQLiteDatabaseQ = Q();
        N(sQLiteDatabaseQ);
        try {
            Object objExecute = aVar.execute();
            sQLiteDatabaseQ.setTransactionSuccessful();
            return objExecute;
        } finally {
            sQLiteDatabaseQ.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f4031i.close();
    }

    @Override // p021v.InterfaceC0445d
    public void d(final p pVar, final long j2) {
        W(new b() { // from class: v.o
            @Override // v.M.b
            public final Object a(Object obj) {
                return M.w0(j2, pVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p021v.InterfaceC0445d
    public Iterable e(final p pVar) {
        return (Iterable) W(new b() { // from class: v.L
            @Override // v.M.b
            public final Object a(Object obj) {
                return this.f4028a.l0(pVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p021v.InterfaceC0445d
    public long f(p pVar) {
        return ((Long) G0(Q().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(p024y.a.a(pVar.d()))}), new b() { // from class: v.H
            @Override // v.M.b
            public final Object a(Object obj) {
                return M.e0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // p021v.InterfaceC0444c
    public void g() {
        W(new b() { // from class: v.p
            @Override // v.M.b
            public final Object a(Object obj) {
                return this.f4082a.x0((SQLiteDatabase) obj);
            }
        });
    }

    @Override // p021v.InterfaceC0444c
    public p016q.a h() {
        final p016q.a.C0026a c0026aE = p016q.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (p016q.a) W(new b() { // from class: v.s
            @Override // v.M.b
            public final Object a(Object obj) {
                return this.f4087a.n0(str, map, c0026aE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p021v.InterfaceC0445d
    public void i(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + F0(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            W(new b() { // from class: v.K
                @Override // v.M.b
                public final Object a(Object obj) {
                    return this.f4025a.t0(str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // p021v.InterfaceC0444c
    public void j(final long j2, final q.c.b bVar, final String str) {
        W(new b() { // from class: v.q
            @Override // v.M.b
            public final Object a(Object obj) {
                return M.v0(str, bVar, j2, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p021v.InterfaceC0445d
    public boolean k(final p pVar) {
        return ((Boolean) W(new b() { // from class: v.n
            @Override // v.M.b
            public final Object a(Object obj) {
                return this.f4078a.i0(pVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // p021v.InterfaceC0445d
    public Iterable l() {
        return (Iterable) W(new b() { // from class: v.G
            @Override // v.M.b
            public final Object a(Object obj) {
                return M.j0((SQLiteDatabase) obj);
            }
        });
    }

    @Override // p021v.InterfaceC0445d
    public AbstractC0452k m(final p pVar, final j jVar) {
        p017r.a.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", pVar.d(), jVar.j(), pVar.b());
        long jLongValue = ((Long) W(new b() { // from class: v.m
            @Override // v.M.b
            public final Object a(Object obj) {
                return this.f4075a.q0(jVar, pVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return AbstractC0452k.a(jLongValue, pVar, jVar);
    }
}
