package c.d.e.a0.z;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static final c.d.e.x<String> A;
    public static final c.d.e.x<BigDecimal> B;
    public static final c.d.e.x<BigInteger> C;
    public static final c.d.e.y D;
    public static final c.d.e.x<StringBuilder> E;
    public static final c.d.e.y F;
    public static final c.d.e.x<StringBuffer> G;
    public static final c.d.e.y H;
    public static final c.d.e.x<URL> I;
    public static final c.d.e.y J;
    public static final c.d.e.x<URI> K;
    public static final c.d.e.y L;
    public static final c.d.e.x<InetAddress> M;
    public static final c.d.e.y N;
    public static final c.d.e.x<UUID> O;
    public static final c.d.e.y P;
    public static final c.d.e.x<Currency> Q;
    public static final c.d.e.y R;
    public static final c.d.e.y S;
    public static final c.d.e.x<Calendar> T;
    public static final c.d.e.y U;
    public static final c.d.e.x<Locale> V;
    public static final c.d.e.y W;
    public static final c.d.e.x<c.d.e.n> X;
    public static final c.d.e.y Y;
    public static final c.d.e.y Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c.d.e.x<Class> f10573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c.d.e.y f10574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c.d.e.x<BitSet> f10575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c.d.e.y f10576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c.d.e.x<Boolean> f10577e;
    public static final c.d.e.x<Boolean> f;
    public static final c.d.e.y g;
    public static final c.d.e.x<Number> h;
    public static final c.d.e.y i;
    public static final c.d.e.x<Number> j;
    public static final c.d.e.y k;
    public static final c.d.e.x<Number> l;
    public static final c.d.e.y m;
    public static final c.d.e.x<AtomicInteger> n;
    public static final c.d.e.y o;
    public static final c.d.e.x<AtomicBoolean> p;
    public static final c.d.e.y q;
    public static final c.d.e.x<AtomicIntegerArray> r;
    public static final c.d.e.y s;
    public static final c.d.e.x<Number> t;
    public static final c.d.e.x<Number> u;
    public static final c.d.e.x<Number> v;
    public static final c.d.e.x<Number> w;
    public static final c.d.e.y x;
    public static final c.d.e.x<Character> y;
    public static final c.d.e.y z;

    public class a extends c.d.e.x<AtomicIntegerArray> {
        @Override // c.d.e.x
        public AtomicIntegerArray a(c.d.e.c0.a aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.k()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.p()));
                } catch (NumberFormatException e2) {
                    throw new c.d.e.v(e2);
                }
            }
            aVar.g();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            AtomicIntegerArray atomicIntegerArray2 = atomicIntegerArray;
            cVar.c();
            int length = atomicIntegerArray2.length();
            for (int i = 0; i < length; i++) {
                cVar.p(atomicIntegerArray2.get(i));
            }
            cVar.g();
        }
    }

    public class a0 extends c.d.e.x<Number> {
        @Override // c.d.e.x
        public Number a(c.d.e.c0.a aVar) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            try {
                return Short.valueOf((short) aVar.p());
            } catch (NumberFormatException e2) {
                throw new c.d.e.v(e2);
            }
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Number number) throws IOException {
            cVar.r(number);
        }
    }

    public class b extends c.d.e.x<Number> {
        @Override // c.d.e.x
        public Number a(c.d.e.c0.a aVar) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            try {
                return Long.valueOf(aVar.q());
            } catch (NumberFormatException e2) {
                throw new c.d.e.v(e2);
            }
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Number number) throws IOException {
            cVar.r(number);
        }
    }

    public class b0 extends c.d.e.x<Number> {
        @Override // c.d.e.x
        public Number a(c.d.e.c0.a aVar) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            try {
                return Integer.valueOf(aVar.p());
            } catch (NumberFormatException e2) {
                throw new c.d.e.v(e2);
            }
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Number number) throws IOException {
            cVar.r(number);
        }
    }

    public class c extends c.d.e.x<Number> {
        @Override // c.d.e.x
        public Number a(c.d.e.c0.a aVar) {
            if (aVar.x() != c.d.e.c0.b.NULL) {
                return Float.valueOf((float) aVar.o());
            }
            aVar.t();
            return null;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Number number) throws IOException {
            cVar.r(number);
        }
    }

    public class c0 extends c.d.e.x<AtomicInteger> {
        @Override // c.d.e.x
        public AtomicInteger a(c.d.e.c0.a aVar) {
            try {
                return new AtomicInteger(aVar.p());
            } catch (NumberFormatException e2) {
                throw new c.d.e.v(e2);
            }
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, AtomicInteger atomicInteger) throws IOException {
            cVar.p(atomicInteger.get());
        }
    }

    public class d extends c.d.e.x<Number> {
        @Override // c.d.e.x
        public Number a(c.d.e.c0.a aVar) {
            if (aVar.x() != c.d.e.c0.b.NULL) {
                return Double.valueOf(aVar.o());
            }
            aVar.t();
            return null;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Number number) throws IOException {
            cVar.r(number);
        }
    }

    public class d0 extends c.d.e.x<AtomicBoolean> {
        @Override // c.d.e.x
        public AtomicBoolean a(c.d.e.c0.a aVar) {
            return new AtomicBoolean(aVar.n());
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, AtomicBoolean atomicBoolean) throws IOException {
            cVar.t(atomicBoolean.get());
        }
    }

    public class e extends c.d.e.x<Number> {
        @Override // c.d.e.x
        public Number a(c.d.e.c0.a aVar) {
            c.d.e.c0.b bVarX = aVar.x();
            int iOrdinal = bVarX.ordinal();
            if (iOrdinal == 5 || iOrdinal == 6) {
                return new c.d.e.a0.r(aVar.v());
            }
            if (iOrdinal == 8) {
                aVar.t();
                return null;
            }
            throw new c.d.e.v("Expecting number, got: " + bVarX);
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Number number) throws IOException {
            cVar.r(number);
        }
    }

    public static final class e0<T extends Enum<T>> extends c.d.e.x<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<String, T> f10578a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<T, String> f10579b = new HashMap();

        public e0(Class<T> cls) {
            try {
                for (T t : cls.getEnumConstants()) {
                    String strName = t.name();
                    c.d.e.z.b bVar = (c.d.e.z.b) cls.getField(strName).getAnnotation(c.d.e.z.b.class);
                    if (bVar != null) {
                        strName = bVar.value();
                        for (String str : bVar.alternate()) {
                            this.f10578a.put(str, t);
                        }
                    }
                    this.f10578a.put(strName, t);
                    this.f10579b.put(t, strName);
                }
            } catch (NoSuchFieldException e2) {
                throw new AssertionError(e2);
            }
        }

        @Override // c.d.e.x
        public Object a(c.d.e.c0.a aVar) {
            if (aVar.x() != c.d.e.c0.b.NULL) {
                return this.f10578a.get(aVar.v());
            }
            aVar.t();
            return null;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Object obj) throws IOException {
            Enum r3 = (Enum) obj;
            cVar.s(r3 == null ? null : this.f10579b.get(r3));
        }
    }

    public class f extends c.d.e.x<Character> {
        @Override // c.d.e.x
        public Character a(c.d.e.c0.a aVar) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            String strV = aVar.v();
            if (strV.length() == 1) {
                return Character.valueOf(strV.charAt(0));
            }
            throw new c.d.e.v(c.a.a.a.a.d("Expecting character, got: ", strV));
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Character ch) throws IOException {
            Character ch2 = ch;
            cVar.s(ch2 == null ? null : String.valueOf(ch2));
        }
    }

    public class g extends c.d.e.x<String> {
        @Override // c.d.e.x
        public String a(c.d.e.c0.a aVar) {
            c.d.e.c0.b bVarX = aVar.x();
            if (bVarX != c.d.e.c0.b.NULL) {
                return bVarX == c.d.e.c0.b.BOOLEAN ? Boolean.toString(aVar.n()) : aVar.v();
            }
            aVar.t();
            return null;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, String str) throws IOException {
            cVar.s(str);
        }
    }

    public class h extends c.d.e.x<BigDecimal> {
        @Override // c.d.e.x
        public BigDecimal a(c.d.e.c0.a aVar) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            try {
                return new BigDecimal(aVar.v());
            } catch (NumberFormatException e2) {
                throw new c.d.e.v(e2);
            }
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, BigDecimal bigDecimal) throws IOException {
            cVar.r(bigDecimal);
        }
    }

    public class i extends c.d.e.x<BigInteger> {
        @Override // c.d.e.x
        public BigInteger a(c.d.e.c0.a aVar) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            try {
                return new BigInteger(aVar.v());
            } catch (NumberFormatException e2) {
                throw new c.d.e.v(e2);
            }
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, BigInteger bigInteger) throws IOException {
            cVar.r(bigInteger);
        }
    }

    public class j extends c.d.e.x<StringBuilder> {
        @Override // c.d.e.x
        public StringBuilder a(c.d.e.c0.a aVar) {
            if (aVar.x() != c.d.e.c0.b.NULL) {
                return new StringBuilder(aVar.v());
            }
            aVar.t();
            return null;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, StringBuilder sb) throws IOException {
            StringBuilder sb2 = sb;
            cVar.s(sb2 == null ? null : sb2.toString());
        }
    }

    public class k extends c.d.e.x<Class> {
        @Override // c.d.e.x
        public Class a(c.d.e.c0.a aVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Class cls) {
            StringBuilder sbJ = c.a.a.a.a.j("Attempted to serialize java.lang.Class: ");
            sbJ.append(cls.getName());
            sbJ.append(". Forgot to register a type adapter?");
            throw new UnsupportedOperationException(sbJ.toString());
        }
    }

    public class l extends c.d.e.x<StringBuffer> {
        @Override // c.d.e.x
        public StringBuffer a(c.d.e.c0.a aVar) {
            if (aVar.x() != c.d.e.c0.b.NULL) {
                return new StringBuffer(aVar.v());
            }
            aVar.t();
            return null;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, StringBuffer stringBuffer) throws IOException {
            StringBuffer stringBuffer2 = stringBuffer;
            cVar.s(stringBuffer2 == null ? null : stringBuffer2.toString());
        }
    }

    public class m extends c.d.e.x<URL> {
        @Override // c.d.e.x
        public URL a(c.d.e.c0.a aVar) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            String strV = aVar.v();
            if ("null".equals(strV)) {
                return null;
            }
            return new URL(strV);
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, URL url) throws IOException {
            URL url2 = url;
            cVar.s(url2 == null ? null : url2.toExternalForm());
        }
    }

    public class n extends c.d.e.x<URI> {
        @Override // c.d.e.x
        public URI a(c.d.e.c0.a aVar) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            try {
                String strV = aVar.v();
                if ("null".equals(strV)) {
                    return null;
                }
                return new URI(strV);
            } catch (URISyntaxException e2) {
                throw new c.d.e.o(e2);
            }
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, URI uri) throws IOException {
            URI uri2 = uri;
            cVar.s(uri2 == null ? null : uri2.toASCIIString());
        }
    }

    /* JADX INFO: renamed from: c.d.e.a0.z.o$o, reason: collision with other inner class name */
    public class C0102o extends c.d.e.x<InetAddress> {
        @Override // c.d.e.x
        public InetAddress a(c.d.e.c0.a aVar) {
            if (aVar.x() != c.d.e.c0.b.NULL) {
                return InetAddress.getByName(aVar.v());
            }
            aVar.t();
            return null;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, InetAddress inetAddress) throws IOException {
            InetAddress inetAddress2 = inetAddress;
            cVar.s(inetAddress2 == null ? null : inetAddress2.getHostAddress());
        }
    }

    public class p extends c.d.e.x<UUID> {
        @Override // c.d.e.x
        public UUID a(c.d.e.c0.a aVar) {
            if (aVar.x() != c.d.e.c0.b.NULL) {
                return UUID.fromString(aVar.v());
            }
            aVar.t();
            return null;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, UUID uuid) throws IOException {
            UUID uuid2 = uuid;
            cVar.s(uuid2 == null ? null : uuid2.toString());
        }
    }

    public class q extends c.d.e.x<Currency> {
        @Override // c.d.e.x
        public Currency a(c.d.e.c0.a aVar) {
            return Currency.getInstance(aVar.v());
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Currency currency) throws IOException {
            cVar.s(currency.getCurrencyCode());
        }
    }

    public class r implements c.d.e.y {

        public class a extends c.d.e.x<Timestamp> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c.d.e.x f10580a;

            public a(r rVar, c.d.e.x xVar) {
                this.f10580a = xVar;
            }

            @Override // c.d.e.x
            public Timestamp a(c.d.e.c0.a aVar) {
                Date date = (Date) this.f10580a.a(aVar);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            }

            @Override // c.d.e.x
            public void b(c.d.e.c0.c cVar, Timestamp timestamp) {
                this.f10580a.b(cVar, timestamp);
            }
        }

        @Override // c.d.e.y
        public <T> c.d.e.x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
            if (aVar.f10594a != Timestamp.class) {
                return null;
            }
            Objects.requireNonNull(iVar);
            return new a(this, iVar.c(new c.d.e.b0.a<>(Date.class)));
        }
    }

    public class s extends c.d.e.x<Calendar> {
        @Override // c.d.e.x
        public Calendar a(c.d.e.c0.a aVar) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            aVar.c();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (aVar.x() != c.d.e.c0.b.END_OBJECT) {
                String strR = aVar.r();
                int iP = aVar.p();
                if ("year".equals(strR)) {
                    i = iP;
                } else if ("month".equals(strR)) {
                    i2 = iP;
                } else if ("dayOfMonth".equals(strR)) {
                    i3 = iP;
                } else if ("hourOfDay".equals(strR)) {
                    i4 = iP;
                } else if ("minute".equals(strR)) {
                    i5 = iP;
                } else if ("second".equals(strR)) {
                    i6 = iP;
                }
            }
            aVar.h();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Calendar calendar) throws IOException {
            Calendar calendar2 = calendar;
            if (calendar2 == null) {
                cVar.k();
                return;
            }
            cVar.d();
            cVar.i("year");
            cVar.p(calendar2.get(1));
            cVar.i("month");
            cVar.p(calendar2.get(2));
            cVar.i("dayOfMonth");
            cVar.p(calendar2.get(5));
            cVar.i("hourOfDay");
            cVar.p(calendar2.get(11));
            cVar.i("minute");
            cVar.p(calendar2.get(12));
            cVar.i("second");
            cVar.p(calendar2.get(13));
            cVar.h();
        }
    }

    public class t extends c.d.e.x<Locale> {
        @Override // c.d.e.x
        public Locale a(c.d.e.c0.a aVar) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.v(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Locale locale) throws IOException {
            Locale locale2 = locale;
            cVar.s(locale2 == null ? null : locale2.toString());
        }
    }

    public class u extends c.d.e.x<c.d.e.n> {
        @Override // c.d.e.x
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public c.d.e.n a(c.d.e.c0.a aVar) {
            c.d.e.p pVar = c.d.e.p.f10622a;
            int iOrdinal = aVar.x().ordinal();
            if (iOrdinal == 0) {
                c.d.e.k kVar = new c.d.e.k();
                aVar.a();
                while (aVar.k()) {
                    kVar.f10621b.add(a(aVar));
                }
                aVar.g();
                return kVar;
            }
            if (iOrdinal == 2) {
                c.d.e.q qVar = new c.d.e.q();
                aVar.c();
                while (aVar.k()) {
                    qVar.f10623a.put(aVar.r(), a(aVar));
                }
                aVar.h();
                return qVar;
            }
            if (iOrdinal == 5) {
                return new c.d.e.s(aVar.v());
            }
            if (iOrdinal == 6) {
                return new c.d.e.s(new c.d.e.a0.r(aVar.v()));
            }
            if (iOrdinal == 7) {
                return new c.d.e.s(Boolean.valueOf(aVar.n()));
            }
            if (iOrdinal != 8) {
                throw new IllegalArgumentException();
            }
            aVar.t();
            return pVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // c.d.e.x
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(c.d.e.c0.c cVar, c.d.e.n nVar) throws IOException {
            if (nVar == null || (nVar instanceof c.d.e.p)) {
                cVar.k();
                return;
            }
            if (nVar instanceof c.d.e.s) {
                c.d.e.s sVarD = nVar.d();
                Object obj = sVarD.f10624a;
                if (obj instanceof Number) {
                    cVar.r(sVarD.j());
                    return;
                } else if (obj instanceof Boolean) {
                    cVar.t(sVarD.g());
                    return;
                } else {
                    cVar.s(sVarD.k());
                    return;
                }
            }
            boolean z = nVar instanceof c.d.e.k;
            if (z) {
                cVar.c();
                if (!z) {
                    throw new IllegalStateException("Not a JSON Array: " + nVar);
                }
                Iterator<c.d.e.n> it = ((c.d.e.k) nVar).iterator();
                while (it.hasNext()) {
                    b(cVar, it.next());
                }
                cVar.g();
                return;
            }
            boolean z2 = nVar instanceof c.d.e.q;
            if (!z2) {
                StringBuilder sbJ = c.a.a.a.a.j("Couldn't write ");
                sbJ.append(nVar.getClass());
                throw new IllegalArgumentException(sbJ.toString());
            }
            cVar.d();
            if (!z2) {
                throw new IllegalStateException("Not a JSON Object: " + nVar);
            }
            c.d.e.a0.s sVar = c.d.e.a0.s.this;
            c.d.e.a0.s.e eVar = sVar.f.f10527e;
            int i = sVar.f10517e;
            while (true) {
                c.d.e.a0.s.e eVar2 = sVar.f;
                if (!(eVar != eVar2)) {
                    cVar.h();
                    return;
                }
                if (eVar == eVar2) {
                    throw new NoSuchElementException();
                }
                if (sVar.f10517e != i) {
                    throw new ConcurrentModificationException();
                }
                c.d.e.a0.s.e eVar3 = eVar.f10527e;
                cVar.i((String) eVar.g);
                b(cVar, (c.d.e.n) eVar.h);
                eVar = eVar3;
            }
        }
    }

    public class v extends c.d.e.x<BitSet> {
        /* JADX WARN: Code duplicated, block: B:20:0x004c  */
        /* JADX WARN: Code duplicated, block: B:21:0x004e  */
        @Override // c.d.e.x
        public BitSet a(c.d.e.c0.a aVar) {
            boolean zN;
            BitSet bitSet = new BitSet();
            aVar.a();
            c.d.e.c0.b bVarX = aVar.x();
            int i = 0;
            while (bVarX != c.d.e.c0.b.END_ARRAY) {
                int iOrdinal = bVarX.ordinal();
                if (iOrdinal == 5) {
                    String strV = aVar.v();
                    try {
                        if (Integer.parseInt(strV) != 0) {
                            zN = true;
                        } else {
                            zN = false;
                        }
                    } catch (NumberFormatException unused) {
                        throw new c.d.e.v(c.a.a.a.a.d("Error: Expecting: bitset number value (1, 0), Found: ", strV));
                    }
                } else if (iOrdinal != 6) {
                    if (iOrdinal != 7) {
                        throw new c.d.e.v("Invalid bitset value type: " + bVarX);
                    }
                    zN = aVar.n();
                } else if (aVar.p() != 0) {
                    zN = true;
                } else {
                    zN = false;
                }
                if (zN) {
                    bitSet.set(i);
                }
                i++;
                bVarX = aVar.x();
            }
            aVar.g();
            return bitSet;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, BitSet bitSet) throws IOException {
            BitSet bitSet2 = bitSet;
            cVar.c();
            int length = bitSet2.length();
            for (int i = 0; i < length; i++) {
                cVar.p(bitSet2.get(i) ? 1L : 0L);
            }
            cVar.g();
        }
    }

    public class w implements c.d.e.y {
        @Override // c.d.e.y
        public <T> c.d.e.x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
            Class<? super T> superclass = aVar.f10594a;
            if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
                return null;
            }
            if (!superclass.isEnum()) {
                superclass = superclass.getSuperclass();
            }
            return new e0(superclass);
        }
    }

    public class x extends c.d.e.x<Boolean> {
        @Override // c.d.e.x
        public Boolean a(c.d.e.c0.a aVar) {
            c.d.e.c0.b bVarX = aVar.x();
            if (bVarX != c.d.e.c0.b.NULL) {
                return Boolean.valueOf(bVarX == c.d.e.c0.b.STRING ? Boolean.parseBoolean(aVar.v()) : aVar.n());
            }
            aVar.t();
            return null;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Boolean bool) throws IOException {
            cVar.q(bool);
        }
    }

    public class y extends c.d.e.x<Boolean> {
        @Override // c.d.e.x
        public Boolean a(c.d.e.c0.a aVar) {
            if (aVar.x() != c.d.e.c0.b.NULL) {
                return Boolean.valueOf(aVar.v());
            }
            aVar.t();
            return null;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Boolean bool) throws IOException {
            Boolean bool2 = bool;
            cVar.s(bool2 == null ? "null" : bool2.toString());
        }
    }

    public class z extends c.d.e.x<Number> {
        @Override // c.d.e.x
        public Number a(c.d.e.c0.a aVar) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            try {
                return Byte.valueOf((byte) aVar.p());
            } catch (NumberFormatException e2) {
                throw new c.d.e.v(e2);
            }
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Number number) throws IOException {
            cVar.r(number);
        }
    }

    static {
        c.d.e.w wVar = new c.d.e.w(new k());
        f10573a = wVar;
        f10574b = new c.d.e.a0.z.p(Class.class, wVar);
        c.d.e.w wVar2 = new c.d.e.w(new v());
        f10575c = wVar2;
        f10576d = new c.d.e.a0.z.p(BitSet.class, wVar2);
        x xVar = new x();
        f10577e = xVar;
        f = new y();
        g = new c.d.e.a0.z.q(Boolean.TYPE, Boolean.class, xVar);
        z zVar = new z();
        h = zVar;
        i = new c.d.e.a0.z.q(Byte.TYPE, Byte.class, zVar);
        a0 a0Var = new a0();
        j = a0Var;
        k = new c.d.e.a0.z.q(Short.TYPE, Short.class, a0Var);
        b0 b0Var = new b0();
        l = b0Var;
        m = new c.d.e.a0.z.q(Integer.TYPE, Integer.class, b0Var);
        c.d.e.w wVar3 = new c.d.e.w(new c0());
        n = wVar3;
        o = new c.d.e.a0.z.p(AtomicInteger.class, wVar3);
        c.d.e.w wVar4 = new c.d.e.w(new d0());
        p = wVar4;
        q = new c.d.e.a0.z.p(AtomicBoolean.class, wVar4);
        c.d.e.w wVar5 = new c.d.e.w(new a());
        r = wVar5;
        s = new c.d.e.a0.z.p(AtomicIntegerArray.class, wVar5);
        t = new b();
        u = new c();
        v = new d();
        e eVar = new e();
        w = eVar;
        x = new c.d.e.a0.z.p(Number.class, eVar);
        f fVar = new f();
        y = fVar;
        z = new c.d.e.a0.z.q(Character.TYPE, Character.class, fVar);
        g gVar = new g();
        A = gVar;
        B = new h();
        C = new i();
        D = new c.d.e.a0.z.p(String.class, gVar);
        j jVar = new j();
        E = jVar;
        F = new c.d.e.a0.z.p(StringBuilder.class, jVar);
        l lVar = new l();
        G = lVar;
        H = new c.d.e.a0.z.p(StringBuffer.class, lVar);
        m mVar = new m();
        I = mVar;
        J = new c.d.e.a0.z.p(URL.class, mVar);
        n nVar = new n();
        K = nVar;
        L = new c.d.e.a0.z.p(URI.class, nVar);
        C0102o c0102o = new C0102o();
        M = c0102o;
        N = new c.d.e.a0.z.s(InetAddress.class, c0102o);
        p pVar = new p();
        O = pVar;
        P = new c.d.e.a0.z.p(UUID.class, pVar);
        c.d.e.w wVar6 = new c.d.e.w(new q());
        Q = wVar6;
        R = new c.d.e.a0.z.p(Currency.class, wVar6);
        S = new r();
        s sVar = new s();
        T = sVar;
        U = new c.d.e.a0.z.r(Calendar.class, GregorianCalendar.class, sVar);
        t tVar = new t();
        V = tVar;
        W = new c.d.e.a0.z.p(Locale.class, tVar);
        u uVar = new u();
        X = uVar;
        Y = new c.d.e.a0.z.s(c.d.e.n.class, uVar);
        Z = new w();
    }
}
