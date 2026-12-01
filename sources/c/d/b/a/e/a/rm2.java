package c.d.b.a.e.a;

import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class rm2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final im2 f7129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7131c;

    public rm2(int i, int i2, int i3) {
        this.f7130b = i;
        i2 = (i2 > 64 || i2 < 0) ? 64 : i2;
        if (i3 <= 0) {
            this.f7131c = 1;
        } else {
            this.f7131c = i3;
        }
        this.f7129a = new pm2(i2);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    public final String a(ArrayList<String> arrayList, ArrayList<hm2> arrayList2) {
        Collections.sort(arrayList2, new qm2());
        HashSet hashSet = new HashSet();
        loop0: for (int i = 0; i < arrayList2.size(); i++) {
            String[] strArrSplit = Normalizer.normalize(arrayList.get(arrayList2.get(i).f5042e), Normalizer.Form.NFKC).toLowerCase(Locale.US).split("\n");
            if (strArrSplit.length != 0) {
                for (String str : strArrSplit) {
                    if (str.indexOf("'") != -1) {
                        StringBuilder sb = new StringBuilder(str);
                        int i2 = 1;
                        boolean z = false;
                        while (true) {
                            int i3 = i2 + 2;
                            if (i3 > sb.length()) {
                                break;
                            }
                            if (sb.charAt(i2) == '\'') {
                                if (sb.charAt(i2 - 1) != ' ') {
                                    int i4 = i2 + 1;
                                    if ((sb.charAt(i4) == 's' || sb.charAt(i4) == 'S') && (i3 == sb.length() || sb.charAt(i3) == ' ')) {
                                        sb.insert(i2, ' ');
                                        i2 = i3;
                                    } else {
                                        sb.setCharAt(i2, ' ');
                                    }
                                } else {
                                    sb.setCharAt(i2, ' ');
                                }
                                z = true;
                            }
                            i2++;
                        }
                        String string = z ? sb.toString() : null;
                        if (string != null) {
                            str = string;
                        }
                    }
                    String[] strArrE0 = wh1.E0(str, true);
                    if (strArrE0.length >= this.f7131c) {
                        for (int i5 = 0; i5 < strArrE0.length; i5++) {
                            String strConcat = "";
                            for (int i6 = 0; i6 < this.f7131c; i6++) {
                                int i7 = i5 + i6;
                                if (i7 >= strArrE0.length) {
                                    break;
                                }
                                if (i6 > 0) {
                                    strConcat = String.valueOf(strConcat).concat(" ");
                                }
                                String strValueOf = String.valueOf(strConcat);
                                String strValueOf2 = String.valueOf(strArrE0[i7]);
                                strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
                            }
                            hashSet.add(strConcat);
                            if (hashSet.size() >= this.f7130b) {
                                break loop0;
                            }
                        }
                        if (hashSet.size() >= this.f7130b) {
                            break loop0;
                        }
                    }
                }
            }
        }
        km2 km2Var = new km2();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                km2Var.f5677b.write(this.f7129a.a((String) it.next()));
            } catch (IOException e2) {
                b.v.c.p1("Error while writing hash to byteStream", e2);
            }
        }
        return km2Var.toString();
    }
}
