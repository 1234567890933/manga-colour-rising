package c.d.b.a.e.a;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class mg2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f6047a = hk2.g("nam");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6048b = hk2.g("trk");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6049c = hk2.g("cmt");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6050d = hk2.g("day");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6051e = hk2.g("ART");
    public static final int f = hk2.g("too");
    public static final int g = hk2.g("alb");
    public static final int h = hk2.g("com");
    public static final int i = hk2.g("wrt");
    public static final int j = hk2.g("lyr");
    public static final int k = hk2.g("gen");
    public static final int l = hk2.g("covr");
    public static final int m = hk2.g("gnre");
    public static final int n = hk2.g("grp");
    public static final int o = hk2.g("disk");
    public static final int p = hk2.g("trkn");
    public static final int q = hk2.g("tmpo");
    public static final int r = hk2.g("cpil");
    public static final int s = hk2.g("aART");
    public static final int t = hk2.g("sonm");
    public static final int u = hk2.g("soal");
    public static final int v = hk2.g("soar");
    public static final int w = hk2.g("soaa");
    public static final int x = hk2.g("soco");
    public static final int y = hk2.g("rtng");
    public static final int z = hk2.g("pgap");
    public static final int A = hk2.g("sosn");
    public static final int B = hk2.g("tvsh");
    public static final int C = hk2.g("----");
    public static final String[] D = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    public static ph2 a(int i2, String str, dk2 dk2Var) {
        int iL = dk2Var.l();
        if (dk2Var.l() == bg2.F0) {
            dk2Var.g(8);
            return new ph2(str, dk2Var.p(iL - 16));
        }
        String strValueOf = String.valueOf(bg2.a(i2));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse text attribute: ".concat(strValueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    public static nh2 b(int i2, String str, dk2 dk2Var, boolean z2, boolean z3) {
        int iD = d(dk2Var);
        if (z3) {
            iD = Math.min(1, iD);
        }
        if (iD >= 0) {
            return z2 ? new ph2(str, Integer.toString(iD)) : new mh2(str, Integer.toString(iD));
        }
        String strValueOf = String.valueOf(bg2.a(i2));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(strValueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    public static ph2 c(int i2, String str, dk2 dk2Var) {
        int iL = dk2Var.l();
        if (dk2Var.l() == bg2.F0 && iL >= 22) {
            dk2Var.g(10);
            int iJ = dk2Var.j();
            if (iJ > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(iJ);
                String string = sb.toString();
                int iJ2 = dk2Var.j();
                if (iJ2 > 0) {
                    String strValueOf = String.valueOf(string);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 12);
                    sb2.append(strValueOf);
                    sb2.append("/");
                    sb2.append(iJ2);
                    string = sb2.toString();
                }
                return new ph2(str, string);
            }
        }
        String strValueOf2 = String.valueOf(bg2.a(i2));
        Log.w("MetadataUtil", strValueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(strValueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    public static int d(dk2 dk2Var) {
        dk2Var.g(4);
        if (dk2Var.l() == bg2.F0) {
            dk2Var.g(8);
            return dk2Var.i();
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }
}
