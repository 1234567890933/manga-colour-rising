.class public final Lc/d/b/a/e/a/ow1;
.super Lc/d/b/a/e/a/du1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/du1<",
        "Lc/d/b/a/e/a/qz1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [Lc/d/b/a/e/a/cu1;

    new-instance v1, Lc/d/b/a/e/a/nw1;

    const-class v2, Lc/d/b/a/e/a/yt1;

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/nw1;-><init>(Ljava/lang/Class;)V

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const-class v1, Lc/d/b/a/e/a/qz1;

    invoke-direct {p0, v1, v0}, Lc/d/b/a/e/a/du1;-><init>(Ljava/lang/Class;[Lc/d/b/a/e/a/cu1;)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    const-string v0, "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey"

    return-object v0
.end method

.method public final b()Lc/d/b/a/e/a/f02;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/f02;->f:Lc/d/b/a/e/a/f02;

    return-object v0
.end method

.method public final bridge synthetic c(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;
    .locals 1

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v0

    invoke-static {p1, v0}, Lc/d/b/a/e/a/qz1;->z(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/qz1;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic d(Lc/d/b/a/e/a/b62;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/qz1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/qz1;->v()I

    move-result v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lc/d/b/a/e/a/v22;->b(II)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/qz1;->w()Lc/d/b/a/e/a/kz1;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/wh1;->O(Lc/d/b/a/e/a/kz1;)V

    return-void
.end method
