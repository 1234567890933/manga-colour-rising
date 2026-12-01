.class public final Lc/d/b/a/e/a/bx0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Lc/d/b/a/e/a/yy;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/cx0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/cx0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/bx0;->a:Lc/d/b/a/e/a/cx0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/bx0;->a:Lc/d/b/a/e/a/cx0;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/cx0;->a:Lc/d/b/a/e/a/vz;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/e/a/vz;->b()Lc/d/b/a/e/a/b20;

    move-result-object v0

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/b20;->l:Lc/d/b/a/e/a/mv0;

    invoke-static {p1, v0}, Lb/v/c;->H0(Ljava/lang/Throwable;Lc/d/b/a/e/a/mv0;)Lc/d/b/a/e/a/xr2;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lc/d/b/a/e/a/bx0;->a:Lc/d/b/a/e/a/cx0;

    .line 5
    iget-object v1, v1, Lc/d/b/a/e/a/cx0;->d:Lc/d/b/a/e/a/t40;

    .line 6
    new-instance v2, Lc/d/b/a/e/a/s40;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/s40;-><init>(Lc/d/b/a/e/a/xr2;)V

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 7
    iget v0, v0, Lc/d/b/a/e/a/xr2;->b:I

    const-string v1, "DelayedBannerAd.onFailure"

    invoke-static {v0, p1, v1}, Lc/d/b/a/e/a/hu0;->c(ILjava/lang/Throwable;Ljava/lang/String;)V

    return-void
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lc/d/b/a/e/a/yy;

    invoke-virtual {p1}, Lc/d/b/a/e/a/x00;->a()V

    return-void
.end method
