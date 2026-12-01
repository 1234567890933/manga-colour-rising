package b.s;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class g extends b.u.a.c.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.s.a f2045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f2046c;

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2047a;

        public a(int i) {
            this.f2047a = i;
        }

        public abstract void a(b.u.a.b bVar);

        public abstract b b(b.u.a.b bVar);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f2048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2049b;

        public b(boolean z, String str) {
            this.f2048a = z;
            this.f2049b = str;
        }
    }

    public g(b.s.a aVar, a aVar2, String str, String str2) {
        super(aVar2.f2047a);
        this.f2045b = aVar;
        this.f2046c = aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[LOOP:5: B:22:0x0044->B:100:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX WARN: Code duplicated, block: B:18:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:63:0x010c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[LOOP:4: B:11:0x001e->B:95:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0072 A[SYNTHETIC] */
    @Override // b.u.a.c.a
    public void b(b.u.a.b bVar, int i, int i2) {
        List listEmptyList;
        TreeMap<Integer, b.s.k.a> treeMap;
        Set<Integer> setKeySet;
        Iterator<Integer> it;
        boolean z;
        int iIntValue;
        b.s.a aVar = this.f2045b;
        boolean z2 = true;
        if (aVar != null) {
            f.d dVar = aVar.f2012d;
            Objects.requireNonNull(dVar);
            if (i == i2) {
                listEmptyList = Collections.emptyList();
            } else {
                boolean z3 = i2 > i;
                ArrayList arrayList = new ArrayList();
                int i3 = i;
                while (true) {
                    if (z3) {
                        if (i3 < i2) {
                            treeMap = dVar.f2044a.get(Integer.valueOf(i3));
                            if (treeMap != null) {
                                if (z3) {
                                    setKeySet = treeMap.descendingKeySet();
                                } else {
                                    setKeySet = treeMap.keySet();
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z = false;
                                        break;
                                    }
                                    iIntValue = it.next().intValue();
                                    if (z3 ? !(iIntValue < i2 || iIntValue >= i3) : !(iIntValue > i2 || iIntValue <= i3)) {
                                        arrayList.add(treeMap.get(Integer.valueOf(iIntValue)));
                                        z = true;
                                        i3 = iIntValue;
                                        break;
                                    }
                                }
                                if (!z) {
                                }
                            }
                            listEmptyList = null;
                        } else {
                            listEmptyList = arrayList;
                        }
                    } else if (i3 > i2) {
                        treeMap = dVar.f2044a.get(Integer.valueOf(i3));
                        if (treeMap != null) {
                            if (z3) {
                                setKeySet = treeMap.descendingKeySet();
                            } else {
                                setKeySet = treeMap.keySet();
                            }
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z = false;
                                    break;
                                    break;
                                }
                                iIntValue = it.next().intValue();
                                if (z3 ? !(iIntValue < i2 || iIntValue >= i3) : !(iIntValue > i2 || iIntValue <= i3)) {
                                    arrayList.add(treeMap.get(Integer.valueOf(iIntValue)));
                                    z = true;
                                    i3 = iIntValue;
                                    break;
                                    break;
                                }
                            }
                            if (!z) {
                            }
                        }
                        listEmptyList = null;
                    } else {
                        listEmptyList = arrayList;
                    }
                }
            }
            if (listEmptyList != null) {
                Objects.requireNonNull((WorkDatabase_Impl.a) this.f2046c);
                ArrayList<String> arrayList2 = new ArrayList();
                b.u.a.f.a aVar2 = (b.u.a.f.a) bVar;
                Cursor cursorC = aVar2.c(new b.u.a.a("SELECT name FROM sqlite_master WHERE type = 'trigger'"));
                while (cursorC.moveToNext()) {
                    try {
                        arrayList2.add(cursorC.getString(0));
                    } catch (Throwable th) {
                        cursorC.close();
                        throw th;
                    }
                }
                cursorC.close();
                for (String str : arrayList2) {
                    if (str.startsWith("room_fts_content_sync_")) {
                        aVar2.f2103b.execSQL(c.a.a.a.a.d("DROP TRIGGER IF EXISTS ", str));
                    }
                }
                Iterator it2 = listEmptyList.iterator();
                while (it2.hasNext()) {
                    ((b.s.k.a) it2.next()).a(bVar);
                }
                b bVarB = this.f2046c.b(bVar);
                if (!bVarB.f2048a) {
                    StringBuilder sbJ = c.a.a.a.a.j("Migration didn't properly handle: ");
                    sbJ.append(bVarB.f2049b);
                    throw new IllegalStateException(sbJ.toString());
                }
                Objects.requireNonNull((WorkDatabase_Impl.a) this.f2046c);
                c(bVar);
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (z2) {
            return;
        }
        b.s.a aVar3 = this.f2045b;
        if (aVar3 == null || aVar3.a(i, i2)) {
            throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        WorkDatabase_Impl.a aVar4 = (WorkDatabase_Impl.a) this.f2046c;
        Objects.requireNonNull(aVar4);
        b.u.a.f.a aVar5 = (b.u.a.f.a) bVar;
        aVar5.f2103b.execSQL("DROP TABLE IF EXISTS `Dependency`");
        aVar5.f2103b.execSQL("DROP TABLE IF EXISTS `WorkSpec`");
        aVar5.f2103b.execSQL("DROP TABLE IF EXISTS `WorkTag`");
        aVar5.f2103b.execSQL("DROP TABLE IF EXISTS `SystemIdInfo`");
        aVar5.f2103b.execSQL("DROP TABLE IF EXISTS `WorkName`");
        aVar5.f2103b.execSQL("DROP TABLE IF EXISTS `WorkProgress`");
        aVar5.f2103b.execSQL("DROP TABLE IF EXISTS `Preference`");
        WorkDatabase_Impl workDatabase_Impl = WorkDatabase_Impl.this;
        int i4 = WorkDatabase_Impl.s;
        List<f.b> list = workDatabase_Impl.g;
        if (list != null) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                Objects.requireNonNull(WorkDatabase_Impl.this.g.get(i5));
            }
        }
        this.f2046c.a(bVar);
    }

    public final void c(b.u.a.b bVar) {
        b.u.a.f.a aVar = (b.u.a.f.a) bVar;
        aVar.f2103b.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        aVar.f2103b.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
    }
}
