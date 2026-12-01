package c.d.b.a.f.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class fa extends k9 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Set<Integer> f9417e;
    public Map<Integer, ha> f;
    public Long g;
    public Long h;

    public fa(m9 m9Var) {
        super(m9Var);
    }

    @Override // c.d.b.a.f.b.k9
    public final boolean p() {
        return false;
    }

    public final ha s(int i) {
        if (this.f.containsKey(Integer.valueOf(i))) {
            return this.f.get(Integer.valueOf(i));
        }
        ha haVar = new ha(this, this.f9416d, null);
        this.f.put(Integer.valueOf(i), haVar);
        return haVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0263  */
    /* JADX WARN: Code duplicated, block: B:104:0x0271 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x033d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x033f  */
    /* JADX WARN: Code duplicated, block: B:157:0x0351  */
    /* JADX WARN: Code duplicated, block: B:159:0x0371  */
    /* JADX WARN: Code duplicated, block: B:212:0x047c  */
    /* JADX WARN: Code duplicated, block: B:214:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:220:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:224:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:225:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:229:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:235:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:237:0x0506  */
    /* JADX WARN: Code duplicated, block: B:240:0x0528  */
    /* JADX WARN: Code duplicated, block: B:244:0x0531  */
    /* JADX WARN: Code duplicated, block: B:247:0x053a  */
    /* JADX WARN: Code duplicated, block: B:249:0x0544  */
    /* JADX WARN: Code duplicated, block: B:251:0x0564  */
    /* JADX WARN: Code duplicated, block: B:252:0x0569  */
    /* JADX WARN: Code duplicated, block: B:254:0x056c  */
    /* JADX WARN: Code duplicated, block: B:258:0x0585 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:283:0x062e  */
    /* JADX WARN: Code duplicated, block: B:286:0x0643  */
    /* JADX WARN: Code duplicated, block: B:290:0x0665  */
    /* JADX WARN: Code duplicated, block: B:291:0x069e  */
    /* JADX WARN: Code duplicated, block: B:294:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:296:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:299:0x0709  */
    /* JADX WARN: Code duplicated, block: B:301:0x070d  */
    /* JADX WARN: Code duplicated, block: B:303:0x0717  */
    /* JADX WARN: Code duplicated, block: B:307:0x0727  */
    /* JADX WARN: Code duplicated, block: B:313:0x0761  */
    /* JADX WARN: Code duplicated, block: B:315:0x0792 A[LOOP:12: B:311:0x075b->B:315:0x0792, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:319:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:324:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:327:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:329:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:331:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:333:0x080d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:339:0x0825  */
    /* JADX WARN: Code duplicated, block: B:342:0x0849  */
    /* JADX WARN: Code duplicated, block: B:345:0x085f  */
    /* JADX WARN: Code duplicated, block: B:347:0x0870  */
    /* JADX WARN: Code duplicated, block: B:349:0x0880  */
    /* JADX WARN: Code duplicated, block: B:350:0x088d  */
    /* JADX WARN: Code duplicated, block: B:352:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:355:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:364:0x090c  */
    /* JADX WARN: Code duplicated, block: B:365:0x0915  */
    /* JADX WARN: Code duplicated, block: B:369:0x0928  */
    /* JADX WARN: Code duplicated, block: B:374:0x0951  */
    /* JADX WARN: Code duplicated, block: B:390:0x09d8  */
    /* JADX WARN: Code duplicated, block: B:424:0x0454 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x05f3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:442:0x04c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:444:0x04b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:451:0x0573 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x0651 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:0x063d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:462:0x074b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:463:0x073d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:467:0x07aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:0x07a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:470:0x083b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:475:0x0931 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:0x08fa A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:479:0x0922 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:481:0x09ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:483:0x094b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:487:0x0216 A[EDGE_INSN: B:487:0x0216->B:81:0x0216 BREAK  A[LOOP:18: B:74:0x01d6->B:82:0x021c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0181  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b8 A[Catch: SQLiteException -> 0x0221, all -> 0x09d4, TryCatch #8 {SQLiteException -> 0x0221, blocks: (B:66:0x01b2, B:68:0x01b8, B:70:0x01be, B:72:0x01ca, B:73:0x01d0, B:74:0x01d6, B:75:0x01de, B:76:0x01f0, B:79:0x0210, B:78:0x01fb), top: B:402:0x01b2 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01d0 A[Catch: SQLiteException -> 0x0221, all -> 0x09d4, TryCatch #8 {SQLiteException -> 0x0221, blocks: (B:66:0x01b2, B:68:0x01b8, B:70:0x01be, B:72:0x01ca, B:73:0x01d0, B:74:0x01d6, B:75:0x01de, B:76:0x01f0, B:79:0x0210, B:78:0x01fb), top: B:402:0x01b2 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x021c A[LOOP:18: B:74:0x01d6->B:82:0x021c, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v103, types: [b.f.a, b.f.h] */
    /* JADX WARN: Type inference failed for: r0v111 */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v116 */
    /* JADX WARN: Type inference failed for: r0v117, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v120 */
    /* JADX WARN: Type inference failed for: r0v121 */
    /* JADX WARN: Type inference failed for: r0v126 */
    /* JADX WARN: Type inference failed for: r0v130, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v180 */
    /* JADX WARN: Type inference failed for: r0v181 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v66, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v67 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final List<c.d.b.a.e.d.y0> t(String str, List<c.d.b.a.e.d.a1> list, List<c.d.b.a.e.d.i1> list2, Long l, Long l2) throws Throwable {
        int i;
        int i2;
        boolean z;
        String str2;
        Object obj;
        Map map;
        Object obj2;
        g gVarQ;
        String str3;
        ?? r7;
        Cursor cursorQuery;
        Map mapEmptyMap;
        Map map2;
        String str4;
        String str5;
        ArrayList arrayList;
        Iterator<Integer> it;
        g gVarQ2;
        String str6;
        ContentValues contentValues;
        b.f.a aVar;
        String strA;
        Map<Integer, List<c.d.b.a.e.d.o0>> mapD0;
        Iterator<Integer> it2;
        int iIntValue;
        Iterator<c.d.b.a.e.d.o0> it3;
        boolean zI;
        c.d.b.a.e.d.o0 next;
        Integer numValueOf;
        la laVar;
        Integer numValueOf2;
        ga gaVar;
        b.f.a aVar2;
        Iterator<c.d.b.a.e.d.a1> it4;
        c.d.b.a.e.d.a1 next2;
        c.d.b.a.e.d.a1 a1VarA;
        g gVarQ3;
        String str7;
        String strC;
        l lVarZ;
        l lVar;
        long j;
        String strC2;
        Map<Integer, List<c.d.b.a.e.d.l0>> mapC0;
        ga gaVar2;
        Iterator<Integer> it5;
        int iIntValue2;
        Iterator<c.d.b.a.e.d.l0> it6;
        boolean zI2;
        Iterator<Integer> it7;
        b.f.a aVar3;
        Iterator<c.d.b.a.e.d.a1> it8;
        ja jaVar;
        Map map3;
        Iterator it9;
        Map map4;
        int iIntValue3;
        c.d.b.a.e.d.g1 g1Var;
        BitSet bitSet;
        BitSet bitSet2;
        b.f.a aVar4;
        List<c.d.b.a.e.d.l0> list3;
        int i3;
        boolean z2;
        Long lValueOf;
        ?? r8;
        Cursor cursorRawQuery;
        ?? r0;
        Iterator it10;
        int iIntValue4;
        c.d.b.a.e.d.g1 g1Var2;
        List<Integer> list4;
        b.f.a aVar5;
        int i4;
        int i5;
        ?? r9;
        Cursor cursorQuery2;
        Object obj3;
        b.v.c.f(str);
        Objects.requireNonNull(list, "null reference");
        Objects.requireNonNull(list2, "null reference");
        this.f9416d = str;
        this.f9417e = new HashSet();
        this.f = new b.f.a();
        this.g = l;
        this.h = l2;
        Iterator<c.d.b.a.e.d.a1> it11 = list.iterator();
        while (true) {
            i = 1;
            i2 = 0;
            if (!it11.hasNext()) {
                z = false;
                break;
            }
            if ("_s".equals(it11.next().C())) {
                z = true;
                break;
            }
        }
        boolean z3 = c.d.b.a.e.d.h9.a() && this.f9757a.g.t(this.f9416d, r.c0);
        boolean z4 = c.d.b.a.e.d.h9.a() && this.f9757a.g.t(this.f9416d, r.b0);
        if (z) {
            g gVarQ4 = q();
            String str8 = this.f9416d;
            gVarQ4.i();
            gVarQ4.b();
            b.v.c.f(str8);
            ContentValues contentValues2 = new ContentValues();
            str2 = "current_session_count";
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                SQLiteDatabase sQLiteDatabaseT = gVarQ4.t();
                str2 = "events";
                sQLiteDatabaseT.update("events", contentValues2, "app_id = ?", new String[]{str8});
                obj = sQLiteDatabaseT;
            } catch (SQLiteException e2) {
                gVarQ4.l().f.c("Error resetting session-scoped event counts. appId", s3.s(str8), e2);
                obj = "Error resetting session-scoped event counts. appId";
            }
        }
        Map mapEmptyMap2 = Collections.emptyMap();
        String str9 = "audience_id";
        Object obj4 = obj;
        obj4 = obj;
        if (z4 && z3) {
            g gVarQ5 = q();
            String str10 = this.f9416d;
            Objects.requireNonNull(gVarQ5);
            b.v.c.f(str10);
            b.f.a aVar6 = new b.f.a();
            try {
                try {
                    cursorQuery2 = gVarQ5.t().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str10}, null, null, null);
                    try {
                        if (cursorQuery2.moveToFirst()) {
                            while (true) {
                                try {
                                    c.d.b.a.e.d.l0 l0Var = (c.d.b.a.e.d.l0) ((c.d.b.a.e.d.u4) ((c.d.b.a.e.d.l0.a) s9.x(c.d.b.a.e.d.l0.F(), cursorQuery2.getBlob(1))).j());
                                    if (l0Var.z()) {
                                        int i6 = cursorQuery2.getInt(i2);
                                        List arrayList2 = (List) aVar6.get(Integer.valueOf(i6));
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                            aVar6.put(Integer.valueOf(i6), arrayList2);
                                        }
                                        arrayList2.add(l0Var);
                                    }
                                } catch (IOException e3) {
                                    gVarQ5.l().f.c("Failed to merge filter. appId", s3.s(str10), e3);
                                }
                                if (!cursorQuery2.moveToNext()) {
                                    break;
                                }
                                i2 = 0;
                            }
                            cursorQuery2.close();
                            map = aVar6;
                            obj2 = aVar6;
                        } else {
                            mapEmptyMap2 = Collections.emptyMap();
                            obj3 = aVar6;
                            cursorQuery2.close();
                            obj4 = obj3;
                            map = mapEmptyMap2;
                            obj2 = obj4;
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        gVarQ5.l().f.c("Database error querying filters. appId", s3.s(str10), e);
                        mapEmptyMap2 = Collections.emptyMap();
                        obj3 = "Database error querying filters. appId";
                        obj4 = "Database error querying filters. appId";
                        if (cursorQuery2 != null) {
                        }
                        map = mapEmptyMap2;
                        obj2 = obj4;
                        gVarQ = q();
                        str3 = this.f9416d;
                        gVarQ.i();
                        gVarQ.b();
                        b.v.c.f(str3);
                        try {
                            cursorQuery = gVarQ.t().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str3}, null, null, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    aVar5 = new b.f.a();
                                    i4 = 0;
                                    while (true) {
                                        i5 = cursorQuery.getInt(i4);
                                        try {
                                            aVar5.put(Integer.valueOf(i5), (c.d.b.a.e.d.g1) ((c.d.b.a.e.d.u4) ((c.d.b.a.e.d.g1.a) s9.x(c.d.b.a.e.d.g1.J(), cursorQuery.getBlob(i))).j()));
                                        } catch (IOException e5) {
                                            gVarQ.l().f.d("Failed to merge filter results. appId, audienceId, error", s3.s(str3), Integer.valueOf(i5), e5);
                                        }
                                        if (!cursorQuery.moveToNext()) {
                                            break;
                                        }
                                        aVar5 = aVar5;
                                        i4 = 0;
                                        i = 1;
                                    }
                                    cursorQuery.close();
                                    map2 = aVar5;
                                } else {
                                    if (c.d.b.a.e.d.n9.a()) {
                                        mapEmptyMap = Collections.emptyMap();
                                        cursorQuery.close();
                                        map2 = mapEmptyMap;
                                    }
                                    cursorQuery.close();
                                    map2 = null;
                                }
                            } catch (SQLiteException e6) {
                                e = e6;
                                gVarQ.l().f.c("Database error querying filter results. appId", s3.s(str3), e);
                                if (c.d.b.a.e.d.n9.a() && gVarQ.f9757a.g.t(str3, r.F0)) {
                                    mapEmptyMap = Collections.emptyMap();
                                    if (cursorQuery != null) {
                                    }
                                    map2 = mapEmptyMap;
                                    if (c.d.b.a.e.d.n9.a()) {
                                    }
                                    str4 = "audience_id";
                                    str5 = "Skipping failed audience ID";
                                    if (!list.isEmpty()) {
                                        gaVar = new ga(this, null);
                                        aVar2 = new b.f.a();
                                        it4 = list.iterator();
                                        while (it4.hasNext()) {
                                            next2 = it4.next();
                                            a1VarA = gaVar.a(this.f9416d, next2);
                                            if (a1VarA != null) {
                                                gVarQ3 = q();
                                                str7 = this.f9416d;
                                                strC = a1VarA.C();
                                                lVarZ = gVarQ3.z(str7, next2.C());
                                                if (lVarZ == null) {
                                                    gVarQ3.l().i.c("Event aggregate wasn't created during raw event logging. appId, event", s3.s(str7), gVarQ3.e().u(strC));
                                                    lVar = new l(str7, next2.C(), 1L, 1L, 1L, next2.E(), 0L, null, null, null, null);
                                                } else {
                                                    lVar = new l(lVarZ.f9544a, lVarZ.f9545b, lVarZ.f9546c + 1, lVarZ.f9547d + 1, lVarZ.f9548e + 1, lVarZ.f, lVarZ.g, lVarZ.h, lVarZ.i, lVarZ.j, lVarZ.k);
                                                }
                                                q().H(lVar);
                                                j = lVar.f9546c;
                                                strC2 = a1VarA.C();
                                                mapC0 = (Map) aVar2.get(strC2);
                                                if (mapC0 == null) {
                                                    mapC0 = q().c0(this.f9416d, strC2);
                                                    if (c.d.b.a.e.d.n9.a()) {
                                                        gaVar2 = gaVar;
                                                        if (!this.f9757a.g.t(this.f9416d, r.F0)) {
                                                        }
                                                        aVar2.put(strC2, mapC0);
                                                    } else {
                                                        gaVar2 = gaVar;
                                                    }
                                                    if (mapC0 == null) {
                                                        mapC0 = new b.f.a();
                                                    }
                                                    aVar2.put(strC2, mapC0);
                                                } else {
                                                    gaVar2 = gaVar;
                                                }
                                                it5 = mapC0.keySet().iterator();
                                                while (it5.hasNext()) {
                                                    iIntValue2 = it5.next().intValue();
                                                    if (this.f9417e.contains(Integer.valueOf(iIntValue2))) {
                                                        l().n.b("Skipping failed audience ID", Integer.valueOf(iIntValue2));
                                                    } else {
                                                        it6 = mapC0.get(Integer.valueOf(iIntValue2)).iterator();
                                                        zI2 = true;
                                                        while (true) {
                                                            if (it6.hasNext()) {
                                                                it7 = it5;
                                                                aVar3 = aVar2;
                                                                it8 = it4;
                                                                break;
                                                            }
                                                            c.d.b.a.e.d.l0 next3 = it6.next();
                                                            it7 = it5;
                                                            aVar3 = aVar2;
                                                            jaVar = new ja(this, this.f9416d, iIntValue2, next3);
                                                            it8 = it4;
                                                            zI2 = jaVar.i(this.g, this.h, a1VarA, j, lVar, u(iIntValue2, next3.v()));
                                                            if (zI2) {
                                                                this.f9417e.add(Integer.valueOf(iIntValue2));
                                                                break;
                                                            }
                                                            s(iIntValue2).b(jaVar);
                                                            it5 = it7;
                                                            aVar2 = aVar3;
                                                            it4 = it8;
                                                        }
                                                        if (!zI2) {
                                                            this.f9417e.add(Integer.valueOf(iIntValue2));
                                                        }
                                                        it5 = it7;
                                                        aVar2 = aVar3;
                                                        it4 = it8;
                                                    }
                                                }
                                                gaVar = gaVar2;
                                            }
                                        }
                                    }
                                    if (!list2.isEmpty()) {
                                        aVar = new b.f.a();
                                        while (r2.hasNext()) {
                                            strA = i1Var.A();
                                            mapD0 = (Map) aVar.get(strA);
                                            if (mapD0 == null) {
                                                mapD0 = q().d0(this.f9416d, strA);
                                                if (c.d.b.a.e.d.n9.a()) {
                                                }
                                                aVar.put(strA, mapD0);
                                            }
                                            it2 = mapD0.keySet().iterator();
                                            while (it2.hasNext()) {
                                                iIntValue = it2.next().intValue();
                                                if (this.f9417e.contains(Integer.valueOf(iIntValue))) {
                                                    l().n.b(str5, Integer.valueOf(iIntValue));
                                                    break;
                                                    break;
                                                }
                                                it3 = mapD0.get(Integer.valueOf(iIntValue)).iterator();
                                                zI = true;
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        aVar = aVar;
                                                        str5 = str5;
                                                        break;
                                                    }
                                                    next = it3.next();
                                                    if (l().x(2)) {
                                                        u3 u3Var = l().n;
                                                        Integer numValueOf3 = Integer.valueOf(iIntValue);
                                                        if (next.s()) {
                                                            numValueOf2 = Integer.valueOf(next.t());
                                                        } else {
                                                            numValueOf2 = null;
                                                        }
                                                        u3Var.d("Evaluating filter. audience, filter, property", numValueOf3, numValueOf2, e().y(next.u()));
                                                        l().n.b("Filter definition", h().y(next));
                                                    } else {
                                                        aVar = aVar;
                                                    }
                                                    if (next.s()) {
                                                    }
                                                    u3 u3Var2 = l().i;
                                                    Object objS = s3.s(this.f9416d);
                                                    if (next.s()) {
                                                        numValueOf = Integer.valueOf(next.t());
                                                    } else {
                                                        numValueOf = null;
                                                    }
                                                    u3Var2.c("Invalid property filter ID. appId, id", objS, String.valueOf(numValueOf));
                                                    zI = false;
                                                    break;
                                                    if (!zI) {
                                                        this.f9417e.add(Integer.valueOf(iIntValue));
                                                    }
                                                    aVar = aVar;
                                                    str5 = str5;
                                                    s(iIntValue).b(laVar);
                                                    aVar = aVar;
                                                    str5 = str5;
                                                }
                                            }
                                        }
                                    }
                                    arrayList = new ArrayList();
                                    Set<Integer> setKeySet = this.f.keySet();
                                    setKeySet.removeAll(this.f9417e);
                                    it = setKeySet.iterator();
                                    while (it.hasNext()) {
                                        int iIntValue5 = it.next().intValue();
                                        c.d.b.a.e.d.y0 y0VarA = this.f.get(Integer.valueOf(iIntValue5)).a(iIntValue5);
                                        arrayList.add(y0VarA);
                                        gVarQ2 = q();
                                        str6 = this.f9416d;
                                        c.d.b.a.e.d.g1 g1VarX = y0VarA.x();
                                        gVarQ2.i();
                                        gVarQ2.b();
                                        b.v.c.f(str6);
                                        Objects.requireNonNull(g1VarX, "null reference");
                                        byte[] bArrG = g1VarX.g();
                                        contentValues = new ContentValues();
                                        contentValues.put("app_id", str6);
                                        contentValues.put(str4, Integer.valueOf(iIntValue5));
                                        contentValues.put("current_results", bArrG);
                                        if (gVarQ2.t().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                            gVarQ2.l().f.b("Failed to insert filter results (got -1). appId", s3.s(str6));
                                        }
                                    }
                                    return arrayList;
                                }
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                map2 = null;
                                if (c.d.b.a.e.d.n9.a()) {
                                }
                                str4 = "audience_id";
                                str5 = "Skipping failed audience ID";
                                if (!list.isEmpty()) {
                                    gaVar = new ga(this, null);
                                    aVar2 = new b.f.a();
                                    it4 = list.iterator();
                                    while (it4.hasNext()) {
                                        next2 = it4.next();
                                        a1VarA = gaVar.a(this.f9416d, next2);
                                        if (a1VarA != null) {
                                            gVarQ3 = q();
                                            str7 = this.f9416d;
                                            strC = a1VarA.C();
                                            lVarZ = gVarQ3.z(str7, next2.C());
                                            if (lVarZ == null) {
                                                gVarQ3.l().i.c("Event aggregate wasn't created during raw event logging. appId, event", s3.s(str7), gVarQ3.e().u(strC));
                                                lVar = new l(str7, next2.C(), 1L, 1L, 1L, next2.E(), 0L, null, null, null, null);
                                            } else {
                                                lVar = new l(lVarZ.f9544a, lVarZ.f9545b, lVarZ.f9546c + 1, lVarZ.f9547d + 1, lVarZ.f9548e + 1, lVarZ.f, lVarZ.g, lVarZ.h, lVarZ.i, lVarZ.j, lVarZ.k);
                                            }
                                            q().H(lVar);
                                            j = lVar.f9546c;
                                            strC2 = a1VarA.C();
                                            mapC0 = (Map) aVar2.get(strC2);
                                            if (mapC0 == null) {
                                                mapC0 = q().c0(this.f9416d, strC2);
                                                if (c.d.b.a.e.d.n9.a()) {
                                                    gaVar2 = gaVar;
                                                    if (!this.f9757a.g.t(this.f9416d, r.F0)) {
                                                    }
                                                    aVar2.put(strC2, mapC0);
                                                } else {
                                                    gaVar2 = gaVar;
                                                }
                                                if (mapC0 == null) {
                                                    mapC0 = new b.f.a();
                                                }
                                                aVar2.put(strC2, mapC0);
                                            } else {
                                                gaVar2 = gaVar;
                                            }
                                            it5 = mapC0.keySet().iterator();
                                            while (it5.hasNext()) {
                                                iIntValue2 = it5.next().intValue();
                                                if (this.f9417e.contains(Integer.valueOf(iIntValue2))) {
                                                    l().n.b("Skipping failed audience ID", Integer.valueOf(iIntValue2));
                                                } else {
                                                    it6 = mapC0.get(Integer.valueOf(iIntValue2)).iterator();
                                                    zI2 = true;
                                                    while (true) {
                                                        if (it6.hasNext()) {
                                                            it7 = it5;
                                                            aVar3 = aVar2;
                                                            it8 = it4;
                                                            break;
                                                        }
                                                        c.d.b.a.e.d.l0 next4 = it6.next();
                                                        it7 = it5;
                                                        aVar3 = aVar2;
                                                        jaVar = new ja(this, this.f9416d, iIntValue2, next4);
                                                        it8 = it4;
                                                        zI2 = jaVar.i(this.g, this.h, a1VarA, j, lVar, u(iIntValue2, next4.v()));
                                                        if (zI2) {
                                                            this.f9417e.add(Integer.valueOf(iIntValue2));
                                                            break;
                                                        }
                                                        s(iIntValue2).b(jaVar);
                                                        it5 = it7;
                                                        aVar2 = aVar3;
                                                        it4 = it8;
                                                    }
                                                    if (!zI2) {
                                                        this.f9417e.add(Integer.valueOf(iIntValue2));
                                                    }
                                                    it5 = it7;
                                                    aVar2 = aVar3;
                                                    it4 = it8;
                                                }
                                            }
                                            gaVar = gaVar2;
                                        }
                                    }
                                }
                                if (!list2.isEmpty()) {
                                    aVar = new b.f.a();
                                    while (r2.hasNext()) {
                                        strA = i1Var.A();
                                        mapD0 = (Map) aVar.get(strA);
                                        if (mapD0 == null) {
                                            mapD0 = q().d0(this.f9416d, strA);
                                            mapD0 = c.d.b.a.e.d.n9.a() ? new b.f.a<>() : new b.f.a<>();
                                            aVar.put(strA, mapD0);
                                        }
                                        it2 = mapD0.keySet().iterator();
                                        while (it2.hasNext()) {
                                            iIntValue = it2.next().intValue();
                                            if (this.f9417e.contains(Integer.valueOf(iIntValue))) {
                                                l().n.b(str5, Integer.valueOf(iIntValue));
                                                break;
                                            }
                                            it3 = mapD0.get(Integer.valueOf(iIntValue)).iterator();
                                            zI = true;
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    aVar = aVar;
                                                    str5 = str5;
                                                    break;
                                                }
                                                next = it3.next();
                                                if (l().x(2)) {
                                                    u3 u3Var3 = l().n;
                                                    Integer numValueOf4 = Integer.valueOf(iIntValue);
                                                    if (next.s()) {
                                                        numValueOf2 = Integer.valueOf(next.t());
                                                    } else {
                                                        numValueOf2 = null;
                                                    }
                                                    u3Var3.d("Evaluating filter. audience, filter, property", numValueOf4, numValueOf2, e().y(next.u()));
                                                    l().n.b("Filter definition", h().y(next));
                                                } else {
                                                    aVar = aVar;
                                                }
                                                if (next.s()) {
                                                }
                                                u3 u3Var4 = l().i;
                                                Object objS2 = s3.s(this.f9416d);
                                                if (next.s()) {
                                                    numValueOf = Integer.valueOf(next.t());
                                                } else {
                                                    numValueOf = null;
                                                }
                                                u3Var4.c("Invalid property filter ID. appId, id", objS2, String.valueOf(numValueOf));
                                                zI = false;
                                                break;
                                                if (!zI) {
                                                    this.f9417e.add(Integer.valueOf(iIntValue));
                                                }
                                                aVar = aVar;
                                                str5 = str5;
                                                s(iIntValue).b(laVar);
                                                aVar = aVar;
                                                str5 = str5;
                                            }
                                        }
                                    }
                                }
                                arrayList = new ArrayList();
                                Set<Integer> setKeySet2 = this.f.keySet();
                                setKeySet2.removeAll(this.f9417e);
                                it = setKeySet2.iterator();
                                while (it.hasNext()) {
                                    int iIntValue6 = it.next().intValue();
                                    c.d.b.a.e.d.y0 y0VarA2 = this.f.get(Integer.valueOf(iIntValue6)).a(iIntValue6);
                                    arrayList.add(y0VarA2);
                                    gVarQ2 = q();
                                    str6 = this.f9416d;
                                    c.d.b.a.e.d.g1 g1VarX2 = y0VarA2.x();
                                    gVarQ2.i();
                                    gVarQ2.b();
                                    b.v.c.f(str6);
                                    Objects.requireNonNull(g1VarX2, "null reference");
                                    byte[] bArrG2 = g1VarX2.g();
                                    contentValues = new ContentValues();
                                    contentValues.put("app_id", str6);
                                    contentValues.put(str4, Integer.valueOf(iIntValue6));
                                    contentValues.put("current_results", bArrG2);
                                    try {
                                        try {
                                            if (gVarQ2.t().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                gVarQ2.l().f.b("Failed to insert filter results (got -1). appId", s3.s(str6));
                                            }
                                        } catch (SQLiteException e7) {
                                            e = e7;
                                            gVarQ2.l().f.c("Error storing filter results. appId", s3.s(str6), e);
                                        }
                                    } catch (SQLiteException e8) {
                                        e = e8;
                                    }
                                }
                                return arrayList;
                            }
                            if (c.d.b.a.e.d.n9.a()) {
                            }
                            str4 = "audience_id";
                            str5 = "Skipping failed audience ID";
                            if (!list.isEmpty()) {
                                gaVar = new ga(this, null);
                                aVar2 = new b.f.a();
                                it4 = list.iterator();
                                while (it4.hasNext()) {
                                    next2 = it4.next();
                                    a1VarA = gaVar.a(this.f9416d, next2);
                                    if (a1VarA != null) {
                                        gVarQ3 = q();
                                        str7 = this.f9416d;
                                        strC = a1VarA.C();
                                        lVarZ = gVarQ3.z(str7, next2.C());
                                        if (lVarZ == null) {
                                            gVarQ3.l().i.c("Event aggregate wasn't created during raw event logging. appId, event", s3.s(str7), gVarQ3.e().u(strC));
                                            lVar = new l(str7, next2.C(), 1L, 1L, 1L, next2.E(), 0L, null, null, null, null);
                                        } else {
                                            lVar = new l(lVarZ.f9544a, lVarZ.f9545b, lVarZ.f9546c + 1, lVarZ.f9547d + 1, lVarZ.f9548e + 1, lVarZ.f, lVarZ.g, lVarZ.h, lVarZ.i, lVarZ.j, lVarZ.k);
                                        }
                                        q().H(lVar);
                                        j = lVar.f9546c;
                                        strC2 = a1VarA.C();
                                        mapC0 = (Map) aVar2.get(strC2);
                                        if (mapC0 == null) {
                                            mapC0 = q().c0(this.f9416d, strC2);
                                            if (c.d.b.a.e.d.n9.a()) {
                                                gaVar2 = gaVar;
                                                if (!this.f9757a.g.t(this.f9416d, r.F0)) {
                                                }
                                                aVar2.put(strC2, mapC0);
                                            } else {
                                                gaVar2 = gaVar;
                                            }
                                            if (mapC0 == null) {
                                                mapC0 = new b.f.a();
                                            }
                                            aVar2.put(strC2, mapC0);
                                        } else {
                                            gaVar2 = gaVar;
                                        }
                                        it5 = mapC0.keySet().iterator();
                                        while (it5.hasNext()) {
                                            iIntValue2 = it5.next().intValue();
                                            if (this.f9417e.contains(Integer.valueOf(iIntValue2))) {
                                                l().n.b("Skipping failed audience ID", Integer.valueOf(iIntValue2));
                                            } else {
                                                it6 = mapC0.get(Integer.valueOf(iIntValue2)).iterator();
                                                zI2 = true;
                                                while (true) {
                                                    if (it6.hasNext()) {
                                                        it7 = it5;
                                                        aVar3 = aVar2;
                                                        it8 = it4;
                                                        break;
                                                    }
                                                    c.d.b.a.e.d.l0 next5 = it6.next();
                                                    it7 = it5;
                                                    aVar3 = aVar2;
                                                    jaVar = new ja(this, this.f9416d, iIntValue2, next5);
                                                    it8 = it4;
                                                    zI2 = jaVar.i(this.g, this.h, a1VarA, j, lVar, u(iIntValue2, next5.v()));
                                                    if (zI2) {
                                                        this.f9417e.add(Integer.valueOf(iIntValue2));
                                                        break;
                                                    }
                                                    s(iIntValue2).b(jaVar);
                                                    it5 = it7;
                                                    aVar2 = aVar3;
                                                    it4 = it8;
                                                }
                                                if (!zI2) {
                                                    this.f9417e.add(Integer.valueOf(iIntValue2));
                                                }
                                                it5 = it7;
                                                aVar2 = aVar3;
                                                it4 = it8;
                                            }
                                        }
                                        gaVar = gaVar2;
                                    }
                                }
                            }
                            if (!list2.isEmpty()) {
                                aVar = new b.f.a();
                                while (r2.hasNext()) {
                                    strA = i1Var.A();
                                    mapD0 = (Map) aVar.get(strA);
                                    if (mapD0 == null) {
                                        mapD0 = q().d0(this.f9416d, strA);
                                        if (c.d.b.a.e.d.n9.a()) {
                                        }
                                        aVar.put(strA, mapD0);
                                    }
                                    it2 = mapD0.keySet().iterator();
                                    while (it2.hasNext()) {
                                        iIntValue = it2.next().intValue();
                                        if (this.f9417e.contains(Integer.valueOf(iIntValue))) {
                                            l().n.b(str5, Integer.valueOf(iIntValue));
                                            break;
                                            break;
                                        }
                                        it3 = mapD0.get(Integer.valueOf(iIntValue)).iterator();
                                        zI = true;
                                        while (true) {
                                            if (it3.hasNext()) {
                                                aVar = aVar;
                                                str5 = str5;
                                                break;
                                            }
                                            next = it3.next();
                                            if (l().x(2)) {
                                                u3 u3Var5 = l().n;
                                                Integer numValueOf5 = Integer.valueOf(iIntValue);
                                                if (next.s()) {
                                                    numValueOf2 = Integer.valueOf(next.t());
                                                } else {
                                                    numValueOf2 = null;
                                                }
                                                u3Var5.d("Evaluating filter. audience, filter, property", numValueOf5, numValueOf2, e().y(next.u()));
                                                l().n.b("Filter definition", h().y(next));
                                            } else {
                                                aVar = aVar;
                                            }
                                            if (next.s()) {
                                            }
                                            u3 u3Var6 = l().i;
                                            Object objS3 = s3.s(this.f9416d);
                                            if (next.s()) {
                                                numValueOf = Integer.valueOf(next.t());
                                            } else {
                                                numValueOf = null;
                                            }
                                            u3Var6.c("Invalid property filter ID. appId, id", objS3, String.valueOf(numValueOf));
                                            zI = false;
                                            break;
                                            if (!zI) {
                                                this.f9417e.add(Integer.valueOf(iIntValue));
                                            }
                                            aVar = aVar;
                                            str5 = str5;
                                            s(iIntValue).b(laVar);
                                            aVar = aVar;
                                            str5 = str5;
                                        }
                                    }
                                }
                            }
                            arrayList = new ArrayList();
                            Set<Integer> setKeySet3 = this.f.keySet();
                            setKeySet3.removeAll(this.f9417e);
                            it = setKeySet3.iterator();
                            while (it.hasNext()) {
                                int iIntValue7 = it.next().intValue();
                                c.d.b.a.e.d.y0 y0VarA3 = this.f.get(Integer.valueOf(iIntValue7)).a(iIntValue7);
                                arrayList.add(y0VarA3);
                                gVarQ2 = q();
                                str6 = this.f9416d;
                                c.d.b.a.e.d.g1 g1VarX3 = y0VarA3.x();
                                gVarQ2.i();
                                gVarQ2.b();
                                b.v.c.f(str6);
                                Objects.requireNonNull(g1VarX3, "null reference");
                                byte[] bArrG3 = g1VarX3.g();
                                contentValues = new ContentValues();
                                contentValues.put("app_id", str6);
                                contentValues.put(str4, Integer.valueOf(iIntValue7));
                                contentValues.put("current_results", bArrG3);
                                if (gVarQ2.t().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                    gVarQ2.l().f.b("Failed to insert filter results (got -1). appId", s3.s(str6));
                                }
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            r7 = obj2;
                            if (r7 != 0) {
                                r7.close();
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r9 = str2;
                    if (r9 != 0) {
                        r9.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e9) {
                e = e9;
                cursorQuery2 = null;
            } catch (Throwable th3) {
                th = th3;
                r9 = 0;
                if (r9 != 0) {
                    r9.close();
                }
                throw th;
            }
        } else {
            map = mapEmptyMap2;
            obj2 = obj4;
        }
        gVarQ = q();
        str3 = this.f9416d;
        gVarQ.i();
        gVarQ.b();
        b.v.c.f(str3);
        try {
            cursorQuery = gVarQ.t().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str3}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                if (c.d.b.a.e.d.n9.a() && gVarQ.f9757a.g.t(str3, r.F0)) {
                    mapEmptyMap = Collections.emptyMap();
                    cursorQuery.close();
                    map2 = mapEmptyMap;
                }
                cursorQuery.close();
                map2 = null;
            } else {
                aVar5 = new b.f.a();
                i4 = 0;
                while (true) {
                    i5 = cursorQuery.getInt(i4);
                    aVar5.put(Integer.valueOf(i5), (c.d.b.a.e.d.g1) ((c.d.b.a.e.d.u4) ((c.d.b.a.e.d.g1.a) s9.x(c.d.b.a.e.d.g1.J(), cursorQuery.getBlob(i))).j()));
                    if (!cursorQuery.moveToNext()) {
                        break;
                        break;
                    }
                    aVar5 = aVar5;
                    i4 = 0;
                    i = 1;
                }
                cursorQuery.close();
                map2 = aVar5;
            }
        } catch (SQLiteException e10) {
            e = e10;
            cursorQuery = null;
        } catch (Throwable th4) {
            th = th4;
            r7 = 0;
            if (r7 != 0) {
                r7.close();
            }
            throw th;
        }
        if (((c.d.b.a.e.d.n9.a() || !this.f9757a.g.t(this.f9416d, r.F0)) && map2 == null) || map2.isEmpty()) {
            str4 = "audience_id";
        } else {
            HashSet hashSet = new HashSet(map2.keySet());
            if (z) {
                String str11 = this.f9416d;
                b.v.c.f(str11);
                b.f.a aVar7 = new b.f.a();
                if (!map2.isEmpty()) {
                    g gVarQ6 = q();
                    gVarQ6.i();
                    gVarQ6.b();
                    b.v.c.f(str11);
                    ?? aVar8 = new b.f.a();
                    SQLiteDatabase sQLiteDatabaseT2 = gVarQ6.t();
                    try {
                        try {
                            try {
                                String[] strArr = new String[2];
                                strArr[0] = str11;
                                try {
                                    strArr[1] = str11;
                                    cursorRawQuery = sQLiteDatabaseT2.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", strArr);
                                    try {
                                        if (cursorRawQuery.moveToFirst()) {
                                            int i7 = 0;
                                            while (true) {
                                                int i8 = cursorRawQuery.getInt(i7);
                                                List arrayList3 = (List) aVar8.get(Integer.valueOf(i8));
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                    aVar8.put(Integer.valueOf(i8), arrayList3);
                                                }
                                                try {
                                                    arrayList3.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                    if (!cursorRawQuery.moveToNext()) {
                                                        break;
                                                    }
                                                    i7 = 0;
                                                } catch (SQLiteException e11) {
                                                    e = e11;
                                                    gVarQ6.l().f.c("Database error querying scoped filters. appId", s3.s(str11), e);
                                                    if (c.d.b.a.e.d.n9.a()) {
                                                        if (cursorRawQuery != null) {
                                                            cursorRawQuery.close();
                                                        }
                                                        r0 = 0;
                                                    } else {
                                                        if (cursorRawQuery != null) {
                                                            cursorRawQuery.close();
                                                        }
                                                        r0 = 0;
                                                    }
                                                    r0 = aVar8;
                                                    it10 = map2.keySet().iterator();
                                                    while (it10.hasNext()) {
                                                        iIntValue4 = ((Integer) it10.next()).intValue();
                                                        g1Var2 = (c.d.b.a.e.d.g1) map2.get(Integer.valueOf(iIntValue4));
                                                        list4 = (List) r0.get(Integer.valueOf(iIntValue4));
                                                        if (list4 != null) {
                                                        }
                                                        it10 = it10;
                                                        aVar7.put(Integer.valueOf(iIntValue4), g1Var2);
                                                        it10 = it10;
                                                        r0 = r0;
                                                    }
                                                    map3 = aVar7;
                                                    it9 = hashSet.iterator();
                                                    map4 = map;
                                                    while (it9.hasNext()) {
                                                        iIntValue3 = ((Integer) it9.next()).intValue();
                                                        g1Var = (c.d.b.a.e.d.g1) map3.get(Integer.valueOf(iIntValue3));
                                                        bitSet = new BitSet();
                                                        bitSet2 = new BitSet();
                                                        aVar4 = new b.f.a();
                                                        if (g1Var != null) {
                                                            for (c.d.b.a.e.d.z0 z0Var : g1Var.F()) {
                                                                if (z0Var.t()) {
                                                                    Integer numValueOf6 = Integer.valueOf(z0Var.u());
                                                                    if (z0Var.v()) {
                                                                        lValueOf = Long.valueOf(z0Var.w());
                                                                    } else {
                                                                        lValueOf = null;
                                                                    }
                                                                    aVar4.put(numValueOf6, lValueOf);
                                                                }
                                                            }
                                                        }
                                                        b.f.a aVar9 = new b.f.a();
                                                        if (g1Var != null) {
                                                            while (r2.hasNext()) {
                                                                if (!h1Var.u()) {
                                                                }
                                                                map3 = map3;
                                                            }
                                                        }
                                                        Map map5 = map3;
                                                        if (g1Var != null) {
                                                            for (i3 = 0; i3 < (g1Var.w() << 6); i3++) {
                                                                if (s9.Q(g1Var.s(), i3)) {
                                                                    l().n.c("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue3), Integer.valueOf(i3));
                                                                    bitSet2.set(i3);
                                                                    if (s9.Q(g1Var.B(), i3)) {
                                                                        bitSet.set(i3);
                                                                        z2 = true;
                                                                    } else {
                                                                        z2 = false;
                                                                    }
                                                                } else {
                                                                    z2 = false;
                                                                }
                                                                if (!z2) {
                                                                    aVar4.remove(Integer.valueOf(i3));
                                                                }
                                                            }
                                                        }
                                                        c.d.b.a.e.d.g1 g1Var3 = (c.d.b.a.e.d.g1) map2.get(Integer.valueOf(iIntValue3));
                                                        if (!z4) {
                                                        }
                                                        this.f.put(Integer.valueOf(iIntValue3), new ha(this, this.f9416d, g1Var3, bitSet, bitSet2, aVar4, aVar9, null));
                                                        str9 = str9;
                                                        map4 = map4;
                                                        map3 = map5;
                                                    }
                                                    str4 = str9;
                                                    str5 = "Skipping failed audience ID";
                                                    if (!list.isEmpty()) {
                                                        gaVar = new ga(this, null);
                                                        aVar2 = new b.f.a();
                                                        it4 = list.iterator();
                                                        while (it4.hasNext()) {
                                                            next2 = it4.next();
                                                            a1VarA = gaVar.a(this.f9416d, next2);
                                                            if (a1VarA != null) {
                                                                gVarQ3 = q();
                                                                str7 = this.f9416d;
                                                                strC = a1VarA.C();
                                                                lVarZ = gVarQ3.z(str7, next2.C());
                                                                if (lVarZ == null) {
                                                                    gVarQ3.l().i.c("Event aggregate wasn't created during raw event logging. appId, event", s3.s(str7), gVarQ3.e().u(strC));
                                                                    lVar = new l(str7, next2.C(), 1L, 1L, 1L, next2.E(), 0L, null, null, null, null);
                                                                } else {
                                                                    lVar = new l(lVarZ.f9544a, lVarZ.f9545b, lVarZ.f9546c + 1, lVarZ.f9547d + 1, lVarZ.f9548e + 1, lVarZ.f, lVarZ.g, lVarZ.h, lVarZ.i, lVarZ.j, lVarZ.k);
                                                                }
                                                                q().H(lVar);
                                                                j = lVar.f9546c;
                                                                strC2 = a1VarA.C();
                                                                mapC0 = (Map) aVar2.get(strC2);
                                                                if (mapC0 == null) {
                                                                    mapC0 = q().c0(this.f9416d, strC2);
                                                                    if (c.d.b.a.e.d.n9.a()) {
                                                                        gaVar2 = gaVar;
                                                                        if (!this.f9757a.g.t(this.f9416d, r.F0)) {
                                                                        }
                                                                        aVar2.put(strC2, mapC0);
                                                                    } else {
                                                                        gaVar2 = gaVar;
                                                                    }
                                                                    if (mapC0 == null) {
                                                                        mapC0 = new b.f.a();
                                                                    }
                                                                    aVar2.put(strC2, mapC0);
                                                                } else {
                                                                    gaVar2 = gaVar;
                                                                }
                                                                it5 = mapC0.keySet().iterator();
                                                                while (it5.hasNext()) {
                                                                    iIntValue2 = it5.next().intValue();
                                                                    if (this.f9417e.contains(Integer.valueOf(iIntValue2))) {
                                                                        l().n.b("Skipping failed audience ID", Integer.valueOf(iIntValue2));
                                                                    } else {
                                                                        it6 = mapC0.get(Integer.valueOf(iIntValue2)).iterator();
                                                                        zI2 = true;
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                it7 = it5;
                                                                                aVar3 = aVar2;
                                                                                it8 = it4;
                                                                                break;
                                                                            }
                                                                            c.d.b.a.e.d.l0 next6 = it6.next();
                                                                            it7 = it5;
                                                                            aVar3 = aVar2;
                                                                            jaVar = new ja(this, this.f9416d, iIntValue2, next6);
                                                                            it8 = it4;
                                                                            zI2 = jaVar.i(this.g, this.h, a1VarA, j, lVar, u(iIntValue2, next6.v()));
                                                                            if (zI2) {
                                                                                this.f9417e.add(Integer.valueOf(iIntValue2));
                                                                                break;
                                                                            }
                                                                            s(iIntValue2).b(jaVar);
                                                                            it5 = it7;
                                                                            aVar2 = aVar3;
                                                                            it4 = it8;
                                                                        }
                                                                        if (!zI2) {
                                                                            this.f9417e.add(Integer.valueOf(iIntValue2));
                                                                        }
                                                                        it5 = it7;
                                                                        aVar2 = aVar3;
                                                                        it4 = it8;
                                                                    }
                                                                }
                                                                gaVar = gaVar2;
                                                            }
                                                        }
                                                    }
                                                    if (!list2.isEmpty()) {
                                                        aVar = new b.f.a();
                                                        while (r2.hasNext()) {
                                                            strA = i1Var.A();
                                                            mapD0 = (Map) aVar.get(strA);
                                                            if (mapD0 == null) {
                                                                mapD0 = q().d0(this.f9416d, strA);
                                                                if (c.d.b.a.e.d.n9.a()) {
                                                                }
                                                                aVar.put(strA, mapD0);
                                                            }
                                                            it2 = mapD0.keySet().iterator();
                                                            while (it2.hasNext()) {
                                                                iIntValue = it2.next().intValue();
                                                                if (this.f9417e.contains(Integer.valueOf(iIntValue))) {
                                                                    l().n.b(str5, Integer.valueOf(iIntValue));
                                                                    break;
                                                                    break;
                                                                }
                                                                it3 = mapD0.get(Integer.valueOf(iIntValue)).iterator();
                                                                zI = true;
                                                                while (true) {
                                                                    if (it3.hasNext()) {
                                                                        aVar = aVar;
                                                                        str5 = str5;
                                                                        break;
                                                                    }
                                                                    next = it3.next();
                                                                    if (l().x(2)) {
                                                                        u3 u3Var7 = l().n;
                                                                        Integer numValueOf7 = Integer.valueOf(iIntValue);
                                                                        if (next.s()) {
                                                                            numValueOf2 = Integer.valueOf(next.t());
                                                                        } else {
                                                                            numValueOf2 = null;
                                                                        }
                                                                        u3Var7.d("Evaluating filter. audience, filter, property", numValueOf7, numValueOf2, e().y(next.u()));
                                                                        l().n.b("Filter definition", h().y(next));
                                                                    } else {
                                                                        aVar = aVar;
                                                                    }
                                                                    if (next.s()) {
                                                                    }
                                                                    u3 u3Var8 = l().i;
                                                                    Object objS4 = s3.s(this.f9416d);
                                                                    if (next.s()) {
                                                                        numValueOf = Integer.valueOf(next.t());
                                                                    } else {
                                                                        numValueOf = null;
                                                                    }
                                                                    u3Var8.c("Invalid property filter ID. appId, id", objS4, String.valueOf(numValueOf));
                                                                    zI = false;
                                                                    break;
                                                                    if (!zI) {
                                                                        this.f9417e.add(Integer.valueOf(iIntValue));
                                                                    }
                                                                    aVar = aVar;
                                                                    str5 = str5;
                                                                    s(iIntValue).b(laVar);
                                                                    aVar = aVar;
                                                                    str5 = str5;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    arrayList = new ArrayList();
                                                    Set<Integer> setKeySet4 = this.f.keySet();
                                                    setKeySet4.removeAll(this.f9417e);
                                                    it = setKeySet4.iterator();
                                                    while (it.hasNext()) {
                                                        int iIntValue8 = it.next().intValue();
                                                        c.d.b.a.e.d.y0 y0VarA4 = this.f.get(Integer.valueOf(iIntValue8)).a(iIntValue8);
                                                        arrayList.add(y0VarA4);
                                                        gVarQ2 = q();
                                                        str6 = this.f9416d;
                                                        c.d.b.a.e.d.g1 g1VarX4 = y0VarA4.x();
                                                        gVarQ2.i();
                                                        gVarQ2.b();
                                                        b.v.c.f(str6);
                                                        Objects.requireNonNull(g1VarX4, "null reference");
                                                        byte[] bArrG4 = g1VarX4.g();
                                                        contentValues = new ContentValues();
                                                        contentValues.put("app_id", str6);
                                                        contentValues.put(str4, Integer.valueOf(iIntValue8));
                                                        contentValues.put("current_results", bArrG4);
                                                        if (gVarQ2.t().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                            gVarQ2.l().f.b("Failed to insert filter results (got -1). appId", s3.s(str6));
                                                        }
                                                    }
                                                    return arrayList;
                                                }
                                            }
                                        } else {
                                            aVar8 = Collections.emptyMap();
                                        }
                                    } catch (SQLiteException e12) {
                                        e = e12;
                                    }
                                } catch (SQLiteException e13) {
                                    e = e13;
                                    cursorRawQuery = null;
                                    gVarQ6.l().f.c("Database error querying scoped filters. appId", s3.s(str11), e);
                                    if (c.d.b.a.e.d.n9.a() || !gVarQ6.f9757a.g.t(str11, r.F0)) {
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        r0 = 0;
                                    } else {
                                        aVar8 = Collections.emptyMap();
                                        if (cursorRawQuery != null) {
                                            r0 = aVar8;
                                            cursorRawQuery.close();
                                            r0 = aVar8;
                                        }
                                    }
                                    r0 = aVar8;
                                    it10 = map2.keySet().iterator();
                                    while (it10.hasNext()) {
                                        iIntValue4 = ((Integer) it10.next()).intValue();
                                        g1Var2 = (c.d.b.a.e.d.g1) map2.get(Integer.valueOf(iIntValue4));
                                        list4 = (List) r0.get(Integer.valueOf(iIntValue4));
                                        if (list4 != null) {
                                        }
                                        it10 = it10;
                                        aVar7.put(Integer.valueOf(iIntValue4), g1Var2);
                                        it10 = it10;
                                        r0 = r0;
                                    }
                                    map3 = aVar7;
                                    it9 = hashSet.iterator();
                                    map4 = map;
                                    while (it9.hasNext()) {
                                        iIntValue3 = ((Integer) it9.next()).intValue();
                                        g1Var = (c.d.b.a.e.d.g1) map3.get(Integer.valueOf(iIntValue3));
                                        bitSet = new BitSet();
                                        bitSet2 = new BitSet();
                                        aVar4 = new b.f.a();
                                        if (g1Var != null) {
                                            while (r2.hasNext()) {
                                                if (z0Var.t()) {
                                                    Integer numValueOf8 = Integer.valueOf(z0Var.u());
                                                    if (z0Var.v()) {
                                                        lValueOf = Long.valueOf(z0Var.w());
                                                    } else {
                                                        lValueOf = null;
                                                    }
                                                    aVar4.put(numValueOf8, lValueOf);
                                                }
                                            }
                                        }
                                        b.f.a aVar10 = new b.f.a();
                                        if (g1Var != null) {
                                            while (r2.hasNext()) {
                                                if (!h1Var.u()) {
                                                }
                                                map3 = map3;
                                            }
                                        }
                                        Map map6 = map3;
                                        if (g1Var != null) {
                                            while (i3 < (g1Var.w() << 6)) {
                                                if (s9.Q(g1Var.s(), i3)) {
                                                    l().n.c("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue3), Integer.valueOf(i3));
                                                    bitSet2.set(i3);
                                                    if (s9.Q(g1Var.B(), i3)) {
                                                        bitSet.set(i3);
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                } else {
                                                    z2 = false;
                                                }
                                                if (!z2) {
                                                    aVar4.remove(Integer.valueOf(i3));
                                                }
                                            }
                                        }
                                        c.d.b.a.e.d.g1 g1Var4 = (c.d.b.a.e.d.g1) map2.get(Integer.valueOf(iIntValue3));
                                        if (!z4) {
                                        }
                                        this.f.put(Integer.valueOf(iIntValue3), new ha(this, this.f9416d, g1Var4, bitSet, bitSet2, aVar4, aVar10, null));
                                        str9 = str9;
                                        map4 = map4;
                                        map3 = map6;
                                    }
                                    str4 = str9;
                                    str5 = "Skipping failed audience ID";
                                    if (!list.isEmpty()) {
                                        gaVar = new ga(this, null);
                                        aVar2 = new b.f.a();
                                        it4 = list.iterator();
                                        while (it4.hasNext()) {
                                            next2 = it4.next();
                                            a1VarA = gaVar.a(this.f9416d, next2);
                                            if (a1VarA != null) {
                                                gVarQ3 = q();
                                                str7 = this.f9416d;
                                                strC = a1VarA.C();
                                                lVarZ = gVarQ3.z(str7, next2.C());
                                                if (lVarZ == null) {
                                                    gVarQ3.l().i.c("Event aggregate wasn't created during raw event logging. appId, event", s3.s(str7), gVarQ3.e().u(strC));
                                                    lVar = new l(str7, next2.C(), 1L, 1L, 1L, next2.E(), 0L, null, null, null, null);
                                                } else {
                                                    lVar = new l(lVarZ.f9544a, lVarZ.f9545b, lVarZ.f9546c + 1, lVarZ.f9547d + 1, lVarZ.f9548e + 1, lVarZ.f, lVarZ.g, lVarZ.h, lVarZ.i, lVarZ.j, lVarZ.k);
                                                }
                                                q().H(lVar);
                                                j = lVar.f9546c;
                                                strC2 = a1VarA.C();
                                                mapC0 = (Map) aVar2.get(strC2);
                                                if (mapC0 == null) {
                                                    mapC0 = q().c0(this.f9416d, strC2);
                                                    if (c.d.b.a.e.d.n9.a()) {
                                                        gaVar2 = gaVar;
                                                        if (!this.f9757a.g.t(this.f9416d, r.F0)) {
                                                        }
                                                        aVar2.put(strC2, mapC0);
                                                    } else {
                                                        gaVar2 = gaVar;
                                                    }
                                                    if (mapC0 == null) {
                                                        mapC0 = new b.f.a();
                                                    }
                                                    aVar2.put(strC2, mapC0);
                                                } else {
                                                    gaVar2 = gaVar;
                                                }
                                                it5 = mapC0.keySet().iterator();
                                                while (it5.hasNext()) {
                                                    iIntValue2 = it5.next().intValue();
                                                    if (this.f9417e.contains(Integer.valueOf(iIntValue2))) {
                                                        l().n.b("Skipping failed audience ID", Integer.valueOf(iIntValue2));
                                                    } else {
                                                        it6 = mapC0.get(Integer.valueOf(iIntValue2)).iterator();
                                                        zI2 = true;
                                                        while (true) {
                                                            if (it6.hasNext()) {
                                                                it7 = it5;
                                                                aVar3 = aVar2;
                                                                it8 = it4;
                                                                break;
                                                            }
                                                            c.d.b.a.e.d.l0 next7 = it6.next();
                                                            it7 = it5;
                                                            aVar3 = aVar2;
                                                            jaVar = new ja(this, this.f9416d, iIntValue2, next7);
                                                            it8 = it4;
                                                            zI2 = jaVar.i(this.g, this.h, a1VarA, j, lVar, u(iIntValue2, next7.v()));
                                                            if (zI2) {
                                                                this.f9417e.add(Integer.valueOf(iIntValue2));
                                                                break;
                                                            }
                                                            s(iIntValue2).b(jaVar);
                                                            it5 = it7;
                                                            aVar2 = aVar3;
                                                            it4 = it8;
                                                        }
                                                        if (!zI2) {
                                                            this.f9417e.add(Integer.valueOf(iIntValue2));
                                                        }
                                                        it5 = it7;
                                                        aVar2 = aVar3;
                                                        it4 = it8;
                                                    }
                                                }
                                                gaVar = gaVar2;
                                            }
                                        }
                                    }
                                    if (!list2.isEmpty()) {
                                        aVar = new b.f.a();
                                        while (r2.hasNext()) {
                                            strA = i1Var.A();
                                            mapD0 = (Map) aVar.get(strA);
                                            if (mapD0 == null) {
                                                mapD0 = q().d0(this.f9416d, strA);
                                                if (c.d.b.a.e.d.n9.a()) {
                                                }
                                                aVar.put(strA, mapD0);
                                            }
                                            it2 = mapD0.keySet().iterator();
                                            while (it2.hasNext()) {
                                                iIntValue = it2.next().intValue();
                                                if (this.f9417e.contains(Integer.valueOf(iIntValue))) {
                                                    l().n.b(str5, Integer.valueOf(iIntValue));
                                                    break;
                                                    break;
                                                }
                                                it3 = mapD0.get(Integer.valueOf(iIntValue)).iterator();
                                                zI = true;
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        aVar = aVar;
                                                        str5 = str5;
                                                        break;
                                                    }
                                                    next = it3.next();
                                                    if (l().x(2)) {
                                                        u3 u3Var9 = l().n;
                                                        Integer numValueOf9 = Integer.valueOf(iIntValue);
                                                        if (next.s()) {
                                                            numValueOf2 = Integer.valueOf(next.t());
                                                        } else {
                                                            numValueOf2 = null;
                                                        }
                                                        u3Var9.d("Evaluating filter. audience, filter, property", numValueOf9, numValueOf2, e().y(next.u()));
                                                        l().n.b("Filter definition", h().y(next));
                                                    } else {
                                                        aVar = aVar;
                                                    }
                                                    if (next.s()) {
                                                    }
                                                    u3 u3Var10 = l().i;
                                                    Object objS5 = s3.s(this.f9416d);
                                                    if (next.s()) {
                                                        numValueOf = Integer.valueOf(next.t());
                                                    } else {
                                                        numValueOf = null;
                                                    }
                                                    u3Var10.c("Invalid property filter ID. appId, id", objS5, String.valueOf(numValueOf));
                                                    zI = false;
                                                    break;
                                                    if (!zI) {
                                                        this.f9417e.add(Integer.valueOf(iIntValue));
                                                    }
                                                    aVar = aVar;
                                                    str5 = str5;
                                                    s(iIntValue).b(laVar);
                                                    aVar = aVar;
                                                    str5 = str5;
                                                }
                                            }
                                        }
                                    }
                                    arrayList = new ArrayList();
                                    Set<Integer> setKeySet5 = this.f.keySet();
                                    setKeySet5.removeAll(this.f9417e);
                                    it = setKeySet5.iterator();
                                    while (it.hasNext()) {
                                        int iIntValue9 = it.next().intValue();
                                        c.d.b.a.e.d.y0 y0VarA5 = this.f.get(Integer.valueOf(iIntValue9)).a(iIntValue9);
                                        arrayList.add(y0VarA5);
                                        gVarQ2 = q();
                                        str6 = this.f9416d;
                                        c.d.b.a.e.d.g1 g1VarX5 = y0VarA5.x();
                                        gVarQ2.i();
                                        gVarQ2.b();
                                        b.v.c.f(str6);
                                        Objects.requireNonNull(g1VarX5, "null reference");
                                        byte[] bArrG5 = g1VarX5.g();
                                        contentValues = new ContentValues();
                                        contentValues.put("app_id", str6);
                                        contentValues.put(str4, Integer.valueOf(iIntValue9));
                                        contentValues.put("current_results", bArrG5);
                                        if (gVarQ2.t().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                            gVarQ2.l().f.b("Failed to insert filter results (got -1). appId", s3.s(str6));
                                        }
                                    }
                                    return arrayList;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                r8 = 0;
                                if (r8 != 0) {
                                    r8.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e14) {
                            e = e14;
                        }
                        r0 = aVar8;
                        cursorRawQuery.close();
                        r0 = aVar8;
                        r0 = aVar8;
                        it10 = map2.keySet().iterator();
                        while (it10.hasNext()) {
                            iIntValue4 = ((Integer) it10.next()).intValue();
                            g1Var2 = (c.d.b.a.e.d.g1) map2.get(Integer.valueOf(iIntValue4));
                            list4 = (List) r0.get(Integer.valueOf(iIntValue4));
                            if (list4 != null || list4.isEmpty()) {
                                it10 = it10;
                                aVar7.put(Integer.valueOf(iIntValue4), g1Var2);
                                it10 = it10;
                                r0 = r0;
                            } else {
                                List<Long> listC = h().C(g1Var2.B(), list4);
                                if (!listC.isEmpty()) {
                                    c.d.b.a.e.d.g1.a aVarQ = g1Var2.q();
                                    if (aVarQ.f9197d) {
                                        aVarQ.h();
                                        aVarQ.f9197d = false;
                                    }
                                    c.d.b.a.e.d.g1.y((c.d.b.a.e.d.g1) aVarQ.f9196c);
                                    if (aVarQ.f9197d) {
                                        aVarQ.h();
                                        aVarQ.f9197d = false;
                                    }
                                    c.d.b.a.e.d.g1.A((c.d.b.a.e.d.g1) aVarQ.f9196c, listC);
                                    List<Long> listC2 = h().C(g1Var2.s(), list4);
                                    if (aVarQ.f9197d) {
                                        aVarQ.h();
                                        aVarQ.f9197d = false;
                                    }
                                    c.d.b.a.e.d.g1.t((c.d.b.a.e.d.g1) aVarQ.f9196c);
                                    if (aVarQ.f9197d) {
                                        aVarQ.h();
                                        aVarQ.f9197d = false;
                                    }
                                    c.d.b.a.e.d.g1.v((c.d.b.a.e.d.g1) aVarQ.f9196c, listC2);
                                    for (int i9 = 0; i9 < g1Var2.G(); i9++) {
                                        if (list4.contains(Integer.valueOf(g1Var2.r(i9).u()))) {
                                            if (aVarQ.f9197d) {
                                                aVarQ.h();
                                                aVarQ.f9197d = false;
                                            }
                                            c.d.b.a.e.d.g1.u((c.d.b.a.e.d.g1) aVarQ.f9196c, i9);
                                        }
                                    }
                                    for (int i10 = 0; i10 < g1Var2.I(); i10++) {
                                        if (list4.contains(Integer.valueOf(g1Var2.x(i10).v()))) {
                                            if (aVarQ.f9197d) {
                                                aVarQ.h();
                                                aVarQ.f9197d = false;
                                            }
                                            c.d.b.a.e.d.g1.z((c.d.b.a.e.d.g1) aVarQ.f9196c, i10);
                                        }
                                    }
                                    aVar7.put(Integer.valueOf(iIntValue4), (c.d.b.a.e.d.g1) ((c.d.b.a.e.d.u4) aVarQ.j()));
                                    it10 = it10;
                                    r0 = r0;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r8 = sQLiteDatabaseT2;
                    }
                }
                map3 = aVar7;
            } else {
                str9 = "audience_id";
                map3 = map2;
            }
            it9 = hashSet.iterator();
            map4 = map;
            while (it9.hasNext()) {
                iIntValue3 = ((Integer) it9.next()).intValue();
                g1Var = (c.d.b.a.e.d.g1) map3.get(Integer.valueOf(iIntValue3));
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                aVar4 = new b.f.a();
                if (g1Var != null && g1Var.G() != 0) {
                    while (r2.hasNext()) {
                        if (z0Var.t()) {
                            Integer numValueOf10 = Integer.valueOf(z0Var.u());
                            if (z0Var.v()) {
                                lValueOf = Long.valueOf(z0Var.w());
                            } else {
                                lValueOf = null;
                            }
                            aVar4.put(numValueOf10, lValueOf);
                        }
                    }
                }
                b.f.a aVar11 = new b.f.a();
                if (g1Var != null && g1Var.I() != 0) {
                    for (c.d.b.a.e.d.h1 h1Var : g1Var.H()) {
                        if (!h1Var.u() && h1Var.x() > 0) {
                            aVar11.put(Integer.valueOf(h1Var.v()), Long.valueOf(h1Var.r(h1Var.x() - 1)));
                        }
                        map3 = map3;
                    }
                }
                Map map7 = map3;
                if (g1Var != null) {
                    while (i3 < (g1Var.w() << 6)) {
                        if (s9.Q(g1Var.s(), i3)) {
                            l().n.c("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue3), Integer.valueOf(i3));
                            bitSet2.set(i3);
                            if (s9.Q(g1Var.B(), i3)) {
                                bitSet.set(i3);
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            aVar4.remove(Integer.valueOf(i3));
                        }
                    }
                }
                c.d.b.a.e.d.g1 g1Var5 = (c.d.b.a.e.d.g1) map2.get(Integer.valueOf(iIntValue3));
                if (!z4 && z3 && (list3 = (List) map4.get(Integer.valueOf(iIntValue3))) != null && this.h != null && this.g != null) {
                    for (c.d.b.a.e.d.l0 l0Var2 : list3) {
                        int iV = l0Var2.v();
                        long jLongValue = this.h.longValue() / 1000;
                        if (l0Var2.C()) {
                            jLongValue = this.g.longValue() / 1000;
                        }
                        if (aVar4.containsKey(Integer.valueOf(iV))) {
                            aVar4.put(Integer.valueOf(iV), Long.valueOf(jLongValue));
                        }
                        if (aVar11.containsKey(Integer.valueOf(iV))) {
                            aVar11.put(Integer.valueOf(iV), Long.valueOf(jLongValue));
                        }
                    }
                }
                this.f.put(Integer.valueOf(iIntValue3), new ha(this, this.f9416d, g1Var5, bitSet, bitSet2, aVar4, aVar11, null));
                str9 = str9;
                map4 = map4;
                map3 = map7;
            }
            str4 = str9;
        }
        str5 = "Skipping failed audience ID";
        if (!list.isEmpty()) {
            gaVar = new ga(this, null);
            aVar2 = new b.f.a();
            it4 = list.iterator();
            while (it4.hasNext()) {
                next2 = it4.next();
                a1VarA = gaVar.a(this.f9416d, next2);
                if (a1VarA != null) {
                    gVarQ3 = q();
                    str7 = this.f9416d;
                    strC = a1VarA.C();
                    lVarZ = gVarQ3.z(str7, next2.C());
                    if (lVarZ == null) {
                        gVarQ3.l().i.c("Event aggregate wasn't created during raw event logging. appId, event", s3.s(str7), gVarQ3.e().u(strC));
                        lVar = new l(str7, next2.C(), 1L, 1L, 1L, next2.E(), 0L, null, null, null, null);
                    } else {
                        lVar = new l(lVarZ.f9544a, lVarZ.f9545b, lVarZ.f9546c + 1, lVarZ.f9547d + 1, lVarZ.f9548e + 1, lVarZ.f, lVarZ.g, lVarZ.h, lVarZ.i, lVarZ.j, lVarZ.k);
                    }
                    q().H(lVar);
                    j = lVar.f9546c;
                    strC2 = a1VarA.C();
                    mapC0 = (Map) aVar2.get(strC2);
                    if (mapC0 == null) {
                        mapC0 = q().c0(this.f9416d, strC2);
                        if (c.d.b.a.e.d.n9.a()) {
                            gaVar2 = gaVar;
                            if (!this.f9757a.g.t(this.f9416d, r.F0)) {
                            }
                            aVar2.put(strC2, mapC0);
                        } else {
                            gaVar2 = gaVar;
                        }
                        if (mapC0 == null) {
                            mapC0 = new b.f.a();
                        }
                        aVar2.put(strC2, mapC0);
                    } else {
                        gaVar2 = gaVar;
                    }
                    it5 = mapC0.keySet().iterator();
                    while (it5.hasNext()) {
                        iIntValue2 = it5.next().intValue();
                        if (this.f9417e.contains(Integer.valueOf(iIntValue2))) {
                            l().n.b("Skipping failed audience ID", Integer.valueOf(iIntValue2));
                        } else {
                            it6 = mapC0.get(Integer.valueOf(iIntValue2)).iterator();
                            zI2 = true;
                            while (true) {
                                if (it6.hasNext()) {
                                    it7 = it5;
                                    aVar3 = aVar2;
                                    it8 = it4;
                                    break;
                                }
                                c.d.b.a.e.d.l0 next8 = it6.next();
                                it7 = it5;
                                aVar3 = aVar2;
                                jaVar = new ja(this, this.f9416d, iIntValue2, next8);
                                it8 = it4;
                                zI2 = jaVar.i(this.g, this.h, a1VarA, j, lVar, u(iIntValue2, next8.v()));
                                if (zI2) {
                                    this.f9417e.add(Integer.valueOf(iIntValue2));
                                    break;
                                }
                                s(iIntValue2).b(jaVar);
                                it5 = it7;
                                aVar2 = aVar3;
                                it4 = it8;
                            }
                            if (!zI2) {
                                this.f9417e.add(Integer.valueOf(iIntValue2));
                            }
                            it5 = it7;
                            aVar2 = aVar3;
                            it4 = it8;
                        }
                    }
                    gaVar = gaVar2;
                }
            }
        }
        if (!list2.isEmpty()) {
            aVar = new b.f.a();
            for (c.d.b.a.e.d.i1 i1Var : list2) {
                strA = i1Var.A();
                mapD0 = (Map) aVar.get(strA);
                if (mapD0 == null) {
                    mapD0 = q().d0(this.f9416d, strA);
                    if ((c.d.b.a.e.d.n9.a() || !this.f9757a.g.t(this.f9416d, r.F0)) && mapD0 == null) {
                    }
                    aVar.put(strA, mapD0);
                }
                it2 = mapD0.keySet().iterator();
                while (it2.hasNext()) {
                    iIntValue = it2.next().intValue();
                    if (this.f9417e.contains(Integer.valueOf(iIntValue))) {
                        l().n.b(str5, Integer.valueOf(iIntValue));
                        break;
                        break;
                    }
                    it3 = mapD0.get(Integer.valueOf(iIntValue)).iterator();
                    zI = true;
                    while (true) {
                        if (it3.hasNext()) {
                            aVar = aVar;
                            str5 = str5;
                            break;
                        }
                        next = it3.next();
                        if (l().x(2)) {
                            u3 u3Var11 = l().n;
                            Integer numValueOf11 = Integer.valueOf(iIntValue);
                            if (next.s()) {
                                numValueOf2 = Integer.valueOf(next.t());
                            } else {
                                numValueOf2 = null;
                            }
                            u3Var11.d("Evaluating filter. audience, filter, property", numValueOf11, numValueOf2, e().y(next.u()));
                            l().n.b("Filter definition", h().y(next));
                        } else {
                            aVar = aVar;
                        }
                        if (next.s() || next.t() > 256) {
                            u3 u3Var12 = l().i;
                            Object objS6 = s3.s(this.f9416d);
                            if (next.s()) {
                                numValueOf = Integer.valueOf(next.t());
                            } else {
                                numValueOf = null;
                            }
                            u3Var12.c("Invalid property filter ID. appId, id", objS6, String.valueOf(numValueOf));
                            zI = false;
                            break;
                        }
                        laVar = new la(this, this.f9416d, iIntValue, next);
                        zI = laVar.i(this.g, this.h, i1Var, u(iIntValue, next.t()));
                        if (!zI) {
                            this.f9417e.add(Integer.valueOf(iIntValue));
                            break;
                        }
                        s(iIntValue).b(laVar);
                        aVar = aVar;
                        str5 = str5;
                    }
                    if (!zI) {
                        this.f9417e.add(Integer.valueOf(iIntValue));
                    }
                    aVar = aVar;
                    str5 = str5;
                }
            }
        }
        arrayList = new ArrayList();
        Set<Integer> setKeySet6 = this.f.keySet();
        setKeySet6.removeAll(this.f9417e);
        it = setKeySet6.iterator();
        while (it.hasNext()) {
            int iIntValue10 = it.next().intValue();
            c.d.b.a.e.d.y0 y0VarA6 = this.f.get(Integer.valueOf(iIntValue10)).a(iIntValue10);
            arrayList.add(y0VarA6);
            gVarQ2 = q();
            str6 = this.f9416d;
            c.d.b.a.e.d.g1 g1VarX6 = y0VarA6.x();
            gVarQ2.i();
            gVarQ2.b();
            b.v.c.f(str6);
            Objects.requireNonNull(g1VarX6, "null reference");
            byte[] bArrG6 = g1VarX6.g();
            contentValues = new ContentValues();
            contentValues.put("app_id", str6);
            contentValues.put(str4, Integer.valueOf(iIntValue10));
            contentValues.put("current_results", bArrG6);
            if (gVarQ2.t().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                gVarQ2.l().f.b("Failed to insert filter results (got -1). appId", s3.s(str6));
            }
        }
        return arrayList;
    }

    public final boolean u(int i, int i2) {
        if (this.f.get(Integer.valueOf(i)) == null) {
            return false;
        }
        return this.f.get(Integer.valueOf(i)).f9467d.get(i2);
    }
}
