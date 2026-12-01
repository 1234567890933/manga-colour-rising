.class public final Lc/d/b/a/e/a/y30;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/bk1;

.field public final b:Lc/d/b/a/e/a/tm;

.field public final c:Landroid/content/pm/ApplicationInfo;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Landroid/content/pm/PackageInfo;

.field public final g:Lc/d/b/a/e/a/m92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/m92<",
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public final h:Ljava/lang/String;

.field public final i:Lc/d/b/a/e/a/r81;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/r81<",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/bk1;Lc/d/b/a/e/a/tm;Landroid/content/pm/ApplicationInfo;Ljava/lang/String;Ljava/util/List;Landroid/content/pm/PackageInfo;Lc/d/b/a/e/a/m92;Ljava/lang/String;Lc/d/b/a/e/a/r81;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/bk1;",
            "Lc/d/b/a/e/a/tm;",
            "Landroid/content/pm/ApplicationInfo;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/content/pm/PackageInfo;",
            "Lc/d/b/a/e/a/m92<",
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/lang/String;",
            ">;>;",
            "Lc/d/b/a/a/v/b/v0;",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/r81<",
            "Landroid/os/Bundle;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/y30;->a:Lc/d/b/a/e/a/bk1;

    iput-object p2, p0, Lc/d/b/a/e/a/y30;->b:Lc/d/b/a/e/a/tm;

    iput-object p3, p0, Lc/d/b/a/e/a/y30;->c:Landroid/content/pm/ApplicationInfo;

    iput-object p4, p0, Lc/d/b/a/e/a/y30;->d:Ljava/lang/String;

    iput-object p5, p0, Lc/d/b/a/e/a/y30;->e:Ljava/util/List;

    iput-object p6, p0, Lc/d/b/a/e/a/y30;->f:Landroid/content/pm/PackageInfo;

    iput-object p7, p0, Lc/d/b/a/e/a/y30;->g:Lc/d/b/a/e/a/m92;

    iput-object p8, p0, Lc/d/b/a/e/a/y30;->h:Ljava/lang/String;

    iput-object p9, p0, Lc/d/b/a/e/a/y30;->i:Lc/d/b/a/e/a/r81;

    return-void
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/ct1;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/y30;->a:Lc/d/b/a/e/a/bk1;

    sget-object v1, Lc/d/b/a/e/a/vj1;->c:Lc/d/b/a/e/a/vj1;

    iget-object v2, p0, Lc/d/b/a/e/a/y30;->i:Lc/d/b/a/e/a/r81;

    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v2, v3}, Lc/d/b/a/e/a/r81;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    invoke-static {v2, v1, v0}, Lc/d/b/a/e/a/wh1;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Object;Lc/d/b/a/e/a/tj1;)Lc/d/b/a/e/a/sj1;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object v0

    return-object v0
.end method

.method public final b()Lc/d/b/a/e/a/ct1;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/xh;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0}, Lc/d/b/a/e/a/y30;->a()Lc/d/b/a/e/a/ct1;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/y30;->a:Lc/d/b/a/e/a/bk1;

    sget-object v2, Lc/d/b/a/e/a/vj1;->d:Lc/d/b/a/e/a/vj1;

    const/4 v3, 0x2

    new-array v3, v3, [Lc/d/b/a/e/a/ct1;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    iget-object v4, p0, Lc/d/b/a/e/a/y30;->g:Lc/d/b/a/e/a/m92;

    invoke-interface {v4}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/ct1;

    const/4 v5, 0x1

    aput-object v4, v3, v5

    invoke-virtual {v1, v2, v3}, Lc/d/b/a/e/a/tj1;->b(Ljava/lang/Object;[Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/lj1;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/x30;

    invoke-direct {v2, p0, v0}, Lc/d/b/a/e/a/x30;-><init>(Lc/d/b/a/e/a/y30;Lc/d/b/a/e/a/ct1;)V

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/lj1;->a(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/sj1;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object v0

    return-object v0
.end method
