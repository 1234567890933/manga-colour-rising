.class public final Lc/d/b/a/e/a/vw1;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public c:Lc/d/b/a/e/a/ky1;

.field public d:Lc/d/b/a/e/a/rx1;

.field public e:I

.field public f:Lc/d/b/a/e/a/vy1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/j02;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Lc/d/b/a/e/a/j02;->v()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/vw1;->a:Ljava/lang/String;

    sget-object v1, Lc/d/b/a/e/a/wu1;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    :try_start_0
    invoke-virtual {p1}, Lc/d/b/a/e/a/j02;->w()Lc/d/b/a/e/a/x32;

    move-result-object v0

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v1

    invoke-static {v0, v1}, Lc/d/b/a/e/a/ny1;->w(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/ny1;

    move-result-object v0

    invoke-static {p1}, Lc/d/b/a/e/a/uu1;->f(Lc/d/b/a/e/a/j02;)Lc/d/b/a/e/a/b62;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/ky1;

    iput-object p1, p0, Lc/d/b/a/e/a/vw1;->c:Lc/d/b/a/e/a/ky1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ny1;->v()I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/vw1;->b:I
    :try_end_0
    .catch Lc/d/b/a/e/a/j52; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    new-instance v0, Ljava/security/GeneralSecurityException;

    const-string v1, "invalid KeyFormat protobuf, expected AesGcmKeyFormat"

    invoke-direct {v0, v1, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_0
    sget-object v1, Lc/d/b/a/e/a/wu1;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v2, "invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat"

    if-eqz v1, :cond_1

    :try_start_1
    invoke-virtual {p1}, Lc/d/b/a/e/a/j02;->w()Lc/d/b/a/e/a/x32;

    move-result-object v0

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v1

    invoke-static {v0, v1}, Lc/d/b/a/e/a/tx1;->x(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/tx1;

    move-result-object v0

    invoke-static {p1}, Lc/d/b/a/e/a/uu1;->f(Lc/d/b/a/e/a/j02;)Lc/d/b/a/e/a/b62;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/rx1;

    iput-object p1, p0, Lc/d/b/a/e/a/vw1;->d:Lc/d/b/a/e/a/rx1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/tx1;->v()Lc/d/b/a/e/a/yx1;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/yx1;->w()I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/vw1;->e:I

    invoke-virtual {v0}, Lc/d/b/a/e/a/tx1;->w()Lc/d/b/a/e/a/zz1;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/zz1;->w()I

    move-result p1

    iget v0, p0, Lc/d/b/a/e/a/vw1;->e:I

    add-int/2addr v0, p1

    iput v0, p0, Lc/d/b/a/e/a/vw1;->b:I
    :try_end_1
    .catch Lc/d/b/a/e/a/j52; {:try_start_1 .. :try_end_1} :catch_1

    return-void

    :catch_1
    move-exception p1

    new-instance v0, Ljava/security/GeneralSecurityException;

    invoke-direct {v0, v2, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_1
    sget-object v1, Lc/d/b/a/e/a/hw1;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    :try_start_2
    invoke-virtual {p1}, Lc/d/b/a/e/a/j02;->w()Lc/d/b/a/e/a/x32;

    move-result-object v0

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v1

    invoke-static {v0, v1}, Lc/d/b/a/e/a/xy1;->w(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/xy1;

    move-result-object v0

    invoke-static {p1}, Lc/d/b/a/e/a/uu1;->f(Lc/d/b/a/e/a/j02;)Lc/d/b/a/e/a/b62;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/vy1;

    iput-object p1, p0, Lc/d/b/a/e/a/vw1;->f:Lc/d/b/a/e/a/vy1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/xy1;->v()I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/vw1;->b:I
    :try_end_2
    .catch Lc/d/b/a/e/a/j52; {:try_start_2 .. :try_end_2} :catch_2

    return-void

    :catch_2
    move-exception p1

    new-instance v0, Ljava/security/GeneralSecurityException;

    invoke-direct {v0, v2, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_2
    new-instance p1, Ljava/security/GeneralSecurityException;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "unsupported AEAD DEM key type: "

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_3
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
