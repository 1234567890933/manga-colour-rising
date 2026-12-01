.class public final Lc/d/b/a/e/a/ct2;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final j:Lc/d/b/a/e/a/ct2;


# instance fields
.field public final a:Lc/d/b/a/e/a/im;

.field public final b:Lc/d/b/a/e/a/at2;

.field public final c:Ljava/lang/String;

.field public final d:Lc/d/b/a/e/a/p2;

.field public final e:Lc/d/b/a/e/a/q2;

.field public final f:Lc/d/b/a/e/a/u2;

.field public final g:Lc/d/b/a/e/a/tm;

.field public final h:Ljava/util/Random;

.field public final i:Ljava/util/WeakHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/WeakHashMap<",
            "Lc/d/b/a/a/a0/a;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/ct2;

    invoke-direct {v0}, Lc/d/b/a/e/a/ct2;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    return-void
.end method

.method public constructor <init>()V
    .locals 18

    move-object/from16 v0, p0

    new-instance v1, Lc/d/b/a/e/a/im;

    invoke-direct {v1}, Lc/d/b/a/e/a/im;-><init>()V

    new-instance v10, Lc/d/b/a/e/a/at2;

    new-instance v3, Lc/d/b/a/e/a/cs2;

    invoke-direct {v3}, Lc/d/b/a/e/a/cs2;-><init>()V

    new-instance v4, Lc/d/b/a/e/a/bs2;

    invoke-direct {v4}, Lc/d/b/a/e/a/bs2;-><init>()V

    new-instance v5, Lc/d/b/a/e/a/q1;

    invoke-direct {v5}, Lc/d/b/a/e/a/q1;-><init>()V

    new-instance v6, Lc/d/b/a/e/a/c7;

    invoke-direct {v6}, Lc/d/b/a/e/a/c7;-><init>()V

    new-instance v7, Lc/d/b/a/e/a/jj;

    invoke-direct {v7}, Lc/d/b/a/e/a/jj;-><init>()V

    new-instance v8, Lc/d/b/a/e/a/lg;

    invoke-direct {v8}, Lc/d/b/a/e/a/lg;-><init>()V

    new-instance v9, Lc/d/b/a/e/a/d7;

    invoke-direct {v9}, Lc/d/b/a/e/a/d7;-><init>()V

    move-object v2, v10

    invoke-direct/range {v2 .. v9}, Lc/d/b/a/e/a/at2;-><init>(Lc/d/b/a/e/a/cs2;Lc/d/b/a/e/a/bs2;Lc/d/b/a/e/a/q1;Lc/d/b/a/e/a/c7;Lc/d/b/a/e/a/jj;Lc/d/b/a/e/a/lg;Lc/d/b/a/e/a/d7;)V

    new-instance v2, Lc/d/b/a/e/a/p2;

    invoke-direct {v2}, Lc/d/b/a/e/a/p2;-><init>()V

    new-instance v3, Lc/d/b/a/e/a/q2;

    invoke-direct {v3}, Lc/d/b/a/e/a/q2;-><init>()V

    new-instance v4, Lc/d/b/a/e/a/u2;

    invoke-direct {v4}, Lc/d/b/a/e/a/u2;-><init>()V

    .line 1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v5

    invoke-virtual {v5}, Ljava/util/UUID;->getLeastSignificantBits()J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    move-result-object v6

    invoke-virtual {v6}, Ljava/math/BigInteger;->toByteArray()[B

    move-result-object v6

    invoke-virtual {v5}, Ljava/util/UUID;->getMostSignificantBits()J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    move-result-object v5

    invoke-virtual {v5}, Ljava/math/BigInteger;->toByteArray()[B

    move-result-object v5

    new-instance v7, Ljava/math/BigInteger;

    const/4 v8, 0x1

    invoke-direct {v7, v8, v6}, Ljava/math/BigInteger;-><init>(I[B)V

    invoke-virtual {v7}, Ljava/math/BigInteger;->toString()Ljava/lang/String;

    move-result-object v7

    const/4 v9, 0x0

    move v11, v9

    :goto_0
    const/4 v12, 0x2

    if-ge v11, v12, :cond_0

    :try_start_0
    const-string v12, "MD5"

    invoke-static {v12}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v12

    invoke-virtual {v12, v6}, Ljava/security/MessageDigest;->update([B)V

    invoke-virtual {v12, v5}, Ljava/security/MessageDigest;->update([B)V

    const/16 v13, 0x8

    new-array v14, v13, [B

    invoke-virtual {v12}, Ljava/security/MessageDigest;->digest()[B

    move-result-object v12

    invoke-static {v12, v9, v14, v9, v13}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    new-instance v12, Ljava/math/BigInteger;

    invoke-direct {v12, v8, v14}, Ljava/math/BigInteger;-><init>(I[B)V

    invoke-virtual {v12}, Ljava/math/BigInteger;->toString()Ljava/lang/String;

    move-result-object v7
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    add-int/lit8 v11, v11, 0x1

    goto :goto_0

    .line 2
    :cond_0
    new-instance v5, Lc/d/b/a/e/a/tm;

    const/4 v13, 0x0

    const v14, 0xc8a7ad0

    const/4 v15, 0x1

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-object v12, v5

    invoke-direct/range {v12 .. v17}, Lc/d/b/a/e/a/tm;-><init>(IIZZZ)V

    new-instance v6, Ljava/util/Random;

    invoke-direct {v6}, Ljava/util/Random;-><init>()V

    new-instance v8, Ljava/util/WeakHashMap;

    invoke-direct {v8}, Ljava/util/WeakHashMap;-><init>()V

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    iput-object v10, v0, Lc/d/b/a/e/a/ct2;->b:Lc/d/b/a/e/a/at2;

    iput-object v2, v0, Lc/d/b/a/e/a/ct2;->d:Lc/d/b/a/e/a/p2;

    iput-object v3, v0, Lc/d/b/a/e/a/ct2;->e:Lc/d/b/a/e/a/q2;

    iput-object v4, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    iput-object v7, v0, Lc/d/b/a/e/a/ct2;->c:Ljava/lang/String;

    iput-object v5, v0, Lc/d/b/a/e/a/ct2;->g:Lc/d/b/a/e/a/tm;

    iput-object v6, v0, Lc/d/b/a/e/a/ct2;->h:Ljava/util/Random;

    iput-object v8, v0, Lc/d/b/a/e/a/ct2;->i:Ljava/util/WeakHashMap;

    return-void
.end method
