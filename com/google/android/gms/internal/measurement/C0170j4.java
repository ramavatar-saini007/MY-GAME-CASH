package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0170j4 extends AbstractC0205o4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class f1379c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* synthetic */ C0170j4(AbstractC0163i4 abstractC0163i4) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0205o4
    final void a(Object obj, long j2) {
        Object objUnmodifiableList;
        List list = (List) AbstractC0103a5.k(obj, j2);
        if (list instanceof InterfaceC0156h4) {
            objUnmodifiableList = ((InterfaceC0156h4) list).e();
        } else {
            if (f1379c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof G4) && (list instanceof InterfaceC0110b4)) {
                InterfaceC0110b4 interfaceC0110b4 = (InterfaceC0110b4) list;
                if (interfaceC0110b4.c()) {
                    interfaceC0110b4.b();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        AbstractC0103a5.x(obj, j2, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0205o4
    final void b(Object obj, Object obj2, long j2) {
        List list;
        List list2;
        List listI;
        List list3 = (List) AbstractC0103a5.k(obj2, j2);
        int size = list3.size();
        List list4 = (List) AbstractC0103a5.k(obj, j2);
        if (list4.isEmpty()) {
            if (list4 instanceof InterfaceC0156h4) {
                listI = new C0149g4(size);
            } else {
                listI = ((list4 instanceof G4) && (list4 instanceof InterfaceC0110b4)) ? ((InterfaceC0110b4) list4).i(size) : new ArrayList(size);
            }
            AbstractC0103a5.x(obj, j2, listI);
            list2 = listI;
        } else {
            if (f1379c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                AbstractC0103a5.x(obj, j2, arrayList);
                list = arrayList;
            } else if (list4 instanceof V4) {
                C0149g4 c0149g4 = new C0149g4(list4.size() + size);
                c0149g4.addAll(c0149g4.size(), (V4) list4);
                AbstractC0103a5.x(obj, j2, c0149g4);
                list = c0149g4;
            } else {
                boolean z2 = list4 instanceof G4;
                list2 = list4;
                if (z2) {
                    boolean z3 = list4 instanceof InterfaceC0110b4;
                    list2 = list4;
                    if (z3) {
                        InterfaceC0110b4 interfaceC0110b4 = (InterfaceC0110b4) list4;
                        list2 = list4;
                        if (!interfaceC0110b4.c()) {
                            InterfaceC0110b4 interfaceC0110b4I = interfaceC0110b4.i(list4.size() + size);
                            AbstractC0103a5.x(obj, j2, interfaceC0110b4I);
                            list2 = interfaceC0110b4I;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        AbstractC0103a5.x(obj, j2, list3);
    }
}
