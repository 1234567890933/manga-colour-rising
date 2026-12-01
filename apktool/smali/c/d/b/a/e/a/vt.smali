.class public final Lc/d/b/a/e/a/vt;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/ii;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/vt;->a:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/vt;->b()Lc/d/b/a/e/a/ii;

    move-result-object v0

    return-object v0
.end method

.method public final b()Lc/d/b/a/e/a/ii;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/vt;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/gt;

    invoke-virtual {v0}, Lc/d/b/a/e/a/gt;->b()Landroid/content/Context;

    move-result-object v0

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v1, Lc/d/b/a/a/v/u;->p:Lc/d/b/a/e/a/rb;

    .line 2
    invoke-static {}, Lc/d/b/a/e/a/tm;->t()Lc/d/b/a/e/a/tm;

    move-result-object v3

    invoke-virtual {v2, v0, v3}, Lc/d/b/a/e/a/rb;->a(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/zb;

    move-result-object v2

    sget-object v3, Lc/d/b/a/e/a/wb;->b:Lc/d/b/a/e/a/vb;

    .line 3
    iget-object v2, v2, Lc/d/b/a/e/a/zb;->a:Lc/d/b/a/e/a/nb;

    .line 4
    iget-object v1, v1, Lc/d/b/a/a/v/u;->p:Lc/d/b/a/e/a/rb;

    .line 5
    invoke-static {}, Lc/d/b/a/e/a/tm;->t()Lc/d/b/a/e/a/tm;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Lc/d/b/a/e/a/rb;->a(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/zb;

    move-result-object v1

    .line 6
    new-instance v2, Lc/d/b/a/e/a/ec;

    iget-object v1, v1, Lc/d/b/a/e/a/zb;->a:Lc/d/b/a/e/a/nb;

    const-string v4, "google.afma.sdkConstants.getSdkConstants"

    invoke-direct {v2, v1, v4, v3, v3}, Lc/d/b/a/e/a/ec;-><init>(Lc/d/b/a/e/a/nb;Ljava/lang/String;Lc/d/b/a/e/a/tb;Lc/d/b/a/e/a/sb;)V

    .line 7
    new-instance v1, Lc/d/b/a/e/a/hi;

    invoke-direct {v1, v0, v2}, Lc/d/b/a/e/a/hi;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/ec;)V

    return-object v1
.end method
