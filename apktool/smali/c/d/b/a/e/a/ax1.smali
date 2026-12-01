.class public final Lc/d/b/a/e/a/ax1;
.super Lc/d/b/a/e/a/cu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/cu1<",
        "Lc/d/b/a/e/a/hu1;",
        "Lc/d/b/a/e/a/xz1;",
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
    .locals 4

    check-cast p1, Lc/d/b/a/e/a/xz1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/xz1;->w()Lc/d/b/a/e/a/c02;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/c02;->v()Lc/d/b/a/e/a/uz1;

    move-result-object v0

    invoke-virtual {p1}, Lc/d/b/a/e/a/xz1;->x()Lc/d/b/a/e/a/x32;

    move-result-object v1

    invoke-virtual {v1}, Lc/d/b/a/e/a/x32;->H()[B

    move-result-object v1

    new-instance v2, Ljavax/crypto/spec/SecretKeySpec;

    const-string v3, "HMAC"

    invoke-direct {v2, v1, v3}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/xz1;->w()Lc/d/b/a/e/a/c02;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/c02;->w()I

    move-result p1

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v1, 0x4

    if-ne v0, v1, :cond_0

    new-instance v0, Lc/d/b/a/e/a/s22;

    new-instance v1, Lc/d/b/a/e/a/r22;

    const-string v3, "HMACSHA512"

    invoke-direct {v1, v3, v2}, Lc/d/b/a/e/a/r22;-><init>(Ljava/lang/String;Ljava/security/Key;)V

    invoke-direct {v0, v1, p1}, Lc/d/b/a/e/a/s22;-><init>(Lc/d/b/a/e/a/gx1;I)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "unknown hash"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance v0, Lc/d/b/a/e/a/s22;

    new-instance v1, Lc/d/b/a/e/a/r22;

    const-string v3, "HMACSHA256"

    invoke-direct {v1, v3, v2}, Lc/d/b/a/e/a/r22;-><init>(Ljava/lang/String;Ljava/security/Key;)V

    invoke-direct {v0, v1, p1}, Lc/d/b/a/e/a/s22;-><init>(Lc/d/b/a/e/a/gx1;I)V

    goto :goto_0

    :cond_2
    new-instance v0, Lc/d/b/a/e/a/s22;

    new-instance v1, Lc/d/b/a/e/a/r22;

    const-string v3, "HMACSHA1"

    invoke-direct {v1, v3, v2}, Lc/d/b/a/e/a/r22;-><init>(Ljava/lang/String;Ljava/security/Key;)V

    invoke-direct {v0, v1, p1}, Lc/d/b/a/e/a/s22;-><init>(Lc/d/b/a/e/a/gx1;I)V

    :goto_0
    return-object v0
.end method
