.class public final Lc/d/b/a/e/a/kw1;
.super Lc/d/b/a/e/a/cu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/cu1<",
        "Lc/d/b/a/e/a/xt1;",
        "Lc/d/b/a/e/a/nz1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/cu1;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, Lc/d/b/a/e/a/nz1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/nz1;->w()Lc/d/b/a/e/a/qz1;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/qz1;->w()Lc/d/b/a/e/a/kz1;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/kz1;->v()Lc/d/b/a/e/a/sz1;

    move-result-object v1

    invoke-virtual {v1}, Lc/d/b/a/e/a/sz1;->v()Lc/d/b/a/e/a/tz1;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/e/a/wh1;->J0(Lc/d/b/a/e/a/tz1;)I

    move-result v2

    invoke-virtual {p1}, Lc/d/b/a/e/a/nz1;->x()Lc/d/b/a/e/a/x32;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/x32;->H()[B

    move-result-object p1

    invoke-static {v2}, Lc/d/b/a/e/a/wh1;->g1(I)Ljava/security/spec/ECParameterSpec;

    move-result-object v2

    new-instance v3, Ljava/math/BigInteger;

    const/4 v4, 0x1

    invoke-direct {v3, v4, p1}, Ljava/math/BigInteger;-><init>(I[B)V

    new-instance p1, Ljava/security/spec/ECPrivateKeySpec;

    invoke-direct {p1, v3, v2}, Ljava/security/spec/ECPrivateKeySpec;-><init>(Ljava/math/BigInteger;Ljava/security/spec/ECParameterSpec;)V

    sget-object v2, Lc/d/b/a/e/a/f22;->i:Lc/d/b/a/e/a/f22;

    const-string v3, "EC"

    invoke-virtual {v2, v3}, Lc/d/b/a/e/a/f22;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/security/KeyFactory;

    invoke-virtual {v2, p1}, Ljava/security/KeyFactory;->generatePrivate(Ljava/security/spec/KeySpec;)Ljava/security/PrivateKey;

    move-result-object p1

    move-object v3, p1

    check-cast v3, Ljava/security/interfaces/ECPrivateKey;

    new-instance v7, Lc/d/b/a/e/a/vw1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/kz1;->w()Lc/d/b/a/e/a/fz1;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/fz1;->v()Lc/d/b/a/e/a/j02;

    move-result-object p1

    invoke-direct {v7, p1}, Lc/d/b/a/e/a/vw1;-><init>(Lc/d/b/a/e/a/j02;)V

    new-instance p1, Lc/d/b/a/e/a/b22;

    invoke-virtual {v1}, Lc/d/b/a/e/a/sz1;->x()Lc/d/b/a/e/a/x32;

    move-result-object v2

    invoke-virtual {v2}, Lc/d/b/a/e/a/x32;->H()[B

    move-result-object v4

    invoke-virtual {v1}, Lc/d/b/a/e/a/sz1;->w()Lc/d/b/a/e/a/uz1;

    move-result-object v1

    invoke-static {v1}, Lc/d/b/a/e/a/wh1;->u0(Lc/d/b/a/e/a/uz1;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0}, Lc/d/b/a/e/a/kz1;->x()Lc/d/b/a/e/a/dz1;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->Z0(Lc/d/b/a/e/a/dz1;)I

    move-result v6

    move-object v2, p1

    invoke-direct/range {v2 .. v7}, Lc/d/b/a/e/a/b22;-><init>(Ljava/security/interfaces/ECPrivateKey;[BLjava/lang/String;ILc/d/b/a/e/a/vw1;)V

    return-object p1
.end method
