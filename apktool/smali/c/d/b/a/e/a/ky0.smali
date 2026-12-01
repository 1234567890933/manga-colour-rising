.class public final Lc/d/b/a/e/a/ky0;
.super Lc/d/b/a/e/a/my0;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/my0<",
        "Lc/d/b/a/e/a/e10;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/ct;

.field public final b:Lc/d/b/a/e/a/uc0;

.field public final c:Lc/d/b/a/e/a/c40;

.field public final d:Lc/d/b/a/e/a/s80;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ct;Lc/d/b/a/e/a/uc0;Lc/d/b/a/e/a/c40;Lc/d/b/a/e/a/s80;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/my0;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ky0;->a:Lc/d/b/a/e/a/ct;

    iput-object p2, p0, Lc/d/b/a/e/a/ky0;->b:Lc/d/b/a/e/a/uc0;

    iput-object p3, p0, Lc/d/b/a/e/a/ky0;->c:Lc/d/b/a/e/a/c40;

    iput-object p4, p0, Lc/d/b/a/e/a/ky0;->d:Lc/d/b/a/e/a/s80;

    return-void
.end method


# virtual methods
.method public final c(Lc/d/b/a/e/a/mg1;Landroid/os/Bundle;)Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/mg1;",
            "Landroid/os/Bundle;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/e10;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/ky0;->a:Lc/d/b/a/e/a/ct;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ct;->s()Lc/d/b/a/e/a/zt;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/ky0;->c:Lc/d/b/a/e/a/c40;

    .line 1
    iput-object p1, v1, Lc/d/b/a/e/a/c40;->b:Lc/d/b/a/e/a/mg1;

    .line 2
    iput-object p2, v1, Lc/d/b/a/e/a/c40;->c:Landroid/os/Bundle;

    .line 3
    new-instance p1, Lc/d/b/a/e/a/d40;

    invoke-direct {p1, v1}, Lc/d/b/a/e/a/d40;-><init>(Lc/d/b/a/e/a/c40;)V

    .line 4
    iput-object p1, v0, Lc/d/b/a/e/a/zt;->b:Lc/d/b/a/e/a/d40;

    .line 5
    iget-object p1, p0, Lc/d/b/a/e/a/ky0;->d:Lc/d/b/a/e/a/s80;

    .line 6
    iput-object p1, v0, Lc/d/b/a/e/a/zt;->a:Lc/d/b/a/e/a/s80;

    .line 7
    iget-object p1, p0, Lc/d/b/a/e/a/ky0;->b:Lc/d/b/a/e/a/uc0;

    .line 8
    iput-object p1, v0, Lc/d/b/a/e/a/zt;->c:Lc/d/b/a/e/a/uc0;

    .line 9
    new-instance p1, Lc/d/b/a/e/a/vy;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/vy;-><init>(Landroid/view/ViewGroup;)V

    .line 10
    iput-object p1, v0, Lc/d/b/a/e/a/zt;->d:Lc/d/b/a/e/a/vy;

    .line 11
    invoke-virtual {v0}, Lc/d/b/a/e/a/zt;->e()Lc/d/b/a/e/a/zc0;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/zc0;->a()Lc/d/b/a/e/a/b20;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/b20;->b()Lc/d/b/a/e/a/ct1;

    move-result-object p2

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/b20;->c(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
