.class public final Lc/d/b/a/e/a/bv1;
.super Lc/d/b/a/e/a/du1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/du1<",
        "Lc/d/b/a/e/a/rx1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [Lc/d/b/a/e/a/cu1;

    new-instance v1, Lc/d/b/a/e/a/zu1;

    const-class v2, Lc/d/b/a/e/a/st1;

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/zu1;-><init>(Ljava/lang/Class;)V

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const-class v1, Lc/d/b/a/e/a/rx1;

    invoke-direct {p0, v1, v0}, Lc/d/b/a/e/a/du1;-><init>(Ljava/lang/Class;[Lc/d/b/a/e/a/cu1;)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    const-string v0, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey"

    return-object v0
.end method

.method public final b()Lc/d/b/a/e/a/f02;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/f02;->d:Lc/d/b/a/e/a/f02;

    return-object v0
.end method

.method public final bridge synthetic c(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;
    .locals 1

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v0

    invoke-static {p1, v0}, Lc/d/b/a/e/a/rx1;->y(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/rx1;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic d(Lc/d/b/a/e/a/b62;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/rx1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/rx1;->v()I

    move-result v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lc/d/b/a/e/a/v22;->b(II)V

    new-instance v0, Lc/d/b/a/e/a/ev1;

    invoke-direct {v0}, Lc/d/b/a/e/a/ev1;-><init>()V

    invoke-virtual {p1}, Lc/d/b/a/e/a/rx1;->w()Lc/d/b/a/e/a/wx1;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/ev1;->h(Lc/d/b/a/e/a/wx1;)V

    new-instance v0, Lc/d/b/a/e/a/cx1;

    invoke-direct {v0}, Lc/d/b/a/e/a/cx1;-><init>()V

    invoke-virtual {p1}, Lc/d/b/a/e/a/rx1;->x()Lc/d/b/a/e/a/xz1;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/cx1;->h(Lc/d/b/a/e/a/xz1;)V

    return-void
.end method

.method public final g()Lc/d/b/a/e/a/bu1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/bu1<",
            "Lc/d/b/a/e/a/tx1;",
            "Lc/d/b/a/e/a/rx1;",
            ">;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/av1;

    const-class v1, Lc/d/b/a/e/a/tx1;

    invoke-direct {v0, p0, v1}, Lc/d/b/a/e/a/av1;-><init>(Lc/d/b/a/e/a/bv1;Ljava/lang/Class;)V

    return-object v0
.end method
