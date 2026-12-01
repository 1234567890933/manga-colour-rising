package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class zd2 extends Exception {
    public zd2(int i, int i2, int i3) {
        StringBuilder sb = new StringBuilder(78);
        sb.append("Unhandled format: ");
        sb.append(i);
        sb.append(" Hz, ");
        sb.append(i2);
        sb.append(" channels in encoding ");
        sb.append(i3);
        super(sb.toString());
    }
}
